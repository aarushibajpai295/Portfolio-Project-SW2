import java.time.LocalDate;

/**
 * {@code BookComponent} represented as a {@code String} with implementations of
 * primary methods.
 *
 * @convention <pre>
 * [title, author, genre, isbnCode, and status can not be null]  and
 * [If this.status != READ then this.dateRead = 0] and
 * [If this.status = READ, then this.dateRead = 0 or date in YYYYMMDD format,
 * where MM is between 1-12 and DD is between 1-31]
 * </pre>
 * @correspondence <pre>
 * this = [this.title, this.author, this.genre, this.isbnCode, this.status, this.dateRead]
 * </pre>
 *
 * @author Aarushi Bajpai
 *
 */
public class Book1L extends BookSecondary {
    /*
     * Private members
     */

    /**
     * Representation of {@code} this.title.
     */
    private String title;
    /**
     * Representation of {@code} this.author.
     */
    private String author;
    /**
     * Representation of {@code} this.genre.
     */
    private String genre;
    /**
     * Representation of {@code} this.genre.
     */
    private LocalDate dateRead;
    /**
     * Representation of {@code} this.isbnCode.
     */
    private Status status;

    /**
     * Creator of new representation.
     */
    public void createNewRep() {
        this.title = "";
        this.author = "";
        this.genre = "";
        this.dateRead = null;
        this.status = Status.NOT_IN_LIST;
    }

    /**
     * No-argument constructor.
     */
    public Book1L() {
        this.createNewRep();
    }

    /**
     * Constructor with all {@code strings}.
     *
     * @param title
     *            the {@code title} to initialize from
     * @param author
     *            the {@code author} to initialize from
     * @param genre
     *            the {@code genre} to initialize from
     * @param dateRead
     *            the {@code dateRead} to initialize from
     * @param status
     *            the {@code status} to initialize from
     */
    public Book1L(String title, String author, String genre, LocalDate dateRead,
            Status status) {

        this.createNewRep();

        this.title = title;
        this.author = author;
        this.genre = genre;
        this.dateRead = dateRead;
        this.status = status;
    }

    /*
     * Standard Methods.
     */
    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(Book source) {
        Book1L localSource = (Book1L) source;

        this.title = localSource.title;
        this.author = localSource.author;
        this.genre = localSource.genre;

        source.clear();
    }

    @Override
    public final Book newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    /**
     * Kernel Methods.
     */

    @Override
    public final String title() {
        String titleOfBook = this.title;
        return titleOfBook;
    }

    @Override
    public final String author() {
        String authorOfBook = this.author;
        return authorOfBook;
    }

    @Override
    public final String genre() {
        String genreOfBook = this.genre;
        return genreOfBook;
    }

    @Override
    public final Status status() {
        Status statusOfBook = this.status;
        return statusOfBook;
    }

    @Override
    public final LocalDate dateRead() {
        LocalDate readDate = this.dateRead;
        return readDate;
    }

    @Override
    public final void setStatus(Status s) {
        this.status = s;
        if (s != Status.READ) {
            this.dateRead = null;
        }
    }

    @Override
    public final void setDateRead(LocalDate date) {
        this.dateRead = date;
    }
}
