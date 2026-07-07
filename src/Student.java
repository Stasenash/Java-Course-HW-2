import java.util.List;

public class Student {

    private String firstName;
    private String lastName;
    private List<Book> books;

    public Student(String firstName, String lastName, List<Book> books) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.books = books;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}