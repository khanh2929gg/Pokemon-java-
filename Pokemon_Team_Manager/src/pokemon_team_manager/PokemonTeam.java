/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pokemon_team_manager;
import java.util.Arrays;
/**
 *
 * @author ADMIN
 */
public class PokemonTeam {
    private Pokemon[] team = new Pokemon[6];
    private int count = 0;

    public int getCount() { return count; }

    // a. Add Pokemon
    public boolean addPokemon(Pokemon p) {
        if (count >= 6) {
            System.out.println("Team is full!");
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (team[i].getId().equalsIgnoreCase(p.getId())) {
                System.out.println("Duplicate ID!");
                return false;
            }
        }
        team[count++] = p;
        return true;
    }

    // b. Remove Pokemon
    public boolean removePokemon(String id) {
        for (int i = 0; i < count; i++) {
            if (team[i].getId().equalsIgnoreCase(id)) {
                for (int j = i; j < count - 1; j++) {
                    team[j] = team[j + 1];
                }
                team[--count] = null;
                return true;
            }
        }
        return false;
    }

    // c. Update Pokemon
    public Pokemon findById(String id) {
        for (int i = 0; i < count; i++) {
            if (team[i].getId().equalsIgnoreCase(id)) return team[i];
        }
        return null;
    }

    // d. Search Pokemon
    public void searchByName(String keyword) {
        for (int i = 0; i < count; i++) {
            if (team[i].getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(team[i]);
            }
        }
    }

    public void searchByType(String type) {
        for (int i = 0; i < count; i++) {
            if (team[i].getType().equalsIgnoreCase(type)) {
                System.out.println(team[i]);
            }
        }
    }

    // e. Sort (Using Selection Sort)
    public void sortByPowerScore() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (team[i].getPowerScore() < team[j].getPowerScore()) {
                    Pokemon temp = team[i];
                    team[i] = team[j];
                    team[j] = temp;
                }
            }
        }
    }

    // f. Battle Simulation
    public void battle(String id1, String id2) {
        Pokemon p1 = findById(id1);
        Pokemon p2 = findById(id2);
        if (p1 == null || p2 == null) {
            System.out.println("One or both Pokemon not found!");
            return;
        }
        System.out.println("=== BATTLE: " + p1.getName() + " vs " + p2.getName() + " ===");
        if (p1.getSpeed() > p2.getSpeed()) System.out.println(p1.getName() + " strikes first!");
        else if (p2.getSpeed() > p1.getSpeed()) System.out.println(p2.getName() + " strikes first!");

        if (p1.getPowerScore() > p2.getPowerScore()) {
            System.out.printf(">>> Winner: %s (Power: %.1f vs %.1f) <<<\n", p1.getName(), p1.getPowerScore(), p2.getPowerScore());
        } else if (p2.getPowerScore() > p1.getPowerScore()) {
            System.out.printf(">>> Winner: %s (Power: %.1f vs %.1f) <<<\n", p2.getName(), p2.getPowerScore(), p1.getPowerScore());
        } else System.out.println("It's a draw!");
    }

    // g. Display Team
    public void displayTeam() {
        System.out.println("----------------------------------------------------------------------------------");
        System.out.println("| ID      | Name       | Type       | HP  | Attack | Defense | Speed | Power Score |");
        System.out.println("----------------------------------------------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.println(team[i]);
        }
        System.out.println("----------------------------------------------------------------------------------");
        System.out.println("Team size: " + count + "/6");
    }

    // h. Team Statistics
    public void showStatistics() {
        if (count == 0) return;
        int totalHp = 0;
        double totalAtk = 0;
        Pokemon strongest = team[0], weakest = team[0];
        for (int i = 0; i < count; i++) {
            totalHp += team[i].getHp();
            totalAtk += team[i].getAttack();
            if (team[i].getPowerScore() > strongest.getPowerScore()) strongest = team[i];
            if (team[i].getPowerScore() < weakest.getPowerScore()) weakest = team[i];
        }
        System.out.println("Total Team HP: " + totalHp);
        System.out.printf("Average Attack: %.2f\n", (totalAtk / count));
        System.out.println("Strongest: " + strongest.getName() + " (" + strongest.getPowerScore() + ")");
        System.out.println("Weakest: " + weakest.getName() + " (" + weakest.getPowerScore() + ")");
    }
}