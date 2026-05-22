package org.example.repository;

import org.example.database.DatabaseConnection;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private DatabaseConnection db;

    public UserRepository(DatabaseConnection db) {
        this.db = db;
    }

    public void addUser(String user) {
        db.addUser(user);
    }

    public List<String> getUsers() {
        return db.getUsers();
    }

}
