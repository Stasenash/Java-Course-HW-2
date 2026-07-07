public class Book {

    private String title;
    private String author;
    private int releaseYear;
    private int pagesCount;

    public Book(String title, String author, int releaseYear, int pagesCount) {
        this.title = title;
        this.author = author;
        this.releaseYear = releaseYear;
        this.pagesCount = pagesCount;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public int getPagesCount() {
        return pagesCount;
    }

    @Override
    public String toString() {
        return title + " (" + releaseYear + ", " + pagesCount + " стр.)";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Book)) {
            return false;
        }

        var other = (Book) obj;

        return title.equals(other.title)
                && author.equals(other.author)
                && releaseYear == other.releaseYear
                && pagesCount == other.pagesCount;
    }
}