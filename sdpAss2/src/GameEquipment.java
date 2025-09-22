interface Weapon {
    void use();
}
interface Armor {
    void wear();
}

interface Potion {
    void drink();
}

class Sword implements Weapon {
    public void use () {
        System.out.println("Swinging sword");
    }
}

class PlateArmor implements Armor {
    public void wear () {
        System.out.println("Wearing plate armor");
    }
}

class HealthPotion implements Potion {
    public void drink () {
        System.out.println("Drinking health potion");
    }
}

class MagicStaff implements Weapon {
    public void use () {
        System.out.println("Casting with magic staff");
    }
}

class Robe implements Armor {
    public void wear () {
        System.out.println("Wearing magic robe");
    }
}

class ManaPotion implements Potion {
    public void drink () {
        System.out.println("Drinking mana potion");
    }
}

interface EquipmentFactory {
    Weapon createWeapon();
    Armor createArmor();
    Potion createPotion();
}

class MedievalEquipmentFactory implements EquipmentFactory {
    public Weapon createWeapon() {
        return new Sword();
    }
    public Armor createArmor() {
        return new PlateArmor();
    }
    public Potion createPotion() {
        return new HealthPotion();
    }
}

class FantasyEquipmentFactory implements EquipmentFactory {
    public Weapon createWeapon() {
        return new MagicStaff();
    }
    public Armor createArmor() {
        return new Robe();
    }
    public Potion createPotion() {
        return new ManaPotion();
    }
}
