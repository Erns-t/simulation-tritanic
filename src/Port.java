/**
 * Représente le bassin du port sous la forme d'une grille.
 * La case (0, 0), en haut à gauche, est le quai.
 */
public class Port {

    public static final int LARGEUR = 10;
    public static final int HAUTEUR = 6;

    /** Affiche la grille : R = robot, Q = quai, . = eau. */
    public void afficher(Robot robot) {
        for (int y = 0; y < HAUTEUR; y++) {
            for (int x = 0; x < LARGEUR; x++) {
                if (x == robot.getX() && y == robot.getY()) {
                    System.out.print("R ");
                } else if (x == 0 && y == 0) {
                    System.out.print("Q ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}
