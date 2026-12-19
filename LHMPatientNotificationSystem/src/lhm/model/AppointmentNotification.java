/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.model;
import lhm.channel.INotificationChannel;
public class AppointmentNotification extends Notification {
//33126924@izath
    private String appointmentId;
    private String appointmentDateTime;
    private String clinicRoom;
    private String clinicianName;

    public AppointmentNotification(
            String recipient,
            String appointmentId,
            String appointmentDateTime,
            String clinicRoom,
            String clinicianName,
            INotificationChannel channel) {

        super(recipient, channel);

        this.appointmentId = appointmentId;
        this.appointmentDateTime = appointmentDateTime;
        this.clinicRoom = clinicRoom;
        this.clinicianName = clinicianName;
    }
    public String getAppointmentId() {
        return appointmentId;
    }
    public String getAppointmentDateTime() {
        return appointmentDateTime;
    }
    public String getClinicRoom() {
        return clinicRoom;
    }
    public String getClinicianName() {
        return clinicianName;
    }
    public String prepareMessage() {
        return "Your appointment is scheduled for "
                + appointmentDateTime
                + " at " + clinicRoom
                + ". Clinician: " + clinicianName + ".";
    }
    @Override
    public String getMessage() {
        return "Appointment reminder: " + prepareMessage();
    }
}