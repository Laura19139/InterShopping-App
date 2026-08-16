package com.example.intershopping;

import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiClient {
    private static final String BASE_URL = "https://inventario-backend-production-8c29.up.railway.app/api";

    public static UserSession login(String username, String password) throws IOException {
        JSONObject payload = new JSONObject();
        try {
            payload.put("username", username);
            payload.put("password", password);
        } catch (Exception ignored) {
        }

        JSONObject response = executeRequest("/users/login", "POST", payload);
        JSONObject userJson = response.optJSONObject("user");
        if (userJson == null) {
            userJson = response;
        }

        String name = userJson.optString("name", username);
        String savedUsername = userJson.optString("username", username);
        String token = response.optString("token", response.optString("accessToken", "")).trim();

        return new UserSession(savedUsername, name, token.isEmpty() ? null : token);
    }

    public static UserSession register(String name, String username, String password) throws IOException {
        JSONObject payload = new JSONObject();
        try {
            payload.put("id", 0);
            payload.put("name", name);
            payload.put("username", username);
            payload.put("password", password);
        } catch (Exception ignored) {
        }

        JSONObject response = executeRequest("/users/register", "POST", payload);
        JSONObject userJson = response.optJSONObject("user");
        if (userJson == null) {
            userJson = response;
        }

        String savedName = userJson.optString("name", name);
        String savedUsername = userJson.optString("username", username);
        return new UserSession(savedUsername, savedName, null);
    }

    private static JSONObject executeRequest(String path, String method, JSONObject payload) throws IOException {
        HttpURLConnection connection = (HttpURLConnection) new URL(BASE_URL + path).openConnection();
        connection.setRequestMethod(method);
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(15000);
        connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        connection.setRequestProperty("Accept", "application/json");
        connection.setDoInput(true);

        if (payload != null) {
            connection.setDoOutput(true);
            try (OutputStream outputStream = connection.getOutputStream()) {
                outputStream.write(payload.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
                outputStream.flush();
            }
        }

        int statusCode = connection.getResponseCode();
        InputStream stream = statusCode >= 200 && statusCode < 300 ? connection.getInputStream() : connection.getErrorStream();
        String content = stream == null ? "{}" : new String(stream.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);

        if (statusCode < 200 || statusCode >= 300) {
            String message = "Error en la solicitud";
            try {
                JSONObject errorJson = new JSONObject(content);
                String jsonMessage = errorJson.optString("message", "");
                if (!jsonMessage.isEmpty()) {
                    message = jsonMessage;
                }
            } catch (Exception ignored) {
            }
            throw new IOException(message);
        }

        try {
            return new JSONObject(content);
        } catch (Exception e) {
            return new JSONObject();
        }
    }
}
