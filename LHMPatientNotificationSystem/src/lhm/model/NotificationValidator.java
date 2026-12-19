/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package lhm.model;
//33126924@izath
public class NotificationValidator {

    public static boolean isValid(Notification notification) {

        if (notification == null) {
            return false;
        }

        if (notification.getRecipient() == null
                || notification.getRecipient().trim().isEmpty()) {
            return false;
        }

        if (notification.getChannel() == null) {
            return false;
        }

        // Check the initiating practitioner
        if (notification.getPractitioner() == null
                || notification.getPractitioner().getName() == null
                || notification.getPractitioner().getName().trim().isEmpty()) {
            return false;
        }

        // Check the recipient
        boolean validPatient = notification.getPatient() != null
                && notification.getPatient().validateContact();

        boolean validPractitioner =
                notification.getRecipientPractitioner() != null
                && notification.getRecipientPractitioner().validateContact();

        if (!validPatient && !validPractitioner) {
            return false;
        }

        // Do not allow both recipient types for one notification
        if (validPatient && validPractitioner) {
            return false;
        }
        // Check that the notification recipient matches the contact details
if (validPatient) {

    String email = notification.getPatient().getEmail();
    String phone = notification.getPatient().getPhoneNumber();

    if (!notification.getRecipient().equals(email)
            && !notification.getRecipient().equals(phone)) {
        return false;
    }
}

if (validPractitioner) {

    String email = notification.getRecipientPractitioner().getEmail();
    String phone = notification.getRecipientPractitioner().getPhoneNumber();

    if (!notification.getRecipient().equals(email)
            && !notification.getRecipient().equals(phone)) {
        return false;
    }
}
        // Check message
        if (notification.getMessage() == null
                || notification.getMessage().trim().isEmpty()) {
            return false;
        }

        if (notification instanceof AppointmentNotification) {

            AppointmentNotification appointment =
                    (AppointmentNotification) notification;

            return notEmpty(appointment.getAppointmentId())
                    && notEmpty(appointment.getAppointmentDateTime())
                    && notEmpty(appointment.getClinicRoom())
                    && notEmpty(appointment.getClinicianName());
        }

        if (notification instanceof PrescriptionNotification) {

            PrescriptionNotification prescription =
                    (PrescriptionNotification) notification;

            return notEmpty(prescription.getPrescriptionId())
                    && notEmpty(prescription.getMedicationDetails())
                    && notEmpty(prescription.getValidUntilDate())
                    && notEmpty(prescription.getDispensingLocation());
        }

        if (notification instanceof EstimateNotification) {

            EstimateNotification estimate =
                    (EstimateNotification) notification;

            return notEmpty(estimate.getEstimateId())
                    && notEmpty(estimate.getProcedureSummary())
                    && estimate.getEstimatedCost() > 0
                    && notEmpty(estimate.getQuoteExpiryDate());
        }
// Check that the notification recipient matches the contact details
if (validPatient) {
    String email = notification.getPatient().getEmail();
    String phone = notification.getPatient().getPhoneNumber();

    if (!notification.getRecipient().equals(email)
            && !notification.getRecipient().equals(phone)) {
        return false;
    }
}

if (validPractitioner) {
    String email = notification.getRecipientPractitioner().getEmail();
    String phone = notification.getRecipientPractitioner().getPhoneNumber();

    if (!notification.getRecipient().equals(email)
            && !notification.getRecipient().equals(phone)) {
        return false;
    }
}
        return false;
    }
   
    private static boolean notEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
