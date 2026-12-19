/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package lhm.component;
import lhm.model.Notification;
//33126924@Izath
public interface INotificationSystem {

    boolean sendPatientNotification(Notification notification);

    boolean validatePatientDetails(String recipient);

    void recordDeliveryStatus(Notification notification, boolean success);

    void handleDeliveryFailure(Notification notification);
}
