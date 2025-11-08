public class Book {
    private int book_barcode;
    private String book_name;
    private Author book_author;
    private int quantity;
    private double rent_price;

    public Book(int book_barcode, String book_name, Author book_author, int quantity,double rent_price) {
        this.book_barcode = book_barcode;
        this.book_name = book_name;
        this.book_author = book_author;
        this.quantity = quantity;
        this.rent_price = rent_price;
    }

    public int getBook_barcode() {
        return book_barcode;
    }
    public String getBook_name() {
        return book_name;
    }
    public Author getBook_author() {
        return book_author;
    }
    public int getQuantity() {
        return quantity;
    }
    public double getRent_price() {
        return rent_price;
    }

    //setters
    public void setBook_barcode(int book_barcode) {
        this.book_barcode = book_barcode;
    }
    public void setBook_name(String book_name) {
        this.book_name = book_name;
    }
    public void setBook_author(Author book_author) {
        this.book_author = book_author;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public void setRent_price(double rent_price) {
        this.rent_price = rent_price;
    }
    

}
