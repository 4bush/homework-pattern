package com.narxoz.rpg.characters;

public class Warrior extends Character {

    public Warrior(String name) {
        super(name);
        this.baseHealth = 120;
        this.baseAttack = 18;
        this.baseDefense = 12;
    }

    @Override
    public void displayStats() {
        System.out.println(getFullDescription());
    }
}