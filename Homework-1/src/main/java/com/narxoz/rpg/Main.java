package com.narxoz.rpg;

import com.narxoz.rpg.characters.Character;
import com.narxoz.rpg.factories.character.*;
import com.narxoz.rpg.factories.equipment.*;

public class Main {
    public static void main(String[] args) {
        // Factory Method — создаём персонаж
        CharacterFactory warriorFactory = new WarriorFactory();
        CharacterFactory mageFactory    = new MageFactory();
        CharacterFactory archerFactory  = new ArcherFactory();

// Теперь через фабрики создаём самих персонажей
        Character warrior = warriorFactory.orderCharacter("Conan");
        Character mage    = mageFactory.orderCharacter("Gandalf");
        Character archer  = archerFactory.orderCharacter("Legolas");

        // Abstract Factory — разные сеты экипировки
        EquipmentFactory medieval = new MedievalEquipmentFactory();
        EquipmentFactory mystic = new MysticEquipmentFactory();
        EquipmentFactory ranger = new RangerEquipmentFactory();

        System.out.println("\n=== Equipping characters ===\n");

        warrior.equipWeapon(medieval.createWeapon());
        warrior.equipArmor(medieval.createArmor());
        warrior.displayStats();

        System.out.println("-------------------");

        mage.equipWeapon(mystic.createWeapon());
        mage.equipArmor(mystic.createArmor());
        mage.displayStats();

        System.out.println("-------------------");

        archer.equipWeapon(ranger.createWeapon());
        archer.equipArmor(ranger.createArmor());
        archer.displayStats();

        // Бонус: можно поменять сет на другого персонажа
        System.out.println("-------------------\nMix test:");
        warrior.equipWeapon(mystic.createWeapon());
        warrior.equipArmor(ranger.createArmor());
        warrior.displayStats();

        System.out.println("\n=== Mix test (воин в магической экипировке) ===\n");
        warrior.equipWeapon(mystic.createWeapon());
        warrior.equipArmor(ranger.createArmor());
        warrior.displayStats();
    }
}