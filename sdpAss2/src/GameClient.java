public class GameClient {
    public static void main(String[] args) {
        System.out.println("===Factory Method Demo===");

        CharacterFactory warriorFactory = new WarriorFactory();
        CharacterFactory mageFactory = new MageFactory();

        Character warrior  = warriorFactory.createCharacter();
        Character mage = mageFactory.createCharacter();

        warrior.attack();
        mage.defend();

        System.out.println("\n=== Abstract Factory Demo ===");

        EquipmentFactory medievalFactory = new MedievalEquipmentFactory();
        EquipmentFactory fantasyFactory = new FantasyEquipmentFactory();

        Weapon sword = medievalFactory.createWeapon();
        Armor plateArmor = medievalFactory.createArmor();
        Potion healtPotion = medievalFactory.createPotion();

        sword.use();
        plateArmor.wear();
        healtPotion.drink();

        System.out.println("---");

        Weapon staff = fantasyFactory.createWeapon();
        Armor robe = fantasyFactory.createArmor();
        Potion manaPotion = fantasyFactory.createPotion();

        staff.use();
        robe.wear();
        manaPotion.drink();

        System.out.println("\n=== Combined Usage ===");

        createFullCharacter(warriorFactory, medievalFactory);
    }

    private static void createFullCharacter(CharacterFactory charFactory, EquipmentFactory equipFactory) {
        Character character = charFactory.createCharacter();
        Weapon weapon = equipFactory.createWeapon();
        Armor armor = equipFactory.createArmor();

        System.out.println("Created " + character.getType());
        character.attack();
        weapon.use();
        armor.wear();
    }
}
