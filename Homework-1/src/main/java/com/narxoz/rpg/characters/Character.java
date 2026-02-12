package com.narxoz.rpg.characters;

import com.narxoz.rpg.equipment.Armor;
import com.narxoz.rpg.equipment.Weapon;

public abstract class Character {
    protected String name;
    protected int baseHealth;
    protected int baseAttack;
    protected int baseDefense;

    protected Weapon weapon;
    protected Armor armor;

    public Character(String name) {
        this.name = name;
    }

    public void equipWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void equipArmor(Armor armor) {
        this.armor = armor;
    }

    public abstract void displayStats();

    public String getFullDescription() {
        return name + " (" + this.getClass().getSimpleName() + ")\n" +
                "Health: " + (baseHealth + (armor != null ? armor.getDefense() : 0)) + "\n" +
                "Attack: " + (baseAttack + (weapon != null ? weapon.getDamage() : 0)) + "\n" +
                "Defense: " + (baseDefense + (armor != null ? armor.getDefense() / 2 : 0)) + "\n" +
                "Weapon: " + (weapon != null ? weapon.getName() + " (" + weapon.getDescription() + ")" : "None") + "\n" +
                "Armor: " + (armor != null ? armor.getName() + " (" + armor.getDescription() + ")" : "None");
    }
}