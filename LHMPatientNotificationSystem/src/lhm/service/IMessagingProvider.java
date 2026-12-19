/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package lhm.service;
//33126924@izath 
public interface IMessagingProvider {
    boolean sendEmail(String recipient, String message);

    boolean sendSMS(String recipient, String message);

    boolean sendPortal(String recipient, String message);
    
}
