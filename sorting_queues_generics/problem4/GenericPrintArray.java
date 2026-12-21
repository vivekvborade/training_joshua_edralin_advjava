package sorting_queues_generics.problem4;

//Write a generic method that prints any array.
public class GenericPrintArray {
    public static <T> void printArray(T[] array) {
        for (T element: array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        Integer[] intArr = {1, 2, 3, 4, 5};
        String[] stringArr = {"apple", "banana", "cat"};
        Character[] charArr = {'a', 'b', 'c', 'd'};

        GenericPrintArray.printArray(intArr);
        GenericPrintArray.printArray(stringArr);
        GenericPrintArray.printArray(charArr);
    }
}
