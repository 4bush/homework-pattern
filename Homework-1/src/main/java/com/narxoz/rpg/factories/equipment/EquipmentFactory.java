package com.narxoz.rpg.factories.equipment;

import com.narxoz.rpg.equipment.Armor;
import com.narxoz.rpg.equipment.Weapon;

public interface EquipmentFactory {
    Weapon createWeapon();
    Armor createArmor();
}