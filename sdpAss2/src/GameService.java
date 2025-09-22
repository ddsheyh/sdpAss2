public class GameService {
    private final CharacterFactory characterFactory;
    private final EquipmentFactory equipmentFactory;

    public GameService(CharacterFactory characterFactory, EquipmentFactory equipmentFactory) {
        this.characterFactory = characterFactory;
        this.equipmentFactory = equipmentFactory;
    }

    public void createAndEquipCharacter() {
        Character character = characterFactory.createCharacter();
        Weapon weapon = equipmentFactory.createWeapon();
        Armor armor = equipmentFactory.createArmor();

        System.out.println("Equipping " + character.getType());
        character.attack();
        weapon.use();
        armor.wear();
    }

    public void demonstrateCombat() {
        Character character = characterFactory.createCharacter();
        Weapon weapon = equipmentFactory.createWeapon();

        System.out.println("Combat demonstration:");

        character.attack();
        weapon.use();
        character.defend();
    }
}
