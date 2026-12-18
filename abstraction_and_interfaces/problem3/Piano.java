package abstraction_and_interfaces.problem3;

public class Piano implements Playable {

    @Override
    public void play() {
        System.out.println("Piano playing");
    }

    public void stop() {
        System.out.println("Stopped playing piano");
    }

    public static void main(String[] args) {
        Piano p = new Piano();
        p.play();
        p.stop();
    }
}

