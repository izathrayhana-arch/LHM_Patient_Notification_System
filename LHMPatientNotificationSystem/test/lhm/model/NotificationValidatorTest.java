
package lhm.model;

import lhm.channel.INotificationChannel;
import org.junit.Test;
import static org.junit.Assert.*;

public class NotificationValidatorTest {

    // A simulated channel that always returns a successful result.
    private final INotificationChannel testChannel =
            new INotificationChannel() {
        @Override
        public boolean send(String recipient, String message) {
            return true;
        }
    };

    // Creates a sample patient with valid contact details.
    private Patient createPatient() {
        return new Patient(
                "C001",
                "P001",
                "Test Patient",
                "sam@gmail.com",
                "0501234567",
                "Email"
        );
    }

    // Creates the practitioner who sends the notification.
    private Practitioner createPractitioner() {
        return new Practitioner(
                "C002",
                "PR001",
                "Dr. Ahmed",
                "doctor@example.com",
                "0509876543",
                "Doctor"
        );
    }

    // Creates another practitioner who can receive a notification.
    private Practitioner createOtherPractitioner() {
        return new Practitioner(
                "C003",
                "PR002",
                "Dr. Sarah",
                "sarah@example.com",
                "0507654321",
                "Consultant"
        );
    }

    // Attaches the patient and initiating practitioner to a notification.
    private void attachPeople(Notification notification) {
        notification.setPatient(createPatient());
        notification.setPractitioner(createPractitioner());
    }

    // Test 1: A null notification should not be valid.
    @Test
    public void testNullNotificationIsInvalid() {

        assertFalse(NotificationValidator.isValid(null));
    }

    // Test 2: A valid appointment notification should pass validation.
    @Test
    public void testValidAppointmentNotification() {

        Notification notification = new AppointmentNotification(
                "sam@gmail.com",
                "A001",
                "Monday 10 AM",
                "Room 204",
                "Dr. Ahmed",
                testChannel
        );

        attachPeople(notification);

        assertTrue(NotificationValidator.isValid(notification));
    }

    // Test 3: An empty recipient should be rejected.
    @Test
    public void testInvalidRecipient() {

        Notification notification = new AppointmentNotification(
                " ",
                "A001",
                "Monday 10 AM",
                "Room 204",
                "Dr. Ahmed",
                testChannel
        );

        attachPeople(notification);

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 4: A notification without a channel should be rejected.
    @Test
    public void testMissingChannel() {

        Notification notification = new AppointmentNotification(
                "sam@gmail.com",
                "A001",
                "Monday 10 AM",
                "Room 204",
                "Dr. Ahmed",
                null
        );

        attachPeople(notification);

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 5: A notification without a patient recipient should be rejected.
    @Test
    public void testMissingPatient() {

        Notification notification = new AppointmentNotification(
                "sam@gmail.com",
                "A001",
                "Monday 10 AM",
                "Room 204",
                "Dr. Ahmed",
                testChannel
        );

        notification.setPractitioner(createPractitioner());

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 6: Invalid patient contact details should be rejected.
    @Test
    public void testInvalidPatientContact() {

        Patient invalidPatient = new Patient(
                "C001",
                "P001",
                "Test Patient",
                "invalid-email",
                "abc",
                "Email"
        );

        Notification notification = new AppointmentNotification(
                "invalid-email",
                "A001",
                "Monday 10 AM",
                "Room 204",
                "Dr. Ahmed",
                testChannel
        );

        notification.setPatient(invalidPatient);
        notification.setPractitioner(createPractitioner());

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 7: A notification without an initiating practitioner is invalid.
    @Test
    public void testMissingPractitioner() {

        Notification notification = new AppointmentNotification(
                "sam@gmail.com",
                "A001",
                "Monday 10 AM",
                "Room 204",
                "Dr. Ahmed",
                testChannel
        );

        notification.setPatient(createPatient());

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 8: Missing appointment information should be rejected.
    @Test
    public void testMissingAppointmentDetails() {

        Notification notification = new AppointmentNotification(
                "sam@gmail.com",
                "",
                "Monday 10 AM",
                "Room 204",
                "Dr. Ahmed",
                testChannel
        );

        attachPeople(notification);

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 9: A valid prescription notification should pass validation.
    @Test
    public void testValidPrescriptionNotification() {

        Notification notification = new PrescriptionNotification(
                "sam@gmail.com",
                "RX001",
                "Sample medication",
                "30-12-2026",
                "Main Pharmacy",
                testChannel
        );

        attachPeople(notification);

        assertTrue(NotificationValidator.isValid(notification));
    }

    // Test 10: Missing prescription information should be rejected.
    @Test
    public void testMissingPrescriptionDetails() {

        Notification notification = new PrescriptionNotification(
                "sam@gmail.com",
                "RX001",
                "",
                "30-12-2026",
                "Main Pharmacy",
                testChannel
        );

        attachPeople(notification);

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 11: A valid treatment estimate should pass validation.
    @Test
    public void testValidEstimateNotification() {

        Notification notification = new EstimateNotification(
                "sam@gmail.com",
                "E001",
                "Dental treatment",
                500.00,
                "30-12-2026",
                testChannel
        );

        attachPeople(notification);

        assertTrue(NotificationValidator.isValid(notification));
    }

    // Test 12: An estimate with zero cost should be rejected.
    @Test
    public void testZeroEstimatedCost() {

        Notification notification = new EstimateNotification(
                "sam@gmail.com",
                "E001",
                "Dental treatment",
                0.00,
                "30-12-2026",
                testChannel
        );

        attachPeople(notification);

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 13: An estimate with a negative cost should be rejected.
    @Test
    public void testNegativeEstimatedCost() {

        Notification notification = new EstimateNotification(
                "sam@gmail.com",
                "E001",
                "Dental treatment",
                -100.00,
                "30-12-2026",
                testChannel
        );

        attachPeople(notification);

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 14: An estimate without procedure details should be rejected.
    @Test
    public void testMissingEstimateDetails() {

        Notification notification = new EstimateNotification(
                "sam@gmail.com",
                "E001",
                "",
                500.00,
                "30-12-2026",
                testChannel
        );

        attachPeople(notification);

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 15: A practitioner should also be allowed to receive a notification.
    @Test
    public void testValidPractitionerRecipient() {

        Notification notification = new AppointmentNotification(
                "sarah@example.com",
                "A002",
                "Friday 2 PM",
                "Room 205",
                "Dr. Ahmed",
                testChannel
        );

        notification.setPractitioner(createPractitioner());
        notification.setRecipientPractitioner(createOtherPractitioner());

        assertTrue(NotificationValidator.isValid(notification));
    }

    // Test 16: A notification should not have both recipient types assigned.
    @Test
    public void testBothRecipientTypesAreInvalid() {

        Notification notification = new AppointmentNotification(
                "sam@gmail.com",
                "A003",
                "Monday 10 AM",
                "Room 204",
                "Dr. Ahmed",
                testChannel
        );

        attachPeople(notification);
        notification.setRecipientPractitioner(createOtherPractitioner());

        assertFalse(NotificationValidator.isValid(notification));
    }

    // Test 17: The destination must match the assigned patient's contact details.
    @Test
    public void testRecipientDoesNotMatchPatientContact() {

        Notification notification = new AppointmentNotification(
                "someoneelse@gmail.com",
                "A004",
                "Monday 10 AM",
                "Room 204",
                "Dr. Ahmed",
                testChannel
        );

        attachPeople(notification);

        assertFalse(NotificationValidator.isValid(notification));
    }
}
