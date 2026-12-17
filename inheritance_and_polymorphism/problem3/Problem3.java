package inheritance_and_polymorphism.problem3;
// Write an overloaded add method for two ints, three ints, and two doubles.

public class Problem3 {
    public int add(int one, int two) {
        return one + two;
    }

    public int add(int one, int two, int three) {
        return one + two + three;
    }

    public double add(double one, double two) {
        return one + two;
    }

    public static void main(String[] args) {
        Problem3 p = new Problem3();
        System.out.println(p.add(1, 2));
        System.out.println(p.add(1, 2, 3));
        System.out.println(p.add(2.0, 5.0));
    }
}
