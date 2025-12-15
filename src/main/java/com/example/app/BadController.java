
package com.example.app;

import org.springframework.web.bind.annotation.*;
import java.sql.*;

@RestController
public class BadController {

    // Hardcoded secret
    private String dbPass = "root123";

    @GetMapping("/user")
    public String getUser(@RequestParam String name) throws Exception {
        // SQL injection
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", dbPass);
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM users WHERE name = '" + name + "'");
        if (rs.next()) return "FOUND";
        return "NOT FOUND";
    }
}
