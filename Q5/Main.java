package LW03.Q5;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book book01 = new Book("Seena Maragatham", "Sujatha Thilaka", "9789553023975",true);
        Book book02 = new Book("Nuramakadya Bauthika Nuladanayakshanamaala", "Seynamasasekaka", "9789553548721",false);
        Book book03 = new Book("Island of a Thousand Mirrors", "Nayomi Munaweera", "9781616953623",true);

        library.addItem(book01);
        library.addItem(book02);
        library.addItem(book03);

        library.listAllItems();

        library.checkOutItem("9789553023975");

        library.listAllItems();

        library.displayLibraryInfo();

        Student s01=new Student("Prasad");
        System.out.println("\nStudent created: "+ s01.getName());
    }
}
