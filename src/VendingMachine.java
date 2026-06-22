import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Locale;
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
            System.out.println("Insert coin (0.25, 0.50, 1.00), type 'buy', or 'exit':");

            String input = sc.nextLine().trim().toLowerCase();

            switch (input){
                case "0.25":
                    balance = balance.add(new BigDecimal("0.25"));
                    System.out.println("\nNew Balance: $" + balance);
                    System.out.println("Insert coin (0.25, 0.50, 1.00), type 'buy', or 'exit':");
                    break;

                case "0.50":
                    balance = balance.add(new BigDecimal("0.50"));
                    System.out.println("\nNew Balance: $" + balance);
                    System.out.println("Insert coin (0.25, 0.50, 1.00), type 'buy', or 'exit':");
                    break;

                case "1.00":
                    balance = balance.add(new BigDecimal("1.00"));
                    System.out.println("\nNew Balance: $" + balance);
                    System.out.println("Insert coin (0.25, 0.50, 1.00), type 'buy', or 'exit':");
                    break;

                case "exit":

                    running = false;
                    break;
                case "buy":

                    System.out.println("||| - VENDING MACHINE - |||");
                    for(Item item : inventory){
                        System.out.println(item.name() + " - $" + item.price());
                    }
                    System.out.println("Type the Item Name: ");
                    String op = sc.nextLine().trim().toLowerCase();
                    boolean found = false;
                    for (Item item : inventory){
                        if(op.equalsIgnoreCase(item.name())) {
                            found = true;
                            if (balance.compareTo(item.price()) >= 0) {
                                balance = balance.subtract(item.price());
                                System.out.println("You've bought " + item.name() + " for $" + item.price());
                            } else {
                                System.out.println("Insufficient funds. Insert more coins.");
                            }
                        }

                    }
                    if (!found){
                        System.out.println("Item not found.");
                    }
                    break;


                default:
                    System.out.println("Invalid Operation. Try again.");



            }
        }

        System.out.println("Goodbye!");
        sc.close();
    }
}
