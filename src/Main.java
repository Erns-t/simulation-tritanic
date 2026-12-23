import java.util.Random;
import java.util.Scanner;

/** Point d'entrée du programme : menu, déroulement de la mission et bilan. */
public class Main {

    private static final int NOMBRE_OBJETS = 12;
    private static final int PAUSE_MS = 300; // pause entre deux déplacements automatiques

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Simulation Tri'Tanic ===");
        Scanner clavier = new Scanner(System.in);

        String choix = demanderMode(clavier);
        if (!choix.equals("3")) {
            Port port = new Port();
            port.placerObjetsAuHasard(NOMBRE_OBJETS, new Random());
            Robot robot = new Robot();

            if (choix.equals("1")) {
                piloterAutomatiquement(port, robot);
            } else {
                piloterAuClavier(clavier, port, robot);
            }
            afficherBilan(port, robot);
        }
        clavier.close();
    }

    /** Redemande tant que la réponse n'est pas 1, 2 ou 3. */
    private static String demanderMode(Scanner clavier) {
        System.out.println("1. Mode automatique");
        System.out.println("2. Mode manuel");
        System.out.println("3. Quitter");
        System.out.print("Votre choix : ");
        while (clavier.hasNextLine()) {
            String choix = clavier.nextLine().trim();
            if (choix.equals("1") || choix.equals("2") || choix.equals("3")) {
                return choix;
            }
            System.out.print("Choix invalide, tapez 1, 2 ou 3 : ");
        }
        return "3";
    }

    private static void piloterAutomatiquement(Port port, Robot robot) throws InterruptedException {
        PiloteAutomatique pilote = new PiloteAutomatique();
        afficherEtat(port, robot);
        while (!missionFinie(port, robot)) {
            robot.deplacer(pilote.choisirDirection(port, robot), port);
            afficherEtat(port, robot);
            Thread.sleep(PAUSE_MS);
        }
    }

    private static void piloterAuClavier(Scanner clavier, Port port, Robot robot) {
        afficherEtat(port, robot);
        while (!missionFinie(port, robot)) {
            System.out.print("Direction (z/q/s/d, x pour quitter) : ");
            if (!clavier.hasNextLine()) {
                return;
            }
            String saisie = clavier.nextLine().trim().toLowerCase();
            if (saisie.equals("x")) {
                return;
            }
            if (saisie.length() != 1 || !robot.deplacer(saisie.charAt(0), port)) {
                System.out.println("Déplacement impossible.");
            }
            afficherEtat(port, robot);
        }
    }

    /** Mission finie : panne, ou port propre et robot rentré au quai. */
    private static boolean missionFinie(Port port, Robot robot) {
        return robot.estEnPanne()
                || (port.compterObjets() == 0 && robot.estAuQuai());
    }

    private static void afficherEtat(Port port, Robot robot) {
        System.out.println();
        port.afficher(robot);
        System.out.println("Batterie : " + robot.getBatterie() + "/" + Robot.BATTERIE_MAX
                + " | Stockage : " + robot.getStockage() + "/" + Robot.STOCKAGE_MAX);
    }

    private static void afficherBilan(Port port, Robot robot) {
        System.out.println();
        System.out.println("=== Bilan de la mission ===");
        if (robot.estEnPanne()) {
            System.out.println("Panne de batterie : le robot n'a pas pu rentrer.");
        } else if (missionFinie(port, robot)) {
            System.out.println("Mission réussie : le port est propre !");
        } else {
            System.out.println("Mission interrompue.");
        }
        System.out.println("Déchets déposés au quai : " + robot.getDechetsDeposes());
        System.out.println("Animaux et algues relâchés : " + robot.getObjetsRelaches());
        System.out.println("Objets restants dans le port : " + port.compterObjets());
        System.out.println("Déplacements : " + robot.getDeplacements());
    }
}
