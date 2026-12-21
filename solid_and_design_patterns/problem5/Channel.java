import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public class Channel {

    interface Subscriber {
        void onUpload(String channelName, String title);
    }

    static class EmailSubscriber implements Subscriber {
        private final String email;

        EmailSubscriber(String email) {
            this.email = Objects.requireNonNull(email, "email is required");
        }

        @Override
        public void onUpload(String channelName, String title) {
            System.out.println("Email to " + email + ": " + channelName + " uploaded " + title);
        }
    }

    private final String name;
    private final List<Subscriber> subscribers = new CopyOnWriteArrayList<>();

    public Channel(String name) {
        this.name = Objects.requireNonNull(name, "name is required");
    }

    public void subscribe(Subscriber subscriber) {
        subscribers.add(Objects.requireNonNull(subscriber, "subscriber is required"));
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void upload(String title) {
        for (Subscriber subscriber : subscribers) {
            subscriber.onUpload(name, title);
        }
    }

    public static void main(String[] args) {
        Channel channel = new Channel("JavaWithJosh");

        channel.subscribe(new EmailSubscriber("ravi@mail.com"));
        channel.subscribe(new EmailSubscriber("meena@mail.com"));
        channel.subscribe((channelName, title) ->
                System.out.println("Push: " + channelName + " uploaded " + title));

        channel.upload("Design Patterns in 20 minutes");
    }
}