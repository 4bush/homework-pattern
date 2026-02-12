package com.narxoz.rpg.factories.character;

import com.narxoz.rpg.characters.Character;

public abstract class CharacterFactory {
    public abstract Character createCharacter(String name);

    public Character orderCharacter(String name) {
        Character character = createCharacter(name);
        System.out.println("Created: " + character.getClass().getSimpleName() + " named " + name);
        return character;
    }
}