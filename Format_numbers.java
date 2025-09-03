package string;

import java.util.Scanner;

public class Format_numbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.nextLine();
        StringBuilder sb = new StringBuilder(num);
        int count = 0;
        for (int i = sb.length() - 1; i > 0; i--) {
            count++;
            if (count % 3 == 0) {
                    sb.insert(i,",");
            }
        }
        System.out.println(sb.toString());
    }
}
