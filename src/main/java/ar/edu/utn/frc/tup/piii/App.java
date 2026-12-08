package ar.edu.utn.frc.tup.piii;

import java.util.Scanner;

/**
 * Stdin & Stdout!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner scan = new Scanner(System.in);
        // Write your code here.
        String a = scan.nextLine();
        String b = scan.nextLine();

        System.out.println(a);
        System.out.println(b);
        System.out.println(a == b);
        System.out.println(a.equals(b));
    }
}
