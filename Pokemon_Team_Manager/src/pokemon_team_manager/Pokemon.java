/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pokemon_team_manager;

/**
 *
 * @author ADMIN
 */
public class Pokemon {
    private String id;
    private String name;
    private String type;
    private int hp;
    private int attack;
    private int defense;
    private double speed;
    
    public Pokemon() {}
    
    public Pokemon(String id, String name, String type, int hp, int attack, int defense, double speed) {
        this.setId(id);
        this.setName(name);
        this.setType(type);
        this.setHp(hp);
        this.setAttack(attack);
        this.setDefense(defense);
        this.setSpeed(speed);
    }
    
    public double getPowerScore(){
        return (attack * 0.5) + (defense * 0.3) + (speed * 0.2) + (hp * 0.1);
    }
    
    public String getId() {
        return id;
    }
    public void setId(String id){
        if (id.matches("PKM\\d{3}")) this.id = id;
         else throw new IllegalArgumentException("ID format: PKM + 3 digits (e.g., PKM001)");
        }
    
    public String getName() {
        return name; 
    }
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) this.name = name;
        else throw new IllegalArgumentException("Name cannot be empty");
    }
    
    public String getType() {
        return type;
    }
    public void setType(String type) {
        String t = type.trim();
        if (t.equals("Fire") || t.equals("Water") || t.equals("Grass") || t.equals("Electric") || t.equals("Normal")) {
            this.type = t;
        } else throw new IllegalArgumentException("Type must be: Fire, Water, Grass, Electric, or Normal");
    }
    public int getHp() {
        return hp; 
    }
    public void setHp(int hp) {
        if (hp >= 50 && hp <= 500) this.hp = hp;
        else throw new IllegalArgumentException("HP must be 50-500");
    }

    public int getAttack() {
        return attack; 
    }
    public void setAttack(int attack) {
        if (attack >= 10 && attack <= 200) this.attack = attack;
        else throw new IllegalArgumentException("Attack must be 10-200");
    }

    public int getDefense() {
        return defense; 
    }
    public void setDefense(int defense) {
        if (defense >= 10 && defense <= 200) this.defense = defense;
        else throw new IllegalArgumentException("Defense must be 10-200");
    }

    public double getSpeed() { 
        return speed; 
    }
    public void setSpeed(double speed) {
        if (speed >= 1.0 && speed <= 100.0) this.speed = speed;
        else throw new IllegalArgumentException("Speed must be 1.0-100.0");
    }

    @Override
    public String toString() {
        return String.format("| %-7s | %-10s | %-10s | %3d | %6d | %7d | %5.1f | %11.1f |",
                id, name, type, hp, attack, defense, speed, getPowerScore());
    }
}
