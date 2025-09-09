import java.util.Scanner;

public class chinesezodiac {
    public static Scanner scanner = new Scanner(System.in);

    public static int getIntInput(String prompt) { // Gets string input
        System.out.print(prompt); //Gets input
        return scanner.nextInt();
    }

    public static void main(String[] args){
        int year = getIntInput("Enter a year: "); // Input for animal
        
        switch (year % 12) {  // divides year by 12 
            case 0 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "monkey");
            case 1 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "rooster"); // prints out the rooster
            case 2 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "dog");
            case 3 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "pig");
            case 4 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "rat");
            case 5 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "ox");
            case 6 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "tiger");
            case 7 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "rabbit");
            case 8 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "dragon");
            case 9 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "snake");
            case 10 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "horse");
            case 11 -> System.out.print("The Chinese Zodiac animal for " + year + " is: " + "sheep");
            default -> System.out.print("Somehow you don't have a zodical animal lol");
        }
    }
}