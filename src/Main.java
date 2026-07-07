import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {

        var students = Files.readAllLines(Path.of("students.txt"))
                .stream()
                .map(line -> {
                    var parts = line.split(";");
                    var books = Arrays.stream(parts[2].split("\\|"))
                            .map(book -> {
                                var bookInfo = book.split(",");
                                return new Book(
                                        bookInfo[0],
                                        bookInfo[1],
                                        Integer.parseInt(bookInfo[2]),
                                        Integer.parseInt(bookInfo[3]));
                            }).toList();

                    return new Student(parts[0], parts[1], books);
                })
                .toList();

        students.stream()
                .peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::getPagesCount))
                .distinct()
                .filter(book -> book.getReleaseYear() > 2000)
                .limit(3)
                .map(Book::getReleaseYear)
                .findFirst()
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Подходящая книга отсутствует"));
    }
}