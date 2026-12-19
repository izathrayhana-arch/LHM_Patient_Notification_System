
package lhm.main;
//33126924@izath
import lhm.service.SimulatedMessagingProvider;
import lhm.channel.EmailChannel;
import lhm.channel.SMSChannel;
import lhm.channel.PortalChannel;
import lhm.component.NotificationSystemImpl;
import lhm.model.AppointmentNotification;
import lhm.model.PrescriptionNotification;
import lhm.model.EstimateNotification;
import lhm.model.Notification;
import lhm.model.Patient;
import lhm.model.Practitioner;
import lhm.channel.INotificationChannel;

public class Main {

    public static void main(String[] args) {

        SimulatedMessagingProvider provider =
                new SimulatedMessagingProvider();

        EmailChannel email = new EmailChannel(provider);
        SMSChannel sms = new SMSChannel(provider);
        PortalChannel portal = new PortalChannel(provider);

        NotificationSystemImpl system =
                new NotificationSystemImpl();

        Patient patient = new Patient(
                "C001", "P001", "John Smith",
                "patient@email.com", "0501234567", "Email"
        );

        Practitioner practitioner = new Practitioner(
                "C002", "PR001", "Dr. Ahmed",
                "doctor@email.com", "0509876543", "Doctor"
        );

        // Additional practitioner
        Practitioner otherPractitioner = new Practitioner(
                "C003", "PR002", "Dr. Sarah",
                "sarah@email.com", "0507654321", "Consultant"
        );

        System.out.println("=== LHM PATIENT NOTIFICATION SYSTEM ===");

        // 1. Appointment notification to patient
        Notification appointment = new AppointmentNotification(
                "patient@email.com",
                "A001",
                "Monday at 10 AM",
                "Room 204",
                "Dr. Ahmed",
                email
        );

        appointment.setPatient(patient);
        appointment.setPractitioner(practitioner);

        system.sendPatientNotification(appointment);

        // 2. Appointment notification to the other practitioner
        System.out.println("\n=== APPOINTMENT NOTIFICATION TO PRACTITIONER ===");

        Notification practitionerAppointment =
                new AppointmentNotification(
                        "sarah@email.com",
                        "A001",
                        "Monday at 10 AM",
                        "Room 204",
                        "Dr. Ahmed",
                        email
                );

        practitionerAppointment.setPractitioner(practitioner);
        practitionerAppointment.setRecipientPractitioner(
                otherPractitioner
        );

        system.sendPatientNotification(practitionerAppointment);

        System.out.println("--------------------------------");

        // 3. Repeat prescription notification
        Notification prescription = new PrescriptionNotification(
                "0501234567",
                "PRES001",
                "Medicine A",
                "20 December 2026",
                "LHM Pharmacy",
                sms
        );

        prescription.setPatient(patient);
        prescription.setPractitioner(practitioner);

        system.sendRepeatPrescriptionNotification(prescription, true);

        System.out.println("--------------------------------");

        // 4. Prescription rejection test
        System.out.println("=== PRESCRIPTION REJECTION TEST ===");

        Notification rejectedPrescription = new PrescriptionNotification(
                "0501234567",
                "PRES002",
                "Medicine B",
                "25 December 2026",
                "LHM Pharmacy",
                sms
        );

        rejectedPrescription.setPatient(patient);
        rejectedPrescription.setPractitioner(practitioner);

        system.sendRepeatPrescriptionNotification(
                rejectedPrescription, false
        );

        System.out.println("--------------------------------");

        // 5. Treatment estimate notification
        practitioner.prepareEstimate();

        Notification estimate = new EstimateNotification(
                "patient@email.com",
                "EST001",
                "Dental treatment",
                1500.00,
                "31 December 2026",
                portal
        );

        estimate.setPatient(patient);
        estimate.setPractitioner(practitioner);

        system.sendPatientNotification(estimate);

        System.out.println("--------------------------------");

        // 6. Separate practitioner-to-practitioner notification
        System.out.println("=== PRACTITIONER NOTIFICATION TEST ===");

        Notification practitionerNotification =
                new AppointmentNotification(
                        "sarah@email.com",
                        "A007",
                        "Friday at 2 PM",
                        "Room 205",
                        "Dr. Ahmed",
                        email
                );

        practitionerNotification.setPractitioner(practitioner);
        practitionerNotification.setRecipientPractitioner(
                otherPractitioner
        );

        system.sendPatientNotification(practitionerNotification);

        System.out.println("--------------------------------");

        // 7. Validation tests
        System.out.println("=== VALIDATION TEST ===");

        // Test 1: Empty recipient
        Notification invalidRecipient =
                new AppointmentNotification(
                        "",
                        "A002",
                        "Tuesday at 11 AM",
                        "Room 105",
                        "Dr. Ahmed",
                        email
                );

        invalidRecipient.setPatient(patient);
        invalidRecipient.setPractitioner(practitioner);

        system.sendPatientNotification(invalidRecipient);

        // Test 2: Missing channel
        Notification missingChannel =
                new AppointmentNotification(
                        "patient@email.com",
                        "A003",
                        "Wednesday at 2 PM",
                        "Room 106",
                        "Dr. Ahmed",
                        null
                );

        missingChannel.setPatient(patient);
        missingChannel.setPractitioner(practitioner);

        system.sendPatientNotification(missingChannel);

        // Test 3: Empty appointment details
        Notification emptyMessage =
                new AppointmentNotification(
                        "patient@email.com",
                        "A004",
                        "   ",
                        "Room 107",
                        "Dr. Ahmed",
                        email
                );

        emptyMessage.setPatient(patient);
        emptyMessage.setPractitioner(practitioner);

        system.sendPatientNotification(emptyMessage);

        System.out.println("--------------------------------");

        // 8. Failed delivery test
        System.out.println("=== FAILED DELIVERY TEST ===");

        INotificationChannel failedChannel =
                new INotificationChannel() {

            @Override
            public boolean send(String recipient, String message) {
                System.out.println("Simulated delivery failure.");
                return false;
            }
        };

        Notification failedNotification =
                new AppointmentNotification(
                        "patient@email.com",
                        "A005",
                        "Thursday at 9 AM",
                        "Room 108",
                        "Dr. Ahmed",
                        failedChannel
                );

        failedNotification.setPatient(patient);
        failedNotification.setPractitioner(practitioner);

        system.sendPatientNotification(failedNotification);

        System.out.println("--------------------------------");

        // 9. Retry notification test
        System.out.println("=== RETRY NOTIFICATION TEST ===");

        INotificationChannel retryChannel =
                new INotificationChannel() {

            private int attempts = 0;

            @Override
            public boolean send(String recipient, String message) {

                attempts++;

                if (attempts == 1) {
                    System.out.println("First attempt failed.");
                    return false;
                }

                System.out.println("Second attempt successful.");
                return true;
            }
        };

        Notification retryNotification =
                new AppointmentNotification(
                        "patient@email.com",
                        "A006",
                        "Friday at 11 AM",
                        "Room 110",
                        "Dr. Ahmed",
                        retryChannel
                );

        retryNotification.setPatient(patient);
        retryNotification.setPractitioner(practitioner);

        // First attempt
        system.sendPatientNotification(retryNotification);

        // Retry the same notification
        system.retryNotification(retryNotification);

        System.out.println("--------------------------------");

        // 10. Display all delivery logs
        system.displayAllDeliveryLogs();

        System.out.println("Total logs recorded: "
                + system.getDeliveryLogs().size());
    }
}
