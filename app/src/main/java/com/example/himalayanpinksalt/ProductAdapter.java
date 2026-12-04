
package com.example.himalayanpinksalt;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class ProductAdapter extends BaseAdapter {

    private final Activity context;
    private final ArrayList<Product> productList;

    public ProductAdapter(Activity context, ArrayList<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    @Override
    public int getCount() {
        return productList.size();
    }

    @Override
    public Object getItem(int position) {
        return productList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return productList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_product, parent, false);

            holder = new ViewHolder();

            holder.txtName = convertView.findViewById(R.id.txtProductName);
            holder.txtDescription = convertView.findViewById(R.id.txtProductDescription);
            holder.txtPrice = convertView.findViewById(R.id.txtProductPrice);
            holder.txtQuantity = convertView.findViewById(R.id.txtProductQuantity);
            holder.btnMenu = convertView.findViewById(R.id.btnProductMenu);

            convertView.setTag(holder);

        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Product product = productList.get(position);

        holder.txtName.setText(product.getName());
        holder.txtDescription.setText(product.getDescription());
        holder.txtPrice.setText("Price: Rs. " + product.getPrice());
        holder.txtQuantity.setText("Available: " + product.getQuantity());

        holder.btnMenu.setOnClickListener(v -> showPopupMenu(v, product));

        return convertView;
    }

    private void showPopupMenu(View view, Product product) {

        PopupMenu popupMenu = new PopupMenu(context, view);

        popupMenu.getMenu().add("View Details");
        popupMenu.getMenu().add("Edit Product");
        popupMenu.getMenu().add("Delete Product");

        popupMenu.setOnMenuItemClickListener(item -> {

            String selected = item.getTitle().toString();

            if (selected.equals("View Details")) {

                new AlertDialog.Builder(context)
                        .setTitle(product.getName())
                        .setMessage(
                                product.getDescription() +
                                        "\nPrice: Rs. " + product.getPrice() +
                                        "\nQuantity: " + product.getQuantity()
                        )
                        .setPositiveButton("OK", null)
                        .show();

            } else if (selected.equals("Edit Product")) {

                editProduct(product);

            } else if (selected.equals("Delete Product")) {

                new AlertDialog.Builder(context)
                        .setTitle("Delete Product")
                        .setMessage("Are you sure you want to delete this product?")
                        .setNegativeButton("Cancel", null)
                        .setPositiveButton("Delete", (dialog, which) -> {

                            ProductData.deleteProduct(product.getId());

                            notifyDataSetChanged();

                            Toast.makeText(context,
                                    "Product deleted",
                                    Toast.LENGTH_SHORT).show();
                        })
                        .show();
            }

            return true;
        });

        popupMenu.show();
    }

    private void editProduct(Product product) {

        android.widget.LinearLayout layout = new android.widget.LinearLayout(context);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 10);

        android.widget.EditText nameInput = new android.widget.EditText(context);
        nameInput.setHint("Product Name");
        nameInput.setText(product.getName());

        android.widget.EditText descriptionInput = new android.widget.EditText(context);
        descriptionInput.setHint("Description");
        descriptionInput.setText(product.getDescription());

        android.widget.EditText priceInput = new android.widget.EditText(context);
        priceInput.setHint("Price");
        priceInput.setInputType(android.text.InputType.TYPE_CLASS_NUMBER |
                android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        priceInput.setText(String.valueOf(product.getPrice()));

        android.widget.EditText quantityInput = new android.widget.EditText(context);
        quantityInput.setHint("Quantity");
        quantityInput.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        quantityInput.setText(String.valueOf(product.getQuantity()));

        layout.addView(nameInput);
        layout.addView(descriptionInput);
        layout.addView(priceInput);
        layout.addView(quantityInput);

        new AlertDialog.Builder(context)
                .setTitle("Edit Product")
                .setView(layout)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> {

                    try {
                        String name = nameInput.getText().toString().trim();
                        String description = descriptionInput.getText().toString().trim();
                        double price = Double.parseDouble(priceInput.getText().toString());
                        int quantity = Integer.parseInt(quantityInput.getText().toString());

                        if (name.isEmpty() || description.isEmpty()
                                || price <= 0 || quantity < 0) {
                            Toast.makeText(context, "Enter valid product details",
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }

                        product.setName(name);
                        product.setDescription(description);
                        product.setPrice(price);
                        product.setQuantity(quantity);

                        ProductData.updateProduct(product);
                        notifyDataSetChanged();

                        Toast.makeText(context, "Product updated",
                                Toast.LENGTH_SHORT).show();

                    } catch (NumberFormatException e) {
                        Toast.makeText(context, "Enter valid price and quantity",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }

    private static class ViewHolder {
        TextView txtName;
        TextView txtDescription;
        TextView txtPrice;
        TextView txtQuantity;
        Button btnMenu;
    }
}
