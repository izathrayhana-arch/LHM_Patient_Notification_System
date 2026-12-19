/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.model;
import lhm.channel.INotificationChannel;
public class PrescriptionNotification extends Notification {
//33126924@izath
    private String prescriptionId;
    private String medicationDetails;
    private String validUntilDate;
    private String dispensingLocation;

    public PrescriptionNotification(
            String recipient,
            String prescriptionId,
            String medicationDetails,
            String validUntilDate,
            String dispensingLocation,
            INotificationChannel channel) {

        super(recipient, channel);

        this.prescriptionId = prescriptionId;
        this.medicationDetails = medicationDetails;
        this.validUntilDate = validUntilDate;
        this.dispensingLocation = dispensingLocation;
    }
    public String getPrescriptionId() {
        return prescriptionId;
    }
    public String getMedicationDetails() {
        return medicationDetails;
    }
    public String getValidUntilDate() {
        return validUntilDate;
    }
    public String getDispensingLocation() {
        return dispensingLocation;
    }
    public String prepareMessage() {
        return "Your repeat prescription is ready. "
                + "Medication: " + medicationDetails
                + ". Valid until: " + validUntilDate
                + ". Collection location: " + dispensingLocation + ".";
    }
    @Override
    public String getMessage() {
        return "Prescription update: " + prepareMessage();
    }
}