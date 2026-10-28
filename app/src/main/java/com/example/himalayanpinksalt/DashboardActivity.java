package com.example.himalayanpinksalt;
import android.content.Intent;import android.os.Bundle;import android.widget.*;import androidx.appcompat.app.AppCompatActivity;
public class DashboardActivity extends AppCompatActivity {
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_dashboard);TextView welcome = findViewById(R.id.txtWelcome);String got=getIntent().getStringExtra("userEmail");final String email=(got==null||got.trim().isEmpty())?AuthStore.getEmail(this):got;welcome.setText("Welcome, "+AuthStore.getName(this)+"!\n"+email);findViewById(R.id.btnProducts).setOnClickListener(v->module("Products"));findViewById(R.id.btnOrders).setOnClickListener(v->module("Orders"));findViewById(R.id.btnAbout).setOnClickListener(v->module("About Us"));findViewById(R.id.btnContact).setOnClickListener(v->module("Contact"));findViewById(R.id.btnProfile).setOnClickListener(v->{Intent i=new Intent(this,ProfileActivity.class);i.putExtra("userEmail",email);startActivity(i);});findViewById(R.id.btnBack).setOnClickListener(v->finish());}
 private void module(String s){Toast.makeText(this,s+" module selected",Toast.LENGTH_SHORT).show();}
}
