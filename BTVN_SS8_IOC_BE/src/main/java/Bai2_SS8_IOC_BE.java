public class Bai2_SS8_IOC_BE {

    public String title;
    public String author;
    public double price;

    public Bai2_SS8_IOC_BE(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public static void main(String[] args) {
        Bai2_SS8_IOC_BE myBook = new Bai2_SS8_IOC_BE("Clean Code", "Robert C. Martin", 45.5);

        System.out.println("Title: " + myBook.title + ", Author: " + myBook.author + ", Price: " + myBook.price);
    }
}