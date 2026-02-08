package studycase;



import java.util.Scanner;

public class ChocolateOffer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of chocolates bought:");
        int bought = sc.nextInt(); // chocolates bought initially

        System.out.println("Enter number of free chocolates (offer 1):");
        int free = sc.nextInt(); // free chocolates from shopkeeper

        System.out.println("Enter number of wrappers needed for 1 chocolate (offer 2):");
        int wrapperOffer = sc.nextInt(); // wrappers required for 1 chocolate

        // Step 1: Total chocolates after offer 1
        int totalChocolates = bought + free;

        // Step 2: Wrappers earned after eating them
        int wrappers = totalChocolates;

        // Step 3: Exchange wrappers (offer 2)
        while (wrappers >= wrapperOffer) {
            int newChocolates = wrappers / wrapperOffer; // chocolates from wrappers
            totalChocolates += newChocolates; // add to total
            wrappers = newChocolates + (wrappers % wrapperOffer); // new wrappers + remainder wrappers
        }

        System.out.println("Total chocolates you can eat: " + totalChocolates);
        sc.close();
    }
}

