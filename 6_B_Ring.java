import java.util.Scanner;

class Ring {

    static int n = 5;

    // Process status
    static boolean active[] = { true, true, true, true, true };

    static int coordinator = 5;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== RING ALGORITHM =====");

            System.out.println("1. Display Processes");
            System.out.println("2. Down Process");
            System.out.println("3. Up Process");
            System.out.println("4. Start Election");
            System.out.println("5. Show Coordinator");
            System.out.println("6. Exit");

            System.out.print("\nEnter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayProcesses();
                    break;

                case 2:
                    System.out.print("Enter process to DOWN: ");

                    int down = sc.nextInt();

                    if (active[down - 1] == true) 
                    {
                        active[down - 1] = false;

                        System.out.println("Process P" + down + " is DOWN");
                    } 
                    else 
                    {
                        System.out.println("Process already DOWN");
                    }

                    break;

                case 3:

                    System.out.print("Enter process to UP: ");
                    int up = sc.nextInt();

                    if (active[up - 1] == false) {
                        active[up - 1] = true;

                        System.out.println("Process P" + up + " is UP");

                    } else {
                        System.out.println("Process already active");
                    }

                    break;

                case 4:

                    System.out.print("Enter initiator process: ");

                    int initiator = sc.nextInt();

                    election(initiator);

                    break;

                case 5:
                    System.out.println("Current Coordinator: P" + coordinator);

                    break;

                case 6:

                    System.out.println("Exiting...");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }

    // Display all processes
    static void displayProcesses() {
        System.out.println("\nProcess Status:");

        for (int i = 0; i < n; i++) 
        {
            if (active[i] == true) 
            {
                System.out.println("P" + (i + 1) + " is ACTIVE");
            } 
            else 
            {
                System.out.println("P" + (i + 1) + " is DOWN");
            } 
        }
    }

    // Election method
    static void election(int initiator) {

        if (initiator < 1 || initiator > n) {

            System.out.println(
                    "Invalid Process Number");

            return;
        }

        if (active[initiator - 1] == false) {
            System.out.println("Process P" + initiator + " is DOWN");
            return;
        }

        System.out.println("\nElection started by P" + initiator);

        int maxId = -1;

        int i = initiator - 1;

        // Election message passing
        do {
            if (active[i] == true) {
                System.out.println("Election message passed by P" + (i + 1));

                if (i > maxId) {
                    maxId = i;
                }
            }

            i = (i + 1) % n;

        } while (i != initiator - 1);

        coordinator = maxId + 1;

        System.out.println("\nNew Coordinator is P" + coordinator);

        // Coordinator message passing
        i = maxId;

        do 
        {
            if (active[i] == true) 
            {
                System.out.println("Coordinator message passed by P" + (i + 1));
            }

            i = (i + 1) % n;

        } while (i != maxId);

        System.out.println("Election Completed"); 
    }
}