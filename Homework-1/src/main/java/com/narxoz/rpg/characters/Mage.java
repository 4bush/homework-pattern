package com.narxoz.rpg.characters;

public class Mage extends Character {

    public Mage(String name) {
        super(name);
        this.baseHealth = 80;
        this.baseAttack = 25;  // магический урон выше
        this.baseDefense = 6;
    }

    @Override
    public void displayStats() {
        System.out.println(getFullDescription() + "\nSpecial: High magic damage, low physical defense");
    }
}