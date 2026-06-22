import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

public final class VendingMachine {
    public static void main(String[] args){
        ArrayList<Item> inventory = new ArrayList<>();
        inventory.add(new Item("Coke", new BigDecimal("1.50")));
        inventory.add(new Item("Chips", new BigDecimal("1.00")));
        inventory.add(new Item("Candy", new BigDecimal("0.75")));

        Scanner sc = new Scanner(System.in);
        BigDecimal balance = new BigDecimal("0.00");
        boolean running = true;

        System.out.println("||| - VENDING MACHINE - |||");
        for(Item item : inventory){
            System.out.println(item.name() + " - $" + item.price());
        }

        while (running) {
            System.out.println("\nBalance: $" + balance);
            System.out.println("Insert coin (0.25, 0.50, 0.25), type 'buy', or 'exit':");

            String input = sc.nextLine().trim().toLowerCase();
        }

        System.out.println("Goodbye!");
        sc.close();
    }
}
