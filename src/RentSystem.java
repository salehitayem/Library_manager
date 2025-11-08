public class RentSystem {
    private Customer customer;
    private Book book;
    private int rent_days;
    private static double income;


    public RentSystem(Customer customer, Book book, int rent_days) {
        this.customer = customer;
        this.book = book;
        this.rent_days = rent_days;
        calculateIncome(book);
    }

    private void calculateIncome(Book book) {
        if (book.getQuantity() <= 0) {
            System.out.println("Book is out of stock!");
            return;
        }
        double total_rent = book.getRent_price() * rent_days;
        income += total_rent;
        book.setQuantity(book.getQuantity() - 1);
    }

    public void returnBook(RentSystem tecket) {
        Book book = tecket.getBook();
        book.setQuantity(book.getQuantity() + 1);
    }

    public static double getIncome() {
        return income;
    }

    private Book getBook() {
        return book;
    }

}
