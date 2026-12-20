package Sheet1;

import java.util.Scanner;

public class ProblemU {
     public static void main(String[]args) {
                Scanner sc = new Scanner(System.in);
                double n = sc.nextDouble();
                long intpart = (long)n;
                double decimalpart = n - intpart;
                if(decimalpart == 0)
                {
                        System.out.println("int "+ intpart);
                }
                else{
                      System.out.printf("float %d %.3f%n", intpart, decimalpart);
                }
        }
}
