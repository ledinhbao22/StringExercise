package string;

import java.util.Scanner;

public class  CreateanAcronym  {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] words = s.split(" ");
        StringBuilder result= new StringBuilder();
        for ( String x : words)
        {
           if(!x.isEmpty())
           {
               String s1=x.substring(0,1);
               result.append(s1);
           }
          

    }
        System.out.println(result.toString().trim());
}
}
