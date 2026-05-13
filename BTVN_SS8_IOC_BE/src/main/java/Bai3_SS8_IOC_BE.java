public class Bai3_SS8_IOC_BE {

    private static double exchangeRate = 0.0;

    public static void setRate(double r) {
        if (r <= 0) {
            System.out.println("Lỗi: Tỉ giá quy đổi phải là một số dương lớn hơn 0.");
            return;
        }
        exchangeRate = r;
    }

    public static double getRate() {
        return exchangeRate;
    }

    public static double toUSD(int vnd) {
        if (exchangeRate <= 0) {
            System.out.println("Lỗi: Vui lòng thiết lập tỉ giá (setRate) trước khi chuyển đổi.");
            return 0.0;
        }
        return (double) vnd / exchangeRate;
    }

    public static String formatUSD(double usd) {
        // Sử dụng String.format để định dạng
        return String.format("$%,.2f", usd);
    }

    public static void main(String[] args) {
        System.out.println("=== HỆ THỐNG QUY ĐỔI TIỀN TỆ ===");

        Bai3_SS8_IOC_BE.setRate(25400.0);
        System.out.println("Tỉ giá hiện tại: 1 USD = " + Bai3_SS8_IOC_BE.getRate() + " VND");

        int tienVND = 5000000; // 5 triệu VND

        double tienUSD = Bai3_SS8_IOC_BE.toUSD(tienVND);

        System.out.println("Số tiền quy đổi: " + tienVND + " VND = " + Bai3_SS8_IOC_BE.formatUSD(tienUSD));

        System.out.println("\n--- Thử nghiệm bắt lỗi ---");
        Bai3_SS8_IOC_BE.setRate(-500);
    }
}