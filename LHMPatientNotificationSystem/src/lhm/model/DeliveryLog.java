/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package lhm.model;
//33126924@izath
import java.time.LocalDateTime;
import java.util.UUID;

public class DeliveryLog {

    private String logId;
    private String notificationId;
    private String recipient;
    private String recipientType;
    private String notificationType;
    private String deliveryStatus;
    private LocalDateTime deliveryTime;
    private int attemptCount;
    private String failureReason;

    public DeliveryLog(String notificationId, String recipient,
            String recipientType, String notificationType,
            String deliveryStatus, int attemptCount) {

        this.logId = UUID.randomUUID().toString();
        this.notificationId = notificationId;
        this.recipient = recipient;
        this.recipientType = recipientType;
        this.notificationType = notificationType;
        this.deliveryStatus = deliveryStatus;
        this.deliveryTime = LocalDateTime.now();
    if (attemptCount < 1) {
    throw new IllegalArgumentException(
            "Attempt count must be at least 1."
    );
    }
       this.attemptCount = attemptCount;

        if ("Failed".equals(deliveryStatus)){
            this.failureReason = "Notification delivery failed.";
        } else {
            this.failureReason = "None";
        }
    }

    public String getLogId() {
        return logId;
    }

    public String getNotificationId() {
        return notificationId;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public String getRecipientType() {
        return recipientType;
    }

    public void displayLog() {

        System.out.println("Log ID: " + logId);
        System.out.println("Notification ID: " + notificationId);
        System.out.println("Recipient: " + recipient);
        System.out.println("Recipient Type: " + recipientType);
        System.out.println("Notification Type: " + notificationType);
        System.out.println("Status: " + deliveryStatus);
        System.out.println("Delivery Time: " + deliveryTime);
        System.out.println("Attempt Count: " + attemptCount);
        System.out.println("Failure Reason: " + failureReason);
    }
}
