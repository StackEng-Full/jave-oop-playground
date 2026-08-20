public class Player {

   private String name;
   private int health;

    public Player(String startingName, int startingHealth){
        name = startingName;
        health = startingHealth;
    }

    public int getHealth() {
        return health;
    }

    public String getName() {
        return name;
    }

    public void takeDamage (int amount){
        health -= amount;
        System.out.println(name + " took " + amount + " damage! Health is now: " + health);
    }

    // This method returns a boolean value back to whoever called it
    public boolean isDead() {
        if (health <= 0) {
            System.out.println("Unfortunately " + name + " Has not made it....");
            return true;
        } else {
            System.out.println(name + " is alive");
            return false;
        }
    }

    public void attack(Player target) {
        System.out.println(name + " Lunges forward to attack " + target.getName() + "!!");
        target.takeDamage(15);
    }
}