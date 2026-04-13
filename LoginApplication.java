/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.login.loginapplication;

import javax.lang.model.SourceVersion;

/**
 *
 * @author masem
 */
import java.util.*;

public class LoginApplication {
    private List<User> users = new ArrayList<>();

    public static void main(String[] args) {
        LoginApplication app = new LoginApplication();
        Scanner scanner = new Scanner(System.in);

        System.out.println("── Account Registration ──");

        // Allow multiple accounts until user decides to stop
        while (true) {
            System.out.print("First Name: ");
            String firstName = scanner.nextLine();

            System.out.print("Last Name: ");
            String lastName = scanner.nextLine();

            System.out.print("Username: ");
            String username = scanner.nextLine();

            System.out.print("Password: ");
            String password = scanner.nextLine();

            System.out.print("Cell Phone: ");
            String cellPhone = scanner.nextLine();

            app.registerUser(firstName, lastName, username, password, cellPhone);

            System.out.print("Do you want to add another account? (yes/no): ");
            String choice = scanner.nextLine();
            if (!choice.equalsIgnoreCase("yes")) {
                break;
            }
        }

        // Login phase
        System.out.println("\n── Login ──");
        System.out.print("Enter username: ");
        String loginUsername = scanner.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = scanner.nextLine();

        String loginStatus = app.returnLoginStatus(loginUsername, loginPassword);
        System.out.println(loginStatus);

        // Show all accounts created
        System.out.println("\n── All Registered Users ──");
        app.printAllUsers();

        scanner.close();
    }

    public void registerUser(String firstName, String lastName,
                             String username, String password,
                             String cellPhone) {
        User newUser = new User(firstName, lastName, username, password, cellPhone);
        users.add(newUser);
        System.out.println("Account created! Welcome, " + firstName + ".");
    }

    public boolean loginUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public String returnLoginStatus(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return "Welcome " + user.getFirstName() + " " + user.getLastName() + ", it is great to see you again.";
            }
        }
        return "Username or password incorrect, please try again.";
    }

    public void printAllUsers() {
        for (User user : users) {
            System.out.println("First Name: " + user.getFirstName());
            System.out.println("Last Name:  " + user.getLastName());
            System.out.println("Username:   " + user.getUsername());
            System.out.println("Password:   " + user.getPassword());
            System.out.println("Cell Phone: " + user.getCellPhone());
            System.out.println("---------------------------");
        }
    }
}

class User {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhone;

    public User(String firstName, String lastName, String username, String password, String cellPhone) {
        this.firstName = firstName;
        this.lastName  = lastName;
        this.username  = username;
        this.password  = password;
        this.cellPhone = cellPhone;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public String getUsername()  { return username; }
    public String getPassword()  { return password; }
    public String getCellPhone() { return cellPhone; }
}