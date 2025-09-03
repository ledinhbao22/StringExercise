package string;

import java.util.Scanner;

public class Capitalize_a_Proper_Name {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] words = s.split("\\s+");
        String newS = " ";
        StringBuilder sb = new StringBuilder();
        for (String x : words) {
            if (!x.isEmpty()) {
                String f = x.substring(0, 1).toUpperCase();
                String r = x.substring(1).toLowerCase();

                sb.append(f).append(r).append(" ");

            }

        }
        System.out.println(sb.toString().trim());
        
    }  
    
}
