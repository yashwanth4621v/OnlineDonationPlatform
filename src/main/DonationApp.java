package main;

import dao.*;
import java.util.*;

public class DonationApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DonorDAO donorDAO = new DonorDAO();
        DonationDAO donationDAO = new DonationDAO();
        LeaderboardDAO leaderboardDAO = new LeaderboardDAO();

        while (true) {
            System.out.println("\n--- Online Donation Platform ---");
            System.out.println("1. Add Donor");
            System.out.println("2. View Donors");
            System.out.println("3. Add Donation");
            System.out.println("4. View Donations");
            System.out.println("5. View Leaderboard");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter donor name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter donor email: ");
                    String email = sc.nextLine();
                    donorDAO.addDonor(name, email);
                    break;

                case 2:
                    System.out.println("Donors: " + donorDAO.getAllDonors());
                    break;

                case 3:
                    System.out.print("Enter Donor ID: ");
                    int donorId = sc.nextInt();
                    System.out.print("Enter donation amount: ");
                    double amount = sc.nextDouble();
                    donationDAO.addDonation(donorId, amount);
                    break;

                case 4:
                    System.out.println("Donations: " + donationDAO.getAllDonations());
                    break;

                case 5:
                    System.out.println("Leaderboard:");
                    leaderboardDAO.getLeaderboard().forEach((donor, total) ->
                        System.out.println(donor + " - ₹" + total)
                    );
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}
