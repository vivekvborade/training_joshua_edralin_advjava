package abstraction_and_interfaces.problem4;

//Make one class implement two interfaces, Printable and Scannable.
public class Problem4 implements Printable, Scannable{
    @Override
    public void print() {
        System.out.println("This is the print method");
    }

    @Override
    public void scan() {
        System.out.println("This is the scan method");
    }
}
