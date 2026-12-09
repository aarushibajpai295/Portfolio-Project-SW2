import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import components.queue.Queue;
import components.queue.Queue1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Use Case 1: This case asks the user to input in a data file containing their
 * reading data, and then parses it to get title, author, dateRead, and status.
 * The user can then serach up a book title or an author and based on the list
 * they provided, another method filters through to find that book or author and
 * prints out all found results.
 */
public final class ReadingDataSearch {
    /**
     * Private no-argument constructor to prevent instantiation of this utility
     * class.
     */
    private ReadingDataSearch() {
    }

    /**
     * This method reads books from the file and add them to a queue. Uses the
     * addBooks method to create the book component.
     *
     * @param fileName
     *            the input file
     * @param allBooks
     *            Queue which holds all the books from file
     */
    public static void readFile(String fileName, Queue<Book> allBooks) {
        SimpleReader file = new SimpleReader1L(fileName);
        file.nextLine(); //skip goodreads_library_export line
        file.nextLine(); //skip table header line
        while (!file.atEOS()) {
            String line = file.nextLine();
            Book b = addBooks(line);
            allBooks.enqueue(b);
        }
        file.close();
    }

    /**
     * This method adds books to the book component by getting title, author,
     * date, and status as substrings. It then puts all that information in book
     * component.
     *
     * @param line
     *            the line which contains information
     * @return book the component with all information
     */
    public static Book addBooks(String line) {
        int last = line.lastIndexOf(',');
        int second = line.lastIndexOf(',', last - 1);
        int third = line.lastIndexOf(',', second - 1);

        String shelf = line.substring(last + 1);
        String date = line.substring(second + 1, last);
        String author = line.substring(third + 1, second);
        String title = line.substring(0, third);

        //Goodreads exported data doesn't have genre :(
        String genre = " ";

        //Parse date in YYYY/MM/DD format

        //This formats the date based on what goodreads file has
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate dateInFormat = LocalDate.parse(date, formatter);

        //Set NOT_IN_LIST as defualt status
        Book.Status status = Book.Status.NOT_IN_LIST;

        final int readLength = 4;
        if (shelf.charAt(0) == 'W') {
            status = Book.Status.WANT_TO_READ;
        } else if (shelf.charAt(0) == 'N') {
            status = Book.Status.NOT_IN_LIST;
        } else if (shelf.charAt(0) == 'R') {
            if (shelf.length() > readLength) {
                status = Book.Status.READING;
            } else {
                status = Book.Status.READ;
            }
        }

        Book newBook = new Book1L(title, author, genre, dateInFormat, status);
        return newBook;
    }

    /**
     * This method asks the user what type they wish to serach for and returns
     * it as a string.
     *
     * @param in
     *            The input stream
     * @param out
     *            The output stream
     * @return result The type, author or book the user wants to search
     */
    public static String searchType(SimpleReader in, SimpleWriter out) {
        String type = "";
        out.println(
                "What would you like to search for? Book (B) or Author (A)");
        type = in.nextLine();
        return type;
    }

    /**
     * This takes in as input the type the user inputted and loops through the
     * allBooks queue to add components in a tempQ.
     *
     * @param in
     *            The input stream
     * @param out
     *            The output stream
     * @param type
     *            The type, author or book the user wants to search
     * @param allBooks
     *            The queue which contains all the books that fit criteria
     * @return result The formatted date as a string
     */
    public static Queue<Book> searchItem(SimpleReader in, SimpleWriter out,
            Queue<Book> allBooks, String type) {
        String result = "";
        Queue<Book> tempQ = new Queue1L<>();

        if (type.charAt(0) == 'A') {
            out.println("Enter the name of author you want to search?");
            result = in.nextLine();
            for (Book x : allBooks) {
                if (x.author().equals(result)) {
                    tempQ.enqueue(x);
                }
            }
        } else if (type.charAt(0) == 'B') {
            out.println("Enter the name of book you want to search?");
            result = in.nextLine();
            for (Book x : allBooks) {
                if (x.title().equals(result)) {
                    tempQ.enqueue(x);
                }
            }
        } else {
            out.println("Wrong Input, please enter valid input");
        }
        return tempQ;
    }

    /**
     * This prints all the items in the ResultQ to screen to display to user
     * their search results.
     *
     * @param in
     *            The input stream
     * @param out
     *            The output stream
     * @param resultsQ
     *            The Queue which holds all the books
     */
    public static void printResult(SimpleReader in, SimpleWriter out,
            Queue<Book> resultsQ) {
        out.println("Search Results:");
        Queue<Book> temp = resultsQ.newInstance();
        int lengthQ = resultsQ.length();
        for (int i = 0; i < lengthQ; i++) {
            Book item = resultsQ.dequeue();
            temp.enqueue(item);
            out.println("Title: " + item.title() + ", Author: " + item.author()
                    + ", Status: " + item.status());
        }
        resultsQ.transferFrom(temp);
    }

    /**
     * Main Method.
     *
     * @param args
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        out.println("Enter input file with reading data: ");
        String inFile = in.nextLine();
        SimpleReader dataFile = new SimpleReader1L(inFile);

        Queue<Book> qWithBooks = new Queue1L<>();

        readFile(inFile, qWithBooks);
        searchType(in, out);
        searchItem(in, out, qWithBooks, inFile);
        printResult(in, out, qWithBooks);

        dataFile.close();
        in.close();
        out.close();
    }
}
