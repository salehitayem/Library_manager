public class Main {


    public static void main(String[] args) {
        Author autherTest = new Author("Test", "12345", "testemail.com");
        System.out.println(autherTest.getEmail() + " " + autherTest.getPhone_number() + " " + autherTest.getName());
        Author author1 = new Author("John Doe", "12345678901", "werwer@user.com");
        System.out.println(author1.getName() + " Phone: " + author1.getPhone_number() + " Email: " + author1.getEmail());
        Book book1 = new Book(1001, "Java Programming", author1, 50, 5.99);
        Book book2 = new Book(1002, "Java data structure", author1, 30, 5.99);
        Customer customer1 = new Customer("Jane Smith", "10987654321");
        Customer customer2 = new Customer("Jane Smith", "987654321", "customer@customer.com");
        System.out.println(book1.getBook_name() + " Quantity: " + book1.getQuantity());
        System.out.println(book2.getBook_name() + " Quantity: " + book2.getQuantity());
        System.out.println("Total Income: $" + RentSystem.getIncome());
        RentSystem rent1 = new RentSystem(customer1, book1, 7);
        RentSystem rent2 = new RentSystem(customer2, book2, 5);
        System.out.println("Total Income: $" + RentSystem.getIncome());
        RentSystem rent3 = new RentSystem(customer1, book1, 5);
        System.out.println("Total Income: $" + RentSystem.getIncome());
        rent1.returnBook(rent1);
        System.out.println(book1.getBook_name() + " Quantity: " + book1.getQuantity());
        System.out.println(book2.getBook_name() + " Quantity: " + book2.getQuantity());
    }
}
