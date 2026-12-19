/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.channel;
import lhm.service.IMessagingProvider;
//33126924@izath
public class SMSChannel implements INotificationChannel {
     private IMessagingProvider provider;

    public SMSChannel(IMessagingProvider provider) {
        this.provider = provider;
    }

    @Override
    public boolean send(String recipient, String message) {
        return provider.sendSMS(recipient, message);
    }
    
}
