import java.time.LocalDate;

/**
 * Layered implementation of BookSecondary.
 */
public abstract class BookSecondary implements Book {
    @Override
    public final boolean sameBook(Book book) {
        boolean sameBookAs = false;
        sameBookAs = this.title().equals(book.title());
        return sameBookAs;
    }

    @Override
    public final boolean sameAuthor(Book book) {
        boolean sameAuthorAs = this.author().equals(book.author());
        return sameAuthorAs;
    }

    @Override
    public final boolean sameGenre(Book book) {
        boolean sameGenreAs = this.genre().equals(book.genre());
        return sameGenreAs;
    }

    @Override
    public final void markRead(LocalDate date) {
        this.setStatus(Status.READ);
        this.setDateRead(date);
    }

    @Override
    public final void markWantToRead() {
        this.setStatus(Status.WANT_TO_READ);
    }

    @Override
    public final boolean isRead() {
        boolean readOrNot = false;
        if (this.status() == Status.READ) {
            readOrNot = true;
        }
        return readOrNot;
    }

    /**
     * Object methods.
     */

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Book)) {
            return false;
        }

        Book other = (Book) obj;

        return this.title().equals(other.title())
                && this.author().equals(other.author())
                && this.genre().equals(other.genre())
                && this.status() == other.status()
                && this.dateRead() == other.dateRead();
    }

    @Override
    public final String toString() {
        String result = "[Title: " + this.title() + ", Author: " + this.author()
                + "Genre: " + this.genre() + "Status: " + this.status();

        if (this.status() == Book.Status.READ) {
            result += "Date Read: " + this.dateRead();
        }
        result += "]";
        return result;
    }

    @Override
    public final int hashCode() {
        String titleOfBook = this.title();
        int num = titleOfBook.hashCode();
        return num;
    }
}
