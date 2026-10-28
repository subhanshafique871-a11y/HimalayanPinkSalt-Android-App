package com.example.himalayanpinksalt;
import android.content.Context;
import android.content.SharedPreferences;
public final class AuthStore {
 private static final String PREFS="himalayan_pink_salt_users", EMAIL="registered_email", PASSWORD="registered_password", NAME="registered_name";
 private AuthStore() {}
 private static SharedPreferences prefs(Context c){return c.getSharedPreferences(PREFS,Context.MODE_PRIVATE);}
 public static void saveUser(Context c,String name,String email,String password){prefs(c).edit().putString(NAME,name).putString(EMAIL,email.trim().toLowerCase()).putString(PASSWORD,password).apply();}
 public static boolean loginMatches(Context c,String email,String password){return prefs(c).getString(EMAIL,"").equals(email.trim().toLowerCase()) && prefs(c).getString(PASSWORD,"").equals(password);}
 public static boolean updatePassword(Context c,String email,String password){if(!prefs(c).getString(EMAIL,"").equals(email.trim().toLowerCase()))return false;prefs(c).edit().putString(PASSWORD,password).apply();return true;}
 public static String getName(Context c){return prefs(c).getString(NAME,"Customer");}
 public static String getEmail(Context c){return prefs(c).getString(EMAIL,"");}
}
