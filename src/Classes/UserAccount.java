/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author Administrator
 */


public class UserAccount extends Account implements accountAction {

    public UserAccount(String firstName, String middleName, String lastName, String address, String email, String contactNumber, String civilStatus, String gender, String referenceNumber, String password) {
        super(firstName, middleName, lastName, address, email, contactNumber, civilStatus, gender, referenceNumber, password);
    }

    @Override
    public void register() {
        System.out.println("Account registered successfully!");
    }

    @Override
    public boolean login(String refNumber, String password) {
        return getReferenceNumber().equals(refNumber) && getPassword().equals(password);
    }

    @Override
    public void displayInfo() {
        System.out.println("Reference No: " + getReferenceNumber());
    }
}


