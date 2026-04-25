package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    static void main() {
        class UserInputUC3 {

            public static int getSlotInput() {
                Scanner sc = new Scanner(System.in);

                System.out.print("Enter a slot number (1-9): ");
                int slot = sc.nextInt();

                return slot;
            }

            public static void main(String[] args) {

                int selectedSlot = getSlotInput();

                System.out.println("You selected slot: " + selectedSlot);
            }
        }
    }
}
