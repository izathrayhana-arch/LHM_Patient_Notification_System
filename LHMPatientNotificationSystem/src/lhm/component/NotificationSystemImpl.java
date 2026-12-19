
package lhm.component;

import lhm.model.Notification;
import lhm.model.DeliveryLog;
import lhm.model.NotificationValidator;
import lhm.model.PrescriptionNotification;

import java.util.ArrayList;
import java.util.List;

public class NotificationSystemImpl implements INotificationSystem {

    private List<DeliveryLog> deliveryLogs = new ArrayList<>();

    @Override
    public boolean sendPatientNotification(Notification notification) {

        if (!NotificationValidator.isValid(notification)) {
            System.out.println("Invalid notification details.");
            return false;
        }

        boolean success = notification.send();

        recordDeliveryStatus(notification, success);

        if (success) {

            if (notification.getPatient() != null) {

                notification.getPatient().receiveNotification();

            } else if (notification.getRecipientPractitioner() != null) {

                notification.getRecipientPractitioner().receiveNotification();
            }

        } else {
            handleDeliveryFailure(notification);
        }

        return success;
    }

    public boolean retryNotification(Notification notification) {

    System.out.println("\n=== RETRYING NOTIFICATION ===");

    if (notification == null) {
        return false;
    }

    if (!"Failed".equals(notification.getStatus())) {
        System.out.println("Only failed notifications can be retried.");
        return false;
    }

    if (!NotificationValidator.isValid(notification)) {
        System.out.println("Cannot retry: invalid notification details.");
        return false;
    }

    return sendPatientNotification(notification);
}

    @Override
    public boolean validatePatientDetails(String recipient) {

        return recipient != null && !recipient.trim().isEmpty();
    }

    @Override
    public void recordDeliveryStatus(
            Notification notification, boolean success) {

        String status = success ? "Successful" : "Failed";
        int attemptCount = 1;

        for (DeliveryLog log : deliveryLogs) {

            if (log.getNotificationId() != null
                    && log.getNotificationId().equals(
                            notification.getNotificationId())) {

                attemptCount = Math.max(
                        attemptCount,
                        log.getAttemptCount() + 1
                );
            }
        }

        String recipientType;

        if (notification.getPatient() != null) {
            recipientType = "Patient";
        } else {
            recipientType = "Practitioner";
        }

        DeliveryLog log = new DeliveryLog(
                notification.getNotificationId(),
                notification.getRecipient(),
                recipientType,
                notification.getClass().getSimpleName(),
                status,
                attemptCount
        );

        deliveryLogs.add(log);

        log.displayLog();
    }

    @Override
    public void handleDeliveryFailure(Notification notification) {

        System.out.println("Delivery failed for: "
                + notification.getRecipient());

        System.out.println("Please try sending the notification again.");
    }

    public void displayAllDeliveryLogs() {

        System.out.println("\n=== ALL DELIVERY LOGS ===");

        for (DeliveryLog log : deliveryLogs) {
            log.displayLog();
            System.out.println("----------------------");
        }
    }

    public List<DeliveryLog> getDeliveryLogs() {

        return new ArrayList<>(deliveryLogs);
    }

    public boolean sendRepeatPrescriptionNotification(
            Notification notification, boolean approved) {

        if (!(notification instanceof PrescriptionNotification)) {
            System.out.println("Invalid prescription notification.");
            return false;
        }

        if (notification.getPractitioner() == null) {
            System.out.println("Practitioner details are missing.");
            return false;
        }

        boolean authorised = notification.getPractitioner()
                .authorizeRepeatPrescription(approved);

        if (!authorised) {
            System.out.println("Prescription was not authorised.");
            return false;
        }

        return sendPatientNotification(notification);
    }
}
