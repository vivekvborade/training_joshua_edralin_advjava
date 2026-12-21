package lambdas_and_optional.problem1;

// Write a lambda that adds two numbers using a custom functional interface.
@FunctionalInterface
interface AddTwoNumbers {
    int add(int a, int b);
}

class Main {
    public static void main(String[] args) {
        AddTwoNumbers addNumbers = (a, b) -> a + b;
        System.out.println(addNumbers.add(2, 6));    
    }

}
