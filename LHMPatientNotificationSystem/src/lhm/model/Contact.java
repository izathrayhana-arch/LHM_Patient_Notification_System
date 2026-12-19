/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.model;
//33126924@izath
public abstract  class Contact {
    protected String contactId;
    protected String name;
    protected String email;
    protected String phoneNumber;
    public Contact(String contactId, String name,
            String email, String phoneNumber) {

        this.contactId = contactId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getContactId() {
        return contactId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setContactDetails(String email, String phoneNumber) {
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getContactDetails() {
        return "Email: " + email + ", Phone: " + phoneNumber;
    }
public boolean validateContact() {

    boolean validEmail = email != null
            && email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            );

    boolean validPhone = phoneNumber != null
            && phoneNumber.matches("^\\+?[0-9]{7,15}$");

    return validEmail || validPhone;
}}
