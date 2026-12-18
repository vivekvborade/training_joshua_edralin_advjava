package object_methods_records_and_enums.problem1;

public class Book {
    private String name;
    private int id; 

    public Book(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Book name: " + this.name + ", id: " + this.id;
    }

    public static void main(String[] args) {
        Book b = new Book("book",1);
        System.out.println(b);
    }

}
