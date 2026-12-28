/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week02_btvn;

/**
 *
 * @author dongtrung
 */
public class Week02_btvn {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Yêu cầu: nhập vào số kWh điện tiêu thụ trong tháng của 1 hộ gia đình. 
        // Tính tổng số tiền điện phải trả theo biểu giá bậc thang
        // 1. từ 0 đến 50 kWh: 1.806 VNĐ/kWh
        // 2. từ 51 đến 100 kWh: 1.866 VNĐ/kWh (cho các kWh từ 51-100)
        // 3. từ 101 đến 200 kWh: 2.167 VNĐ/kWh (cho các kWh từ 101-200)
        // 4. trên 200 kWh: 2.729 VNĐ/kWh (cho các kWh từ 201 trở đi)
        System.out.println("--------- Yeu cau 1: Tinh tien dien ---------");
        int dien = 500;
        double tong = 0;
        if (dien < 0) {
            System.out.println("So dien khong hop le");
            return;
        } else if (dien >= 0 && dien <= 50){
            tong = dien * 1.806;
        } else if (dien >= 51 && dien <= 100) {
            tong = 50 * 1.806 + (dien - 50) * 1.866;
        } else if (dien >= 101 && dien <= 200) {
            tong = 50 * 1.806 + 50 * 1.866 + (dien - 100) * 2.167;
        } else {
            tong = 50 * 1.806 + 50 * 1.866 + 100 * 2.167 + (dien - 200) * 2.729;
        }
        System.out.printf("Tieu thu %d kWh thi tong tien phai tra la %.3f VNĐ %n", dien, tong);
        
        // Yêu cầu 2: Nhập chiều cao h (h > 0). Sử dụng 2 vòng lặp for lồng nhau để in ra tam giác vuông sao.
        System.out.println("--------- Yeu cau 2: Chieu cao & tam giac vuong sao ---------");
        int h = 5;
        if (h <= 0){
            System.out.println("Chieu cao khong hop le");
            return; 
        } else {
            for (int i = 1; i <= h; i++){
                for (int j = 1; j <= i; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
        
        // Yêu cầu 3: Nhập một số nguyên dương N
        // 1. Kiểm tra N có phải là số nguyên tố hay không.
        // 2. In ra tất cả các số nguyên tố nhỏ hơn hoặc bằng N
        System.out.println("--------- Yeu cau 3: Nguyen to ---------");
        int ngto = 7;
        int uoc = 0;
        if (ngto < 0) {
            System.out.println("So khong hop le");
        } else if (ngto == 0 || ngto == 1) {
            System.out.println("Khong phai la so nguyen to");
        } else {
            for (int i = 2; i*i <= ngto; i ++){
                if (ngto % i == 0){
                   uoc = uoc + 1;
                   break;
                }
            }
            if (uoc == 0){
                System.out.printf("So %d la so nguyen to \n", ngto);
            } else {
                System.out.printf("So %d khong la so nguyen to \n", ngto);
            }
            }
        System.out.printf("Cac so nguyen to nho hon %d là: ",ngto);
        for (int so = 2; so <= ngto; so ++){
            int dem = 0;
            for (int u = 2; u*u <= so; u ++){
                if (so % u == 0){
                    dem = 1;
                    break;
                }
            }    
            if (dem != 0){
                continue;
            }
            System.out.print(so + "; ");
        }
        System.out.println("");
        
        // Yêu cầu: Nhập vào 2 số nguyên dương a và b.
        // Tìm Ước số chung lớn nhất (UCLN) của a và b bằng thuật toán lặp Euclid.
        // Tính Bội số chung nhỏ nhất (BCNN) theo công thức: $\text{BCNN}(a, b) = \frac{a \times b}{\text{UCLN}(a, b)}$.
        System.out.println("--------- Yeu cau 4: UCLN & BCNN ---------");
        int a = 18;
        int b = 9;
        int goca = a;
        int gocb = b;        
        if (a <= 0 && b <= 0){
            System.out.println("So khong hop le");
        } 
        while (b != 0) {
            int du = a % b;
            a = b;
            b = du;
        }
        int UCLN = a;
        int BCNN = (goca * gocb) / UCLN;
        System.out.println("UCLN là: " + UCLN);
        System.out.println("BCNN là: " + BCNN);
        
        // Yêu cầu: Nhập vào một số nguyên dương N (Ví dụ: N = 12321).
        // Tính tổng các chữ số của N (Dùng vòng lặp while, phép chia lấy dư % 10 và chia lấy nguyên / 10).
        // Tìm số đảo ngược của N. Kiểm tra N có phải là số Palindrome 
        // (số đọc từ trái sang phải hay phải sang trái đều giống nhau) hay không.
        System.out.println("--------- Yeu cau 5: Palindrome ---------");
        int N = 12321;
        if (N < 0) {
            System.out.println("So khong hop le");
        } else {
            int tam = N;
            int Tong = 0;
            int daonguoc = 0;
            while (N > 0) {
                int chuso = N % 10;   //lấy chữ số cuối cùng
                Tong = Tong + chuso;
                N = N / 10;
                daonguoc = daonguoc * 10 + chuso;
            }
            System.out.printf("Tong cac chu so của N là: %d \n", Tong);
            System.out.printf("So dao nguoc của N là: %d \n", daonguoc);
        if (daonguoc == tam) {
            System.out.println("N la so Palindrome");
        } else {
            System.out.println("N khong la so Palindrome");
        }
        }
        
        // Yêu cầu:
        // Chương trình tự động sinh một số ngẫu nhiên từ 1 đến 100: int target = (int)(Math.random() * 100) + 1;
        // Sử dụng vòng lặp do-while cho phép người chơi đoán số từ bàn phím.
        // Gợi ý cho người chơi:
        // Nếu số đoán > target: In "Số bạn đoán LỚN HƠN số bí mật!"
        // Nếu số đoán < target: In "Số bạn đoán NHỎ HƠN số bí mật!"
        // Trò chơi kết thúc khi người chơi đoán đúng. In ra số lần người chơi đã thử.
        System.out.println("--------- Yeu cau 6: Đoán số ---------");
        int target = (int)(Math.random() * 100) + 1;
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int doan;
        int solan = 0;
        do {
            System.out.print("Nhap so ban doan (1 - 100): ");
            doan = sc.nextInt();     
            solan ++;
            if (doan > target) {
                System.out.println("So ban doan lon hon so bi mat");
            } else if (doan < target) {
                System.out.println("So ban doan nho hon so bi mat");
            } else {
                System.out.printf("Ban da doan dung sau %d so lan \n", solan);
            }
        } while (doan != target);
    }
}
