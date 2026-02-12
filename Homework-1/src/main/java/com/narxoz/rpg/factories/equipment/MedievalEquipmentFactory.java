package com.narxoz.rpg.factories.equipment;

import com.narxoz.rpg.equipment.Armor;
import com.narxoz.rpg.equipment.Weapon;

public class MedievalEquipmentFactory implements EquipmentFactory {

    @Override
    public Weapon createWeapon() {
        return new Weapon() {
            public String getName() { return "Longsword"; }
            public int getDamage() { return 15; }
            public String getDescription() { return "Sharp steel blade, medieval style"; }
        };
    }

    @Override
    public Armor createArmor() {
        return new Armor() {
            public String getName() { return "Plate Armor"; }
            public int getDefense() { return 18; }
            public String getDescription() { return "Heavy iron plates for maximum protection"; }
        };
    }
}