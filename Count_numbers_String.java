
package string;

import java.util.Scanner;
public class Count_numbers_String {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        String s= sc.nextLine();
        String[] words = s.split("\\s+");
        int c=0;
        words.toString().trim();
        for(String x:words){
            if (!x.isEmpty())
            {
              c++;  
            }
        }
        System.out.println("string has "+ c + " words");
        
    }
}
