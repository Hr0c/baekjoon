import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 총 금액, 물건 종류의 수 입력 받기
        Scanner scanner = new Scanner(System.in);
        int totalPrice = scanner.nextInt();
        int itemTypeCount= scanner.nextInt();
        int[] prices = new int[itemTypeCount];
        int[] quantitys = new int[itemTypeCount];
        int realTotalPrice = 0;

        // 구매한 각 물건의 가격과 개수 입력 후 총 금액 계산
        for (int i = 0; i < itemTypeCount; i++) {
            prices[i] = scanner.nextInt();
            quantitys[i] = scanner.nextInt();
            realTotalPrice += prices[i] * quantitys[i];
        }
        scanner.close();
        
        // 계산한 총 금액과 입력한 총 금액의 일치 여부 확인
        System.out.println(totalPrice == realTotalPrice ? "Yes" : "No");
    }
}

