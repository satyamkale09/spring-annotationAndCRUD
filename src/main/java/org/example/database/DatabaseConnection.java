package org.example.database;

import java.util.ArrayList;
import java.util.List;

public class DatabaseConnection {
    private List<String> users;

    public void init() {
        users = new ArrayList<>();
        System.out.println("Database Connected (Simulated)");
    }

    public void addUser(String user) {
        users.add(user);
    }

    public List<String> getUsers() {
        return users;
    }

    public void cleanUp(){
        System.out.println("Database Disconnected (Simulated)");
    }

}
