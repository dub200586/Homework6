package Task4;

public class Player {
    Weapon weapon;

    void attack() {
        System.out.println("Игрок атакует с " + weapon.name + ", нанося " +
        weapon.damage + " урона");
    }

}
