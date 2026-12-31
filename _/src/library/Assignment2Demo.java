package library;

import java.util.ArrayList;
import java.util.List;

public class Assignment2Demo {
    public static void main(String[] args) {
        Reader reader = new Reader("Aida");
        LibraryService library = new LibraryService(reader);

        PrintedBook printed = new PrintedBook("B-1", "Clean Code", 2020, "R. Martin", 464);
        EBook ebook = new EBook("E-1", "Java Basics", 2023, "PDF", 12);
        AudioBook audio = new AudioBook("A-1", "OOP Audio", 2022, "Dana", 90);

        printed.setPages(470);
        ebook.convertTo("EPUB");
        audio.setDurationMinutes(95);
        library.add(printed);
        library.add(ebook);
        library.add(audio);

        library.showReader();
        library.showCatalog();

        LibraryItem parentRef = printed;
        PrintedBook childRef = printed;
        ILendable interfaceRef = printed;
        parentRef.printInfo();
        childRef.openAtPage(25);
        interfaceRef.borrow(reader.getName());
        interfaceRef.returnItem();

        ebook.borrow(reader.getName());
        ebook.returnItem();
        ebook.download();
        ebook.showFileSize();
        audio.playSample();

        LibraryItem[] items = { printed, ebook, audio };
        for (LibraryItem item : items) {
            item.printInfo();
            System.out.println(item.describe());
        }

        if (parentRef instanceof PrintedBook) {
            PrintedBook downRef = (PrintedBook) parentRef;
            downRef.openAtPage(100);
        }

        LibraryCard card = new LibraryCard("CARD-101");
        card.showCard();
    }

    public interface ILendable {
        void borrow(String readerName);
        void returnItem();
    }

    public interface IDownloadable {
        void download();
        void showFileSize();
    }

    public static abstract class LibraryItem {
        private final String id;
        protected String title;
        private int year;

        protected LibraryItem(String id, String title, int year) {
            this.id = id;
            this.title = title;
            this.year = year;
        }

        public String getId() { return id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public int getYear() { return year; }
        public void setYear(int year) { this.year = year; }

        public abstract String describe();

        public void printInfo() {
            System.out.println(id + ": " + title + " (" + year + ")");
        }
    }

    public static class PrintedBook extends LibraryItem implements ILendable {
        private String author;
        private int pages;
        private boolean borrowed;

        public PrintedBook(String id, String title, int year, String author, int pages) {
            super(id, title, year);
            this.author = author;
            this.pages = pages;
        }

        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }
        public int getPages() { return pages; }
        public void setPages(int pages) { this.pages = Math.max(1, pages); }

        @Override
        public String describe() { return "Printed book: " + title + " by " + author; }

        @Override
        public void printInfo() {
            super.printInfo();
            System.out.println("Author: " + author + ", pages: " + pages);
        }

        public void openAtPage(int page) {
            System.out.println("Open " + title + " at page " + page);
        }

        @Override
        public void borrow(String readerName) {
            borrowed = true;
            System.out.println(readerName + " borrowed " + title);
        }

        @Override
        public void returnItem() {
            borrowed = false;
            System.out.println(title + " returned");
        }

        @Override
        public String toString() { return describe() + ", " + pages + " pages"; }
    }

    public static class EBook extends LibraryItem implements ILendable, IDownloadable {
        private String format;
        private int fileSizeMb;
        private boolean borrowed;

        public EBook(String id, String title, int year, String format, int fileSizeMb) {
            super(id, title, year);
            this.format = format;
            this.fileSizeMb = fileSizeMb;
        }

        public String getFormat() { return format; }
        public void setFormat(String format) { this.format = format; }
        public int getFileSizeMb() { return fileSizeMb; }
        public void setFileSizeMb(int size) { this.fileSizeMb = Math.max(1, size); }

        @Override
        public String describe() { return "E-book: " + title + " (" + format + ")"; }

        @Override
        public void printInfo() {
            super.printInfo();
            System.out.println("Format: " + format + ", size: " + fileSizeMb + " MB");
        }

        public void convertTo(String newFormat) {
            format = newFormat;
            System.out.println(title + " converted to " + format);
        }

        @Override
        public void borrow(String readerName) {
            borrowed = true;
            System.out.println(readerName + " borrowed " + title);
        }

        @Override
        public void returnItem() {
            borrowed = false;
            System.out.println(title + " returned");
        }

        @Override
        public void download() { System.out.println("Downloading " + title); }

        @Override
        public void showFileSize() { System.out.println(fileSizeMb + " MB"); }

        @Override
        public String toString() { return describe() + ", " + fileSizeMb + " MB"; }
    }

    public static class AudioBook extends LibraryItem {
        private String narrator;
        private int durationMinutes;

        public AudioBook(String id, String title, int year, String narrator, int durationMinutes) {
            super(id, title, year);
            this.narrator = narrator;
            this.durationMinutes = durationMinutes;
        }

        public String getNarrator() { return narrator; }
        public void setNarrator(String narrator) { this.narrator = narrator; }
        public int getDurationMinutes() { return durationMinutes; }
        public void setDurationMinutes(int minutes) { this.durationMinutes = Math.max(1, minutes); }

        @Override
        public String describe() { return "Audiobook: " + title + ", narrated by " + narrator; }

        @Override
        public void printInfo() {
            super.printInfo();
            System.out.println("Narrator: " + narrator + ", minutes: " + durationMinutes);
        }

        public void playSample() { System.out.println("Playing a sample of " + title); }

        @Override
        public String toString() { return describe() + ", " + durationMinutes + " minutes"; }
    }

    public static class Reader {
        private String name;

        public Reader(String name) { this.name = name; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        @Override
        public String toString() { return "Reader: " + name; }
    }

    public static class LibraryService {
        private final Catalog catalog = new Catalog(); // composition: service owns catalog
        private final Reader reader;                   // aggregation: reader is passed in

        public LibraryService(Reader reader) { this.reader = reader; }
        public void add(LibraryItem item) { catalog.add(item); }
        public void showCatalog() { catalog.showAll(); }
        public void showReader() { System.out.println(reader); }
    }

    private static class Catalog {
        private final List<LibraryItem> items = new ArrayList<>();
        public void add(LibraryItem item) { items.add(item); }
        public void showAll() {
            for (LibraryItem item : items) System.out.println(item.describe());
        }
    }

    public static final class LibraryCard {
        private final String number;
        public LibraryCard(String number) { this.number = number; }
        public final void showCard() { System.out.println("Card: " + number); }
    }
}
