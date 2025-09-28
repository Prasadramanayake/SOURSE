package LW03.Q5;

import java.util.ArrayList;

public class Library {
    private ArrayList<BorrowableItems> borrowableItemsList;

    public Library() {
        borrowableItemsList = new ArrayList<>();
    }

    public void addItem(BorrowableItems item) {
        borrowableItemsList.add(item);
    }

    public void checkOutItem(String ISBN) {
        for (BorrowableItems item : borrowableItemsList) {
            if (item instanceof Book) {
                Book book = (Book) item;
                if (book.getISBN().equals(ISBN)) {
                    if (book.isAvailable()) {
                        book.setAvailable(false);
                        System.out.println("\nChecked out: " + book.getTitle());
                    } else {
                        System.out.println("Book already checked out: " + book.getTitle());
                    }
                }
            }
        }
    }

    public void listAllItems() {
        System.out.println("\n   LIBRARY ITEMS");
        for (BorrowableItems item : borrowableItemsList) {
            item.displayInfo();
        }
    }

    public void displayLibraryInfo() {
        int availableCount = 0;
        for (BorrowableItems item : borrowableItemsList) {
            if (item instanceof Book && ((Book) item).isAvailable()) {
                availableCount++;
            }
        }
        System.out.println("\nLibrary has " + borrowableItemsList.size() +
                " items. Available items: " + availableCount);
    }
}

