import java.util.Random;
import java.util.Scanner;

/** Point d'entrée du programme. */
public class Main {

    private static final int NOMBRE_OBJETS = 12;

    public static void main(String[] args) {
        System.out.println("=== Simulation Tri'Tanic ===");
        Scanner clavier = new Scanner(System.in);
        Port port = new Port();
        port.placerObjetsAuHasard(NOMBRE_OBJETS, new Random());
        Robot robot = new Robot();

        port.afficher(robot);
        System.out.print("Direction (z/q/s/d, x pour quitter) : ");
        while (port.compterObjets() > 0 && clavier.hasNextLine()) {
            String saisie = clavier.nextLine().trim().toLowerCase();
            if (saisie.equals("x")) {
                break;
            }
            if (saisie.length() != 1 || !robot.deplacer(saisie.charAt(0), port)) {
                System.out.println("Déplacement impossible.");
            }
            port.afficher(robot);
            System.out.print("Direction (z/q/s/d, x pour quitter) : ");
        }

        System.out.println();
        System.out.println("Déchets ramassés : " + robot.getDechetsRamasses());
        System.out.println("Objets relâchés : " + robot.getObjetsRelaches());
        clavier.close();
    }
}
