import java.util.Scanner;

public class btvn02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // nhập vào số lượng phần tử
        System.out.println("Nhập vào số lượng phần tử: ");
        int size = scanner.nextInt();
        int [] arr = new int [size];

        // Nhập mảng
        System.out.println("Nhập các phần tử: ");
        for (int i = 0; i < size; i++){
            System.out.printf("Giá trị thứ " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }

        // Tính tổng
        int sum = 0;
        for(int value : arr){
            sum += value;
        }
        System.out.println("Tổng các phần tử trong mảng là: "+ sum);

    }
}
