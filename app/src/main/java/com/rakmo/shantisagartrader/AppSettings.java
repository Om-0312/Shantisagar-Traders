package com.rakmo.shantisagartrader;
// Use your actual package name

import android.content.Context;
import android.content.SharedPreferences;

public class AppSettings {

    private static final String PREFS_NAME = "AppPrefs";
    private static final String IP_KEY = "ipAddress";
    private static final String PORT_KEY = "port";

    private SharedPreferences preferences;

    // Constructor to initialize SharedPreferences
    public AppSettings(Context context) {
        preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    // Method to save IP and Port
    public void saveIpAndPort(String ip, String port) {
        preferences.edit().putString(IP_KEY, ip).putString(PORT_KEY, port).apply();
    }

    // Method to retrieve IP
    public String getIp() {
        return preferences.getString(IP_KEY, "192.168.0.110"); // Default IP if not set
    }

    // Method to retrieve Port
    public String getPort() {
        return preferences.getString(PORT_KEY, "8002"); // Default Port if not set
    }
}
