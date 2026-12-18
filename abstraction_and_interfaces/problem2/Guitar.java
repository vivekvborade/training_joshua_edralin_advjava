package abstraction_and_interfaces.problem2;

public class Guitar implements Playable {
    @Override
    public void play() {
        System.out.println("Guitar playing");
    }
}
