package com.narxoz.rpg.factories.character;

import com.narxoz.rpg.characters.Character;
import com.narxoz.rpg.characters.Mage;

public class MageFactory extends CharacterFactory {
    @Override
    public Character createCharacter(String name) {
        return new Mage(name);
    }
}