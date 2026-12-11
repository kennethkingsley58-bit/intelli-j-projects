import org.junit.Test;

import static org.junit.Assert.assertEquals;


public class NotificationTest {

    @Test
    public void testThatNotificationServiceCanBeCreated(){
        Notification notification = new Notification();

        assertEquals(true, notification != null);
    }

    @Test
    public void testThatChannelsCanBeAdded(){
        Notification notification = new Notification();
         Channel channel = new Email();
         notification.addChannel(channel);

         assertEquals(ChannelType.Email, channel.type());
    }

    @Test
    public void testThatEmailNotificationCanBeSent() {
        Notification notification = new Notification();
        Channel email = new Email();
        notification.addChannel(email);
        String feedback = notification.sendNotification(ChannelType.Email, "Hello Mr Chibuzor");
        assertEquals("Your Email has Been successfully delivered", feedback);
    }

    @Test
    public void testThatSMSNotificationCanBeSent(){
        Notification notification = new Notification();
        Channel sms = new SMS();
        notification.addChannel(sms);
        String feedback = notification.sendNotification(ChannelType.SMS, "Hello Mr Chibuzor");

        assertEquals("Your SMS has Been successfully delivered", feedback);
    }

    @Test
    public void testThatPushNotificationCanBeSent(){
        Notification notification = new Notification();
        Channel push = new Push();
        notification.addChannel(push);
        String feedback = notification.sendNotification(ChannelType.Push, "Hello Sir Chibuzor");

        assertEquals("Your Push Notification has been successfully delivered", feedback);
    }

    @Test
    public void testThatNotificationServiceCanHandleUnknownChannel(){
        Notification notification = new Notification();
        notification.addChannel(new Email());
        String feedback = notification.sendNotification(ChannelType.Push, "Hello Mr Chibuzor");

        assertEquals("There is no channel registered for this channel type", feedback);
    }

    @Test
    public void testThatFailedNotificationReturnFeedback(){
        Notification notification = new Notification();
            Channel email = new FailedEmail();
            notification.addChannel(email);
            String feedback = notification.sendNotification(
                    ChannelType.Email, "Hello Mr Chibuzor"
            );

            assertEquals("Your Email could not be delivered", feedback);
        }


    }











