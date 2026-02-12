package com.narxoz.rpg.factories.equipment;

import com.narxoz.rpg.equipment.Armor;
import com.narxoz.rpg.equipment.Weapon;

public class MysticEquipmentFactory implements EquipmentFactory {

    @Override
    public Weapon createWeapon() {
        return new Weapon() {
            public String getName() { return "Staff of Flames"; }
            public int getDamage() { return 22; }
            public String getDescription() { return "Ancient staff channeling fire magic"; }
        };
    }

    @Override
    public Armor createArmor() {
        return new Armor() {
            public String getName() { return "Robe of Stars"; }
            public int getDefense() { return 10; }
            public String getDescription() { return "Enchanted cloth with star patterns, boosts magic"; }
        };
    }
}