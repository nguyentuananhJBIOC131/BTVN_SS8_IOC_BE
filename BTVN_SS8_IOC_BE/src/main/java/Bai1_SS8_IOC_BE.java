public class Bai1_SS8_IOC_BE {

    public int id;
    public String name;
    public int age;

    public Bai1_SS8_IOC_BE(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        Bai1_SS8_IOC_BE student1 = new Bai1_SS8_IOC_BE(1, "ParkBoAnh", 20);

        // In thông tin sinh viên theo đúng định dạng yêu cầu
        System.out.println("ID: " + student1.id + ", Name: " + student1.name + ", Age: " + student1.age);
    }
}