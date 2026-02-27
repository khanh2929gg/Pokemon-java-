/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pokemon_team_manager;
import java.util.Scanner;

public class Pokemon_Team_Manager {

 public static void main(String[] args) {
        PokemonTeam myTeam = new PokemonTeam();
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n--- POKEMON TEAM MANAGER ---");
            System.out.println("1. Add Pkm");
            System.out.println("2. Remove Pkm");
            System.out.println("3. Update Pkm");
            System.out.println("4. Search Pkm");
            System.out.println("5. Sort Pkm");
            System.out.println("6. Battle Pkm");
            System.out.println("7. Display Pkm");
            System.out.println("8. Stats Pkm");
            System.out.println("0. Exit (trốn công an)");
            System.out.print("Your choice: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID (PKMxxx): "); String id = sc.nextLine();
                        System.out.print("Enter Name: "); String name = sc.nextLine();
                        System.out.print("Enter Type: "); String type = sc.nextLine();
                        System.out.print("Enter HP (50-500): "); int hp = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Attack (10-200): "); int atk = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Defense (10-200): "); int def = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Speed (1.0-100.0): "); double spd = Double.parseDouble(sc.nextLine());
                        if(myTeam.addPokemon(new Pokemon(id, name, type, hp, atk, def, spd))) System.out.println("Added!");
                        break;
                    case 2:
                        System.out.print("Enter ID to remove: ");
                        if (myTeam.removePokemon(sc.nextLine())) System.out.println("Removed.");
                        else System.out.println("Not found.");
                        break;
                    case 3:
                        System.out.print("Enter ID to update: ");
                        Pokemon p = myTeam.findById(sc.nextLine());
                        if (p != null) {
                            System.out.print("New HP: "); p.setHp(Integer.parseInt(sc.nextLine()));
                            System.out.println("Updated successfully!");
                        } else System.out.println("Not found.");
                        break;
                    case 4:
                        System.out.print("Search by (1.Name / 2.Type): ");
                        int sType = Integer.parseInt(sc.nextLine());
                        if (sType == 1) { System.out.print("Keyword: "); myTeam.searchByName(sc.nextLine()); }
                        else { System.out.print("Type: "); myTeam.searchByType(sc.nextLine()); }
                        break;
                    case 5:
                        myTeam.sortByPowerScore();
                        System.out.println("Sorted by Power Score (Descending).");
                        break;
                    case 6:
                        System.out.print("Enter ID 1: "); String id1 = sc.nextLine();
                        System.out.print("Enter ID 2: "); String id2 = sc.nextLine();
                        myTeam.battle(id1, id2);
                        break;
                    case 7: myTeam.displayTeam(); break;
                    case 8: myTeam.showStatistics(); break;
                    case 0: System.out.println("Goodbye!"); break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                choice = -1;
            }
        } while (choice != 0);
    }    
}
