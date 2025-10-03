import java.util.List;

interface MessageSender {
    void send(String message);
}

class EmailSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("========================");
        System.out.println("отправка письма: " + message);
    }
}

class SmsSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("========================");
        System.out.println("смс ушла: " + message);
    }
}

class NotificationService {
    private List<MessageSender> senders;

    public NotificationService(List<MessageSender> senders) {
        this.senders = senders;
    }

    public void sendNotification(String message) {
        for (MessageSender sender : senders) {
            sender.send(message);
        }
        System.out.println("========================");
        System.out.println("все уведомления отправлены");
    }
}