public class AnythingPractice {
    public static void main(String[] args) {

        Player player1 = new Player( "Mbonde", 59);
        Player player2 = new Player( "link", 90);
        Player player3 = new Player( "Zelda", 75);

        System.out.println("---------LET THE BATTLE BEGIN!!--------");
        while (!player1.isDead()) {
            player3.attack(player1);
            System.out.println("\n" + player1.getName() + " has been hit, health is now at " + player1.getHealth());
        }
        System.out.println(" we have lost " + player1.getName());






    }
}