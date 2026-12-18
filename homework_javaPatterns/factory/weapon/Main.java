package homework_javaPatterns.factory.weapon;

public class Main {
    static void main(String[] args) {
        WeaponFactory sword = new SwordFactory();
        WeaponFactory bow = new BowFactory();
        WeaponFactory gun = new GunFactory();

        sword.useWeapon();
        bow.useWeapon();
        gun.useWeapon();
    }
}