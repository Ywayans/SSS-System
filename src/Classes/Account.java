/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author Administrator
 */
public abstract class Account {
    
    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String email;
    private String contactNumber;
    private String civilStatus;
    private String gender;
    private String referenceNumber;
    private String password;

    public Account(String firstName, String middleName, String lastName, String address, String email, String contactNumber, String civilStatus, String gender, String referenceNumber, String password) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.address = address;
        this.email = email;
        this.contactNumber = contactNumber;
        this.civilStatus = civilStatus;
        this.gender = gender;
        this.referenceNumber = referenceNumber;
        this.password = password;
    }

    public String getReferenceNumber() { 
        return referenceNumber; 
    }
    
    public String getPassword() { 
        return password; 
    }
    
    public void setPassword(String password) { 
        this.password = password; 
    }

    public abstract void displayInfo();
    
}
