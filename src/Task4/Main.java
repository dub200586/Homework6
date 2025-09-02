package Task4;

public class Main {
    public static void main(String[] args) {
        Weapon weapon = new Weapon();
        weapon.name = "Бита";
        weapon.damage = 100;
        Player player = new Player();
        player.weapon = weapon;

        player.attack();
    }
}
