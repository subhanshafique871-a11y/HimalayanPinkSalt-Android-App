
package com.example.himalayanpinksalt;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.text.InputType;

import java.util.ArrayList;

public class ProductsActivity extends Activity {

    private ListView listView;
    private ProductAdapter adapter;
    private ArrayList<Product> products;

    private Product selectedProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);

        listView = findViewById(R.id.listProducts);
        Button btnAddProduct = findViewById(R.id.btnAddProduct);
        TextView btnBack = findViewById(R.id.btnBackProducts);

        products = ProductData.getProducts();

        adapter = new ProductAdapter(this, products);
        listView.setAdapter(adapter);

        registerForContextMenu(listView);

        listView.setOnItemLongClickListener((parent, view, position, id) -> {

            selectedProduct = products.get(position);
            return false;
        });

        btnAddProduct.setOnClickListener(v -> addProduct());

        btnBack.setOnClickListener(v -> finish());
    }

    private void addProduct() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 10);

        EditText nameInput = new EditText(this);
        nameInput.setHint("Product Name");

        EditText descriptionInput = new EditText(this);
        descriptionInput.setHint("Product Description");

        EditText priceInput = new EditText(this);
        priceInput.setHint("Price");
        priceInput.setInputType(InputType.TYPE_CLASS_NUMBER |
                InputType.TYPE_NUMBER_FLAG_DECIMAL);

        EditText quantityInput = new EditText(this);
        quantityInput.setHint("Quantity");
        quantityInput.setInputType(InputType.TYPE_CLASS_NUMBER);

        layout.addView(nameInput);
        layout.addView(descriptionInput);
        layout.addView(priceInput);
        layout.addView(quantityInput);

        new AlertDialog.Builder(this)
                .setTitle("Add New Product")
                .setView(layout)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Add", (dialog, which) -> {

                    String name = nameInput.getText().toString().trim();
                    String description = descriptionInput.getText().toString().trim();

                    try {

                        double price = Double.parseDouble(
                                priceInput.getText().toString().trim());

                        int quantity = Integer.parseInt(
                                quantityInput.getText().toString().trim());

                        if (name.isEmpty() || description.isEmpty()
                                || price <= 0 || quantity < 0) {

                            Toast.makeText(this,
                                    "Enter valid product information",
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }

                        int newId = 1;

                        for (Product p : products) {
                            newId = Math.max(newId, p.getId() + 1);
                        }

                        Product product = new Product(
                                newId, name, description, price, quantity);

                        ProductData.addProduct(product);
                        adapter.notifyDataSetChanged();

                        Toast.makeText(this,
                                "Product added successfully",
                                Toast.LENGTH_SHORT).show();

                    } catch (NumberFormatException e) {

                        Toast.makeText(this,
                                "Enter valid price and quantity",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) menuInfo;

        selectedProduct = products.get(info.position);

        menu.setHeaderTitle(selectedProduct.getName());

        menu.add(0, 1, 0, "View Details");
        menu.add(0, 2, 1, "Edit Product");
        menu.add(0, 3, 2, "Delete Product");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {

        if (selectedProduct == null) {
            return super.onContextItemSelected(item);
        }

        if (item.getItemId() == 1) {

            new AlertDialog.Builder(this)
                    .setTitle(selectedProduct.getName())
                    .setMessage(
                            selectedProduct.getDescription() +
                                    "\nPrice: Rs. " + selectedProduct.getPrice() +
                                    "\nQuantity: " + selectedProduct.getQuantity()
                    )
                    .setPositiveButton("OK", null)
                    .show();

            return true;

        } else if (item.getItemId() == 2) {

            editSelectedProduct();

            return true;

        } else if (item.getItemId() == 3) {

            new AlertDialog.Builder(this)
                    .setTitle("Delete Product")
                    .setMessage("Are you sure you want to delete this product?")
                    .setNegativeButton("Cancel", null)
                    .setPositiveButton("Delete", (dialog, which) -> {

                        ProductData.deleteProduct(selectedProduct.getId());
                        adapter.notifyDataSetChanged();

                        selectedProduct = null;

                        Toast.makeText(this, "Product deleted",
                                Toast.LENGTH_SHORT).show();
                    })
                    .show();

            return true;
        }

        return super.onContextItemSelected(item);
    }

    private void editSelectedProduct() {

        Product product = selectedProduct;

        if (product == null) return;

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 10);

        EditText nameInput = new EditText(this);
        nameInput.setText(product.getName());
        nameInput.setHint("Product Name");

        EditText descriptionInput = new EditText(this);
        descriptionInput.setText(product.getDescription());
        descriptionInput.setHint("Description");

        EditText priceInput = new EditText(this);
        priceInput.setText(String.valueOf(product.getPrice()));
        priceInput.setInputType(InputType.TYPE_CLASS_NUMBER |
                InputType.TYPE_NUMBER_FLAG_DECIMAL);

        EditText quantityInput = new EditText(this);
        quantityInput.setText(String.valueOf(product.getQuantity()));
        quantityInput.setInputType(InputType.TYPE_CLASS_NUMBER);

        layout.addView(nameInput);
        layout.addView(descriptionInput);
        layout.addView(priceInput);
        layout.addView(quantityInput);

        new AlertDialog.Builder(this)
                .setTitle("Edit Product")
                .setView(layout)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> {

                    try {
                        String name = nameInput.getText().toString().trim();
                        String description = descriptionInput.getText().toString().trim();

                        double price = Double.parseDouble(
                                priceInput.getText().toString().trim());

                        int quantity = Integer.parseInt(
                                quantityInput.getText().toString().trim());

                        if (name.isEmpty() || description.isEmpty()
                                || price <= 0 || quantity < 0) {
                            Toast.makeText(this, "Enter valid product information",
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }

                        product.setName(name);
                        product.setDescription(description);
                        product.setPrice(price);
                        product.setQuantity(quantity);

                        ProductData.updateProduct(product);
                        adapter.notifyDataSetChanged();

                        Toast.makeText(this, "Product updated",
                                Toast.LENGTH_SHORT).show();

                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Invalid price or quantity",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }
}
