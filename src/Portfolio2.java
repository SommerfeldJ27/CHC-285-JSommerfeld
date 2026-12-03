
import java.util.ArrayList;
import java.util.Scanner;
public class Portfolio2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> Teams = new ArrayList<String>();
        int choice = 0;
        while (choice != 6)
        {
            System.out.println("Welcome to The Tournament! Please select from the following options: ");
            System.out.println("1. View Teams");
            System.out.println("2. Register a Team");
            System.out.println("3. Remove a Team");
            System.out.println("4. View Players");
            System.out.println("5. Tournament Breakdown");
            System.out.println("6. Close Up");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1)
            {
                System.out.println("Teams: " + Teams);
            }
            else if (choice == 2)
            {
                System.out.print("Enter Team Name: ");
                String teamName = sc.nextLine();
                Teams.add(teamName);
                System.out.println(teamName + " has been registered");
            }
            else if (choice == 3)
            {
                System.out.print("Which team would you like to remove:");
                String teamName = sc.nextLine();

                if (Teams.remove(teamName))
                {
                    System.out.println(teamName + " has been removed");
                }
                else
                {
                    System.out.println("Team not found");
                }
            }
            else if (choice == 4)
            {
                System.out.println("Players");
                // Players will be added later
            }
            else if (choice == 5)
            {
                System.out.println("Tournament Breakdown");
            }
            else if (choice == 6)
            {
                System.out.println("Closing Up Shop...");
            }
            else
            {
                System.out.println("Invalid Option please try again");
            }
        }
        sc.close();
    }
}