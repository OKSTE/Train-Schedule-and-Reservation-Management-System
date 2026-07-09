package models;

/**
 * SE2 Project - Group Work
 * Handles user and system staff accounts for the Train Reservation System.
 */
public class User {
    // Customizing field names to decouple from old codebases
    private int systemUserId;
    private String fullName;
    private String userEmail;
    private String accountPassword;
    private String accessRole; // e.g., "ADMIN" or "STAFF"

    public User(int systemUserId, String fullName, String userEmail, String accountPassword, String accessRole) {
        this.systemUserId = systemUserId;
        this.fullName = fullName;
        this.userEmail = userEmail;
        this.accountPassword = accountPassword;
        this.accessRole = accessRole;
    }

    // Custom Getters for current setup
    public int getSystemUserId()       { return systemUserId; }
    public String getFullName()        { return fullName; }
    public String getUserEmail()       { return userEmail; }
    public String getAccountPassword() { return accountPassword; }
    public String getAccessRole()      { return accessRole; }

    // Custom Setters
    public void setSystemUserId(int systemUserId)             { this.systemUserId = systemUserId; }
    public void setFullName(String fullName)                  { this.fullName = fullName; }
    public void setUserEmail(String userEmail)                { this.userEmail = userEmail; }
    public void setAccountPassword(String accountPassword)    { this.accountPassword = accountPassword; }
    public void setAccessRole(String accessRole)              { this.accessRole = accessRole; }

    @Override
    public String toString() {
        return "User: " + fullName + " | Role: " + accessRole;
    }
}