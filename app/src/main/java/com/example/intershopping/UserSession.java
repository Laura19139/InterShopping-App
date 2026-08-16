package com.example.intershopping;

import java.io.Serializable;

public class UserSession implements Serializable {
    private final String username;
    private final String name;
    private final String token;

    public UserSession(String username, String name, String token) {
        this.username = username;
        this.name = name;
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    public String getToken() {
        return token;
    }
}
