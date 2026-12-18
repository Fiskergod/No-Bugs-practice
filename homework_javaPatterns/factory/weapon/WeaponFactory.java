package homework_javaPatterns.factory.weapon;

abstract class WeaponFactory {
    public abstract Weapon createWeapon();

    public void useWeapon() {
        Weapon weapon = createWeapon();
        weapon.hit();
    }
}