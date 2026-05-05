package com.solvd.itcompany;

import com.solvd.itcompany.dao.impl.mysql.UserDAO;
import com.solvd.itcompany.json.JsonParser;
import com.solvd.itcompany.models.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) throws IOException {
        LOGGER.info("IT Company application started");

        // JSON parsing
        InputStream in = Main.class.getClassLoader().getResourceAsStream("user.json");
        User parsed = JsonParser.deserialize(in);
        LOGGER.info("Parsed from JSON: {}", parsed);

        OutputStream out = Files.newOutputStream(Paths.get("user-output.json"));
        JsonParser.serialize(parsed, out);

        // DAO demo
        UserDAO userDAO = new UserDAO();

        List<User> allUsers = userDAO.getAll();
        LOGGER.info("All users ({}):", allUsers.size());
        allUsers.forEach(u -> LOGGER.info("  {}", u));

        User byEmail = userDAO.findByEmail("john@mail.com");
        LOGGER.info("User by email: {}", byEmail);

        List<User> byDept = userDAO.findByDepartmentId(1L);
        LOGGER.info("Users in department 1: {}", byDept);

        List<User> assignedToTask = userDAO.findAssignedToTask(1L);
        LOGGER.info("Users assigned to task 1: {}", assignedToTask);

        LOGGER.info("IT Company application finished");
    }
}
