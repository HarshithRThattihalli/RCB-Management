import java.util.ArrayList;
import java.util.Scanner;

// Player class
class Player {
    String name;
    int age;
    String role;
    int runs;

    Player(String name, int age, String role, int runs) {
        this.name = name;
        this.age = age;
        this.role = role;
        this.runs = runs;
    }

    void display() {
        System.out.println(name + " | Age: " + age + " | Role: " + role + " | Runs: " + runs);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Player> players = new ArrayList<>();

        int choice = 0;

        while (choice != 5) {
            System.out.println("\n===== RCB Team Management =====");
            System.out.println("1. Add Player");
            System.out.println("2. Show All Players");
            System.out.println("3. Search Player");
            System.out.println("4. Total Players");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // FIX: clear buffer

            if (choice == 1) {
                System.out.print("Enter player name: ");
                String name = sc.nextLine();

                System.out.print("Enter age: ");
                int age = sc.nextInt();
                sc.nextLine(); // FIX

                System.out.print("Enter role: ");
                String role = sc.nextLine();

                System.out.print("Enter runs: ");
                int runs = sc.nextInt();
                sc.nextLine(); // FIX

                players.add(new Player(name, age, role, runs));
                System.out.println("Player added successfully!");
            }

            else if (choice == 2) {
                if (players.size() == 0) {
                    System.out.println("No players added.");
                } else {
                    System.out.println("\n--- Players List ---");
                    for (int i = 0; i < players.size(); i++) {
                        players.get(i).display();
                    }
                }
            }

            else if (choice == 3) {
                System.out.print("Enter player name to search: ");
                String search = sc.nextLine();

                boolean found = false;

                for (int i = 0; i < players.size(); i++) {
                    if (players.get(i).name.equalsIgnoreCase(search)) {
                        players.get(i).display();
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Player not found.");
                }
            }

            else if (choice == 4) {
                System.out.println("Total Players: " + players.size());
            }

            else if (choice == 5) {
                System.out.println("Exiting...");
            }

            else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}