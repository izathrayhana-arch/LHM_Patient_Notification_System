
package lhm.component;

import lhm.channel.INotificationChannel;
import lhm.model.*;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;

public class NotificationSystemImplTest {

    // A channel that simulates successful delivery.
    private final INotificationChannel successfulChannel =
            new INotificationChannel() {
        @Override
        public boolean send(String recipient, String message) {
            return true;
        }
    };

    // Creates a sample patient for testing.
    private Patient createPatient() {
        return new Patient(
                "C001",
                "P001",
                "John Smith",
                "patient@email.com",
                "971501234567",
                "Email"
        );
    }

    // Creates the practitioner who sends the notification.
    private Practitioner createPractitioner() {
        return new Practitioner(
                "C002",
                "PR001",
                "Dr. Ahmed",
                "doctor@email.com",
                "971501112233",
                "Doctor"
        );
    }

    // Creates another practitioner who can receive notifications.
    private Practitioner createOtherPractitioner() {
        return new Practitioner(
                "C003",
                "PR002",
                "Dr. Sarah",
                "sarah@email.com",
                "971501234567",
                "Consultant"
        );
    }

    // Creates a valid appointment notification for a patient.
    private AppointmentNotification createAppointment(
            INotificationChannel channel) {

        AppointmentNotification notification =
                new AppointmentNotification(
                        "patient@email.com",
                        "APT001",
                        "Monday at 10 AM",
                        "Room 204",
                        "Dr. Ahmed",
                        channel
                );

        notification.setPatient(createPatient());
        notification.setPractitioner(createPractitioner());

        return notification;
    }

    // Creates a valid prescription notification.
    private PrescriptionNotification createPrescription(
            INotificationChannel channel) {

        PrescriptionNotification notification =
                new PrescriptionNotification(
                        "patient@email.com",
                        "PRE001",
                        "Medication details",
                        "31-12-2026",
                        "Main Pharmacy",
                        channel
                );

        notification.setPatient(createPatient());
        notification.setPractitioner(createPractitioner());

        return notification;
    }

    // Test 1: A valid patient notification should be sent successfully.
    @Test
    public void testSendValidPatientNotification() {

        NotificationSystemImpl system = new NotificationSystemImpl();
        Notification notification = createAppointment(successfulChannel);

        boolean result = system.sendPatientNotification(notification);

        assertTrue(result);
        assertEquals("Successful", notification.getStatus());
    }

    // Test 2: The system should reject a null notification.
    @Test
    public void testSendNullNotification() {

        NotificationSystemImpl system = new NotificationSystemImpl();

        assertFalse(system.sendPatientNotification(null));
    }

    // Test 3: A valid recipient should pass the basic details check.
    @Test
    public void testValidatePatientDetailsWithValidRecipient() {

        NotificationSystemImpl system = new NotificationSystemImpl();

        assertTrue(system.validatePatientDetails("patient@email.com"));
    }

    // Test 4: An empty recipient should be rejected.
    @Test
    public void testValidatePatientDetailsWithEmptyRecipient() {

        NotificationSystemImpl system = new NotificationSystemImpl();

        assertFalse(system.validatePatientDetails(""));
    }

    // Test 5: A null recipient should be rejected.
    @Test
    public void testValidatePatientDetailsWithNullRecipient() {

        NotificationSystemImpl system = new NotificationSystemImpl();

        assertFalse(system.validatePatientDetails(null));
    }

    // Test 6: The system should record a failed delivery.
    @Test
    public void testFailedNotificationDelivery() {

        INotificationChannel failedChannel =
                new INotificationChannel() {
            @Override
            public boolean send(String recipient, String message) {
                return false;
            }
        };

        NotificationSystemImpl system = new NotificationSystemImpl();
        Notification notification = createAppointment(failedChannel);

        assertFalse(system.sendPatientNotification(notification));
        assertEquals("Failed", notification.getStatus());
    }

