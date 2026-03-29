class Notification {
     
    void sendMessage(){
        System.out.println("Sending Messages...");
    }   
}

class Email extends Notification{
    void sendMessage(){
        System.out.println("sending Emain Notifications...");
    }
}

class SMS extends Notification{
    void sendMessage(){
        System.out.println("sending SMS Notifications...");
    }
}

class PushNo extends Notification{
    void sendMessage(){
        System.out.println("sending PushNo Notifications...");
    }
}

public class NotificationSystem{
    public static void main(String args[]){

        Notification n = new Notification();

        n = new Email();
        n.sendMessage();

         n = new SMS();
        n.sendMessage();

         n = new PushNo();
        n.sendMessage();

    }
}
