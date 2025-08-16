
package excise3;

import java.util.Scanner;


public class Bt9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: "); 
        int number = sc.nextInt(); 
        sc.nextLine();
        System.out.print("Enter a sentence: "); 
        String sentence = sc.nextLine(); 
        System.out.println("Number: " + number); 
        System.out.println("Sentence: " + sentence);
    }
}
