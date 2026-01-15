
package booklibrery;
    
public class BookLibrery{
    
    /* First we dont have to make an data structure for the avalable librery
    books because its only knowen by its ID (integer), so we dont have to
    make things complex */

    /* For this system we will use Array because the number of books do not
    change, We could use linked list but it will take more space, the only 
    advantage if we use linked list is that we dont have to shift
    the elements every time someone borrows */

    /* We make two classes first a speciial array class cause we need to
    store 2 elements in an index, ID & the name of the borrower.
    second the BookLibery which we can make our methods there. */
    
    
    // We declare this final, because the size is fixed
    final int TOTAL_BOOKS = 500;
    Book[] books = new Book[TOTAL_BOOKS];
    int size = 0; // If someone borrows we increment
    
    // Requirement 1
    void borrow(int bookID, String borrowerName){
        Book newBook = new Book(bookID, borrowerName);
        int i = size - 1;
        /* if none of the books are borrowed then we dont havr to sort
        otherwise shift elements to the right to keep array sorted */
        while (i >= 0 && books[i].ID > bookID){
            books[i + 1] = books[i];
            i--;
        }
        books[i + 1] = newBook;
        size++;
    }
    // Requirement 2
    void returnBook(int bookID){
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (books[i].ID == bookID) {
                index = i;
                break;
            }
        }
        if (index == -1){ // If all books are avalable, then what are you returning??
            System.out.println("This book is not ours");
            return;
        }
        for (int i = index; i < size - 1; i++){ // Shift left
            books[i] = books[i + 1];
        }
        books[size - 1] = null;
        size--;
    }
    // Requirement 3
    int availableBooks(){
        return TOTAL_BOOKS - size;
    }
    // Requirement 4
    void showBorrowers(){
        for (int i = 0; i < size; i++) {
            System.out.println(books[i].name + " Took BookID " + books[i].ID);
        }
    }
    // Requirement 5
    
        /* I didnt undrestand this too much :/, I think this requierment is
        about showing the borrowed IDs only from the ID number i put onward */
    
    void showBorrowedAfter(int bookID) {
        boolean found = false;
        for (int i = 0; i < size; i++){
            if (books[i].ID > bookID){
                System.out.println(books[i].ID);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No borrowed books after "+bookID);
        }
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        BookLibrery obj = new BookLibrery();
        
        System.out.println(obj.availableBooks()+" Books are available");
        System.out.println("");
        
        obj.borrow(101, "Lawand");
        obj.borrow(205, "Akam");
        obj.borrow(310, "Ahmaw");
        obj.borrow(2, "Lawand");
        
        System.out.println(obj.availableBooks()+" Books are available");
        System.out.println("");
        
        System.out.println("Name of the borrowers ");
        obj.showBorrowers();
        System.out.println();
        
        obj.showBorrowedAfter(200);
        System.out.println();
        
        obj.returnBook(205);
        obj.showBorrowers();
        System.out.println();
        
        obj.showBorrowedAfter(101);
        
    }
    
}
