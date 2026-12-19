/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.channel;
import lhm.service.IMessagingProvider;
public class PortalChannel  implements INotificationChannel{
//33126924@izath    
private IMessagingProvider provider;

    public PortalChannel(IMessagingProvider provider) {
        this.provider = provider;
    }

    @Override
    public boolean send(String recipient, String message) {
        return provider.sendPortal(recipient, message);
    }
}
