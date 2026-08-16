package com.example.intershopping;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONObject;

public class SessionManager {
    private static final String PREFS_NAME = "intershopping_session";
    private static final String KEY_SESSION = "current_session";

    public static void saveSession(Context context, UserSession session) {
        JSONObject json = new JSONObject();
        try {
            json.put("username", session.getUsername());
            json.put("name", session.getName());
            json.put("token", session.getToken());
        } catch (Exception ignored) {
        }

        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        sharedPreferences.edit().putString(KEY_SESSION, json.toString()).apply();
    }

    public static UserSession getCurrentSession(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String data = sharedPreferences.getString(KEY_SESSION, null);
        if (data == null) {
            return null;
        }

        try {
            JSONObject json = new JSONObject(data);
            String username = json.optString("username", "");
            String name = json.optString("name", "");
            String token = json.optString("token", "");
            if (username.isEmpty() && name.isEmpty()) {
                return null;
            }
            return new UserSession(username, name, token.isEmpty() ? null : token);
        } catch (Exception e) {
            return null;
        }
    }

    public static void clearSession(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        sharedPreferences.edit().remove(KEY_SESSION).apply();
    }
}
