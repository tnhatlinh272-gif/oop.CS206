/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitaptrenlop_week02;

/**
 *
 * @author dongtrung
 */
public class Baitaptrenlop_week02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Kiểm tra năm đó có phải năm nhuận hay không.
        int year = 1995;
        int month = 2;
        if (year < 0 || month < 1 || month > 12){
            System.out.println("Nhập sai rồi, hãy nhập lại");
            return;
        }
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)){
            System.out.println("Năm này là năm nhuận");
        } else {
            System.out.println("Năm này không là năm nhuận");
        }   
        
        switch (month){
            case 1, 3, 5, 7, 8, 10, 12:
                System.out.println("Tháng này có 31 ngày");
                break;
            case 2:
                if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)){
                System.out.println("Tháng này có 29 ngày");    
                } else {
                System.out.println("Tháng này có 28 ngày");
                }
                break;
            default:
                System.out.println("Tháng này có 30 ngày");
        }
    }
}