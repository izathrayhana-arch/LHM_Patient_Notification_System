/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.model;//33126924@izath
public class Practitioner extends  Contact  {
   private String practitionerId;
    private String role;

    public Practitioner(String contactId, String practitionerId,
            String name, String email, String phoneNumber,
            String role) {

        super(contactId, name, email, phoneNumber);

        this.practitionerId = practitionerId;
        this.role = role;
    }

    public String getPractitionerId() {
        return practitionerId;
    }

    public String getRole() {
        return role;
    }

    public void sendNotification() {
        System.out.println("Practitioner " + name
                + " initiates a notification.");
    }

 public boolean authorizeRepeatPrescription(boolean approved) {
    if (approved) {
        System.out.println("Practitioner " + name
                + " approves the repeat prescription.");
    } else {
        System.out.println("Practitioner " + name
                + " rejects the repeat prescription.");
    }
    return approved;
} 

    public void prepareEstimate() {
        System.out.println("Practitioner " + name
                + " prepares the treatment estimate.");
    }

   public void receiveNotification() {
    System.out.println("Practitioner " + name
            + " received a notification.");
}
}