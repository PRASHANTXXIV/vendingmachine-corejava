import exceptions.InsufficientFundsException;
import exceptions.NotSufficientChangeException;
import exceptions.SoldOutException;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        VendingMachine vm = new VendingMachine();
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Welcome to the Vending Machine ---");

        while (true) {
            System.out.println("\nAvailable Items:");
            for (Item item : Item.values()) {
                System.out.println("- " + item.getItemName() + " | Price: " + item.getItemCost());
            }
            System.out.println("\nPlease select an item (or type 'exit' to quit):");

            String selectedItemName = scanner.next();
            if (selectedItemName.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                Item selectedItem = Item.valueOf(selectedItemName.toUpperCase());
                long price = vm.SelectItemGetPrice(selectedItem);
                System.out.println("You have selected " + selectedItem.getItemName() + ". Price: " + price);

                System.out.println("Please insert coins (FIVE, TEN, HUNDRED, TWOHUNDRED, FIVEHUNDRED, TWOTHOUSAND). Type 'DONE' when finished.");
                long balance = 0;
                while (true) {
                    String coinStr = scanner.next();
                    if (coinStr.equalsIgnoreCase("DONE")) break;
                    try {
                        coin c = coin.valueOf(coinStr.toUpperCase());
                        vm.insertCoin(c);
                        balance += c.getCoinValue();
                        System.out.println("Current balance: " + balance);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid coin. Please use FIVE, TEN, HUNDRED, TWOHUNDRED, FIVEHUNDRED, TWOTHOUSAND.");
                    }
                }

                List<coin> change = vm.collectItemAndChange();
                System.out.println("\nTransaction successful! Please collect your " + selectedItem.getItemName() + ".");
                if (!change.isEmpty()) {
                    System.out.println("Your change is: " + change);
                }

            } catch (IllegalArgumentException e) {
                System.err.println("Invalid item selected. Please try again.");
            } catch (SoldOutException | InsufficientFundsException | NotSufficientChangeException e) {
                System.err.println("\nTransaction failed: " + e.getMessage());
                System.out.println("Refunding your inserted money...");
                List<coin> refund = vm.refund();
                if (!refund.isEmpty()) {
                    System.out.println("Please collect your refund: " + refund);
                }
            }

            ((VendingMachine) vm).printStats();
        }

        System.out.println("\nThank you for using the Vending Machine!");
        scanner.close();
    }
}

