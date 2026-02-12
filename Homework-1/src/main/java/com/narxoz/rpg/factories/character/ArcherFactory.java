package com.narxoz.rpg.factories.character;

import com.narxoz.rpg.characters.Archer;
import com.narxoz.rpg.characters.Character;
import com.narxoz.rpg.characters.Warrior;

public class ArcherFactory extends CharacterFactory {
    @Override
    public Character createCharacter(String name) {
        return new Archer(name);
    }
}