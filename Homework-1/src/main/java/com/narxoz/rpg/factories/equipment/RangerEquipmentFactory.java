package com.narxoz.rpg.factories.equipment;

import com.narxoz.rpg.equipment.Armor;
import com.narxoz.rpg.equipment.Weapon;

public class RangerEquipmentFactory implements EquipmentFactory {

    @Override
    public Weapon createWeapon() {
        return new Weapon() {
            public String getName() { return "Elven Longbow"; }
            public int getDamage() { return 18; }
            public String getDescription() { return "Lightweight bow with high range and precision"; }
        };
    }

    @Override
    public Armor createArmor() {
        return new Armor() {
            public String getName() { return "Leather Armor"; }
            public int getDefense() { return 12; }
            public String getDescription() { return "Studded leather for mobility and camouflage"; }
        };
    }
}