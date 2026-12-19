/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.service;
//33126924@izath
public class SimulatedMessagingProvider implements IMessagingProvider{
  public boolean sendEmail(String recipient, String message) {
        System.out.println("Sending Email to: " + recipient);
        System.out.println("Message: " + message);
        System.out.println("Email delivered successfully.");
        return true;
    }

    @Override
    public boolean sendSMS(String recipient, String message) {
        System.out.println("Sending SMS to: " + recipient);
        System.out.println("Message: " + message);
        System.out.println("SMS delivered successfully.");
        return true;
    }

    @Override
    public boolean sendPortal(String recipient, String message) {
        System.out.println("Sending Portal notification to: " + recipient);
        System.out.println("Message: " + message);
        System.out.println("Portal notification delivered successfully.");
        return true;
    }   
}