    // Test 7: The system should retry a failed notification.
    @Test
    public void testRetryNotification() {

        final int[] attempts = {0};

        INotificationChannel retryChannel =
                new INotificationChannel() {
            @Override
            public boolean send(String recipient, String message) {

                attempts[0]++;

                // The first attempt fails and the second succeeds.
                return attempts[0] > 1;
            }
        };

        NotificationSystemImpl system = new NotificationSystemImpl();
        Notification notification = createAppointment(retryChannel);

        assertFalse(system.sendPatientNotification(notification));
        assertTrue(system.retryNotification(notification));

        assertEquals(2, attempts[0]);
        assertEquals("Successful", notification.getStatus());
    }

    // Test 8: The system should return an empty delivery log initially.
    @Test
    public void testGetDeliveryLogs() {

        NotificationSystemImpl system = new NotificationSystemImpl();

        List<DeliveryLog> logs = system.getDeliveryLogs();

        assertNotNull(logs);
        assertTrue(logs.isEmpty());
    }

    // Test 9: A delivery log should be created after recording a result.
    @Test
    public void testRecordDeliveryStatus() {

        NotificationSystemImpl system = new NotificationSystemImpl();
        Notification notification = createAppointment(successfulChannel);

        system.recordDeliveryStatus(notification, true);

        assertEquals(1, system.getDeliveryLogs().size());
    }

    // Test 10: An approved repeat prescription should be sent.
    @Test
    public void testApprovedRepeatPrescription() {

        NotificationSystemImpl system = new NotificationSystemImpl();
        Notification notification = createPrescription(successfulChannel);

        boolean result =
                system.sendRepeatPrescriptionNotification(notification, true);

        assertTrue(result);
        assertEquals("Successful", notification.getStatus());
    }

    // Test 11: A rejected repeat prescription should not be sent.
    @Test
    public void testRejectedRepeatPrescription() {

        NotificationSystemImpl system = new NotificationSystemImpl();
        Notification notification = createPrescription(successfulChannel);

        boolean result =
                system.sendRepeatPrescriptionNotification(notification, false);

        assertFalse(result);
        assertEquals("Pending", notification.getStatus());
    }

    // Test 12: Every delivery attempt should have an attempt count of at least one.
    @Test
    public void testDeliveryAttemptCountIsAtLeastOne() {

        NotificationSystemImpl system = new NotificationSystemImpl();
        Notification notification = createAppointment(successfulChannel);

        system.recordDeliveryStatus(notification, false);

        List<DeliveryLog> logs = system.getDeliveryLogs();

        assertEquals(1, logs.size());
        assertTrue(logs.get(0).getAttemptCount() >= 1);
    }

    // Test 13: A failed delivery should have a failure reason.
    @Test
    public void testFailedDeliveryHasFailureReason() {

        NotificationSystemImpl system = new NotificationSystemImpl();
        Notification notification = createAppointment(successfulChannel);

        system.recordDeliveryStatus(notification, false);

        List<DeliveryLog> logs = system.getDeliveryLogs();

        assertEquals("Failed", logs.get(0).getDeliveryStatus());
        assertNotNull(logs.get(0).getFailureReason());
        assertFalse(logs.get(0).getFailureReason().trim().isEmpty());
    }

    // Test 14: The system should also send notifications to another practitioner.
    @Test
    public void testSendNotificationToAnotherPractitioner() {

        NotificationSystemImpl system = new NotificationSystemImpl();

        AppointmentNotification notification =
                new AppointmentNotification(
                        "sarah@email.com",
                        "APT002",
                        "Friday at 2 PM",
                        "Room 205",
                        "Dr. Ahmed",
                        successfulChannel
                );

        notification.setPractitioner(createPractitioner());
        notification.setRecipientPractitioner(createOtherPractitioner());

        boolean result = system.sendPatientNotification(notification);

        assertTrue(result);
        assertEquals("Successful", notification.getStatus());
        assertEquals(1, system.getDeliveryLogs().size());
        assertEquals(
                "Practitioner",
                system.getDeliveryLogs().get(0).getRecipientType()
        );
    }
}
