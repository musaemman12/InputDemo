
package inputdemo; // Corrected lowercase package name

import java.util.Scanner;

public class InputDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
   
		System.out.println("Hello. " + name);
        scanner.close();
    }
}
