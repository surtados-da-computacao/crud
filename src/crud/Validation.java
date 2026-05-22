package crud;

import java.util.Scanner;

public class Validation {
    Scanner myKB = new Scanner(System.in);
    
    public String readString(String message) {
        System.out.print(message);
        String value = myKB.nextLine();
        return value.trim();
    }
    
    public int readInt(String message) {
        // inicia o loop infinito
        while(true) {
            System.out.print(message);
            String value = myKB.nextLine();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException ex) {
                System.out.println("invalid number");
            }
        }
    }
    
    public double readDouble(String message) {
        // inicia o loop infinito
        while(true) {
            System.out.print(message);
            String value = myKB.nextLine();
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException ex) {
                System.out.println("invalid number");
            }
        }
    }
}
