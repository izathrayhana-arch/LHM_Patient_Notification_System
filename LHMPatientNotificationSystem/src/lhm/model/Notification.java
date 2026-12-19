/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package lhm.model;

import lhm.channel.INotificationChannel;
import java.time.LocalDateTime;
import java.util.UUID;
//33126924@izath
public abstract class Notification {

    protected String recipient;
    protected INotificationChannel channel;

    protected Patient patient;
    protected Practitioner practitioner;
    protected Practitioner recipientPractitioner;

    protected String notificationId;
    protected String status;
    protected LocalDateTime createdDate;

    public Notification(String recipient,
            INotificationChannel channel) {

        this.recipient = recipient;
        this.channel = channel;
        this.notificationId = UUID.randomUUID().toString();
        this.createdDate = LocalDateTime.now();
        this.status = "Pending";
    }

    public abstract String getMessage();

    public String getRecipient() {
        return recipient;
    }

    public INotificationChannel getChannel() {
        return channel;
    }

    public Patient getPatient() {
        return patient;
    }

    public Practitioner getPractitioner() {
        return practitioner;
    }

    public Practitioner getRecipientPractitioner() {
        return recipientPractitioner;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void setPractitioner(Practitioner practitioner) {
        this.practitioner = practitioner;
    }

    public void setRecipientPractitioner(
            Practitioner recipientPractitioner) {
        this.recipientPractitioner = recipientPractitioner;
    }

    public String getNotificationId() {
        return notificationId;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setChannel(INotificationChannel channel) {
        this.channel = channel;
    }

    public boolean send() {

        if (channel == null) {
            status = "Failed";
            return false;
        }

        boolean success = channel.send(recipient, getMessage());

        status = success ? "Successful" : "Failed";

        return success;
    }

    public String getDetails() {
        return "Notification Type: "
                + getClass().getSimpleName()
                + ", Recipient: " + recipient
                + ", Status: " + status
                + ", Created: " + createdDate;
    }
}
