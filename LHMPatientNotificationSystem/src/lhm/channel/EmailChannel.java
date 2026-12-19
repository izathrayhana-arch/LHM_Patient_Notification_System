/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.channel;
import lhm.service.IMessagingProvider;
public class EmailChannel implements INotificationChannel {
   private IMessagingProvider provider;
//33126924@izath
    public EmailChannel(IMessagingProvider provider) {
        this.provider = provider;
    }

    @Override
    public boolean send(String recipient, String message) {
        return provider.sendEmail(recipient, message);
    }
}   

