package com.narxoz.rpg.characters;

public class Archer extends Character {

    public Archer(String name) {
        super(name);
        this.baseHealth = 100;
        this.baseAttack = 20;
        this.baseDefense = 8;
    }

    @Override
    public void displayStats() {
        System.out.println(getFullDescription() + "\nSpecial: Ranged attacks, good mobility");
    }
}