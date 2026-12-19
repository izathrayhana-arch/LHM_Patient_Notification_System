/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.model;
//33126924@izath
public class Patient extends Contact {
    private String patientId;
    private String fullName;
    private String preferredChannel;

    public Patient(String contactId, String patientId,
            String fullName, String email,
            String phoneNumber, String preferredChannel) {

        super(contactId, fullName, email, phoneNumber);

        this.patientId = patientId;
        this.fullName = fullName;
        this.preferredChannel = preferredChannel;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPreferredChannel() {
        return preferredChannel;
    }



    public void receiveNotification() {
        System.out.println("Patient " + fullName
                + " received a notification.");
    }
}
    
