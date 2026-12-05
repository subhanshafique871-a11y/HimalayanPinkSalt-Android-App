
package com.example.himalayanpinksalt;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.tabs.TabLayout;
import androidx.core.view.GravityCompat;

public class DashboardActivity extends AppCompatActivity {

 private DrawerLayout drawerLayout;
 private TabLayout dashboardTabs;
 private String email;

 private static final int MENU_PROFILE = 101;
 private static final int MENU_SETTINGS = 102;
 private static final int MENU_LOGOUT = 103;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
  super.onCreate(savedInstanceState);
  setContentView(R.layout.activity_dashboard);

  drawerLayout = findViewById(R.id.drawerLayout);
  dashboardTabs = findViewById(R.id.dashboardTabs);

  TextView welcome = findViewById(R.id.txtWelcome);

  String got = getIntent().getStringExtra("userEmail");
  email = (got == null || got.trim().isEmpty())
          ? AuthStore.getEmail(this) : got;

  welcome.setText("Welcome, " + AuthStore.getName(this) + "!\n" + email);

  setupTabs();
  setupDashboardButtons();
  setupDrawer();
 }

 private void setupTabs() {

  dashboardTabs.addTab(dashboardTabs.newTab().setText("Dashboard"));
  dashboardTabs.addTab(dashboardTabs.newTab().setText("Products"));
  dashboardTabs.addTab(dashboardTabs.newTab().setText("Orders"));

  dashboardTabs.addOnTabSelectedListener(
          new TabLayout.OnTabSelectedListener() {

           @Override
           public void onTabSelected(TabLayout.Tab tab) {

            switch (tab.getPosition()) {

             case 0:
              Toast.makeText(DashboardActivity.this,
                      "Dashboard selected",
                      Toast.LENGTH_SHORT).show();
              break;

             case 1:
              openProducts();
              break;

             case 2:
              module("Orders");
              break;
            }
           }

           @Override
           public void onTabUnselected(TabLayout.Tab tab) {
           }

           @Override
           public void onTabReselected(TabLayout.Tab tab) {
           }
          });
 }

 private void setupDashboardButtons() {

  findViewById(R.id.btnProducts).setOnClickListener(v -> openProducts());

  findViewById(R.id.btnOrders).setOnClickListener(v -> module("Orders"));

  findViewById(R.id.btnAbout).setOnClickListener(v -> module("About Us"));

  findViewById(R.id.btnContact).setOnClickListener(v -> module("Contact Us"));

  findViewById(R.id.btnProfile).setOnClickListener(v -> openProfile());

  findViewById(R.id.btnBack).setOnClickListener(v -> finish());

  findViewById(R.id.btnDrawer).setOnClickListener(v -> {
   if (!drawerLayout.isDrawerOpen(GravityCompat.START)) {
    drawerLayout.openDrawer(GravityCompat.START);
   } else {
    drawerLayout.closeDrawer(GravityCompat.START);
   }
  });
 }

 private void setupDrawer() {

  findViewById(R.id.navDashboard).setOnClickListener(v -> {
   drawerLayout.closeDrawers();
   dashboardTabs.selectTab(dashboardTabs.getTabAt(0));
  });

  findViewById(R.id.navProducts).setOnClickListener(v -> {
   drawerLayout.closeDrawers();
   openProducts();
  });

  findViewById(R.id.navOrders).setOnClickListener(v -> {
   drawerLayout.closeDrawers();
   module("Orders");
  });

  findViewById(R.id.navAbout).setOnClickListener(v -> {
   drawerLayout.closeDrawers();
   module("About Us");
  });

  findViewById(R.id.navContact).setOnClickListener(v -> {
   drawerLayout.closeDrawers();
   module("Contact Us");
  });

  findViewById(R.id.navProfile).setOnClickListener(v -> {
   drawerLayout.closeDrawers();
   openProfile();
  });

  findViewById(R.id.navLogout).setOnClickListener(v -> {
   drawerLayout.closeDrawers();
   logout();
  });
 }

 private void openProducts() {

  Intent intent = new Intent(this, ProductsActivity.class);
  startActivity(intent);
 }

 private void openProfile() {

  Intent intent = new Intent(this, ProfileActivity.class);
  intent.putExtra("userEmail", email);
  startActivity(intent);
 }

 private void module(String name) {

  Toast.makeText(this,
          name + " module selected",
          Toast.LENGTH_SHORT).show();
 }

 private void logout() {

  new androidx.appcompat.app.AlertDialog.Builder(this)
          .setTitle("Logout")
          .setMessage("Are you sure you want to logout?")
          .setNegativeButton("Cancel", null)
          .setPositiveButton("Logout", (dialog, which) -> {

           Intent intent = new Intent(this, LoginActivity.class);
           intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                   Intent.FLAG_ACTIVITY_CLEAR_TASK);
           startActivity(intent);
           finish();
          })
          .show();
 }

 @Override
 public boolean onCreateOptionsMenu(Menu menu) {

  menu.add(0, MENU_PROFILE, 0, "My Profile");
  menu.add(0, MENU_SETTINGS, 1, "Settings");
  menu.add(0, MENU_LOGOUT, 2, "Logout");

  return true;
 }

 @Override
 public boolean onOptionsItemSelected(MenuItem item) {

  int id = item.getItemId();

  if (id == MENU_PROFILE) {
   openProfile();
   return true;
  }

  if (id == MENU_SETTINGS) {
   module("Settings");
   return true;
  }

  if (id == MENU_LOGOUT) {
   logout();
   return true;
  }

  return super.onOptionsItemSelected(item);
 }
}
