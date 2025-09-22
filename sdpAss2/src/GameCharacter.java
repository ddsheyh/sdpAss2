interface Character {
    void attack ();
    void defend ();
    String getType();
}

class Warrior implements Character {
    public void attack() {
        System.out.println("Warrior attacks with sword");
    }
    public void defend() {
        System.out.println("Warrior blocks with shield");
    }
    public String getType() {
        return "Warrior";
    }
}

class Mage implements Character {
    public void attack() {
        System.out.println("Mage casts fireball");
    }
    public void defend() {
        System.out.println("Mage create magic barrier");
    }
    public String getType() {
        return "Mage";
    }
}

class Archer implements Character {
    public void attack () {
        System.out.println("Archer shoots arrow");
    }
    public void defend() {
        System.out.println("Archer dodges attack");
    }
    public String getType() {
        return "Archer";
    }
}

interface CharacterFactory {
    Character createCharacter();
}

class WarriorFactory implements CharacterFactory {
    public Character createCharacter() {
        return new Warrior();
    }
}

class MageFactory implements CharacterFactory {
    public Character createCharacter() {
        return new Mage();
    }
}

class ArcherFactory implements CharacterFactory {
    public Character createCharacter() {
        return new Archer();
    }
}