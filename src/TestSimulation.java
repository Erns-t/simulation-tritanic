import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Random;

/** Tests simples, sans bibliothèque : lancer ce fichier pour tout vérifier. */
public class TestSimulation {

    // Affichage réservé aux résultats : les messages du robot sont masqués
    private static final PrintStream console = System.out;

    private static int echecs = 0;

    public static void main(String[] args) {
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));

        testLimitesDuPort();
        testTri();
        testStockagePlein();
        testPanne();
        testPiloteAutomatique();

        console.println();
        if (echecs == 0) {
            console.println("Tous les tests sont réussis.");
        } else {
            console.println(echecs + " test(s) en échec.");
            System.exit(1);
        }
    }

    private static void testLimitesDuPort() {
        Robot robot = new Robot();
        Port port = new Port();
        verifier("le robot ne sort pas du port",
                !robot.deplacer('z', port) && !robot.deplacer('q', port));
        verifier("un refus ne consomme pas de batterie",
                robot.getBatterie() == Robot.BATTERIE_MAX);
    }

    private static void testTri() {
        Port port = new Port();
        port.placerObjet(1, 0, TypeObjet.BOUTEILLE);
        port.placerObjet(2, 0, TypeObjet.POISSON);
        Robot robot = new Robot();
        avancer(robot, port, "dd");
        verifier("la bouteille est gardée", robot.getStockage() == 1);
        verifier("le poisson est relâché", robot.getObjetsRelaches() == 1);
        avancer(robot, port, "qq");
        verifier("le déchet est déposé au quai",
                robot.getDechetsDeposes() == 1 && robot.getStockage() == 0);
    }

    private static void testStockagePlein() {
        Port port = new Port();
        for (int x = 1; x <= Robot.STOCKAGE_MAX + 1; x++) {
            port.placerObjet(x, 0, TypeObjet.SAC);
        }
        Robot robot = new Robot();
        avancer(robot, port, "dddddd");
        verifier("un déchet reste dans l'eau si le stockage est plein",
                robot.estPlein() && port.compterObjets() == 1);
    }

    private static void testPanne() {
        Port port = new Port();
        Robot robot = new Robot();
        robot.deplacer('d', port);
        // Aller-retour entre deux cases sans jamais repasser par le quai
        for (int i = 0; i < Robot.BATTERIE_MAX; i++) {
            robot.deplacer(i % 2 == 0 ? 'd' : 'q', port);
        }
        verifier("le robot tombe en panne sans recharge", robot.estEnPanne());
    }

    /** Le pilote doit nettoyer 200 ports différents sans jamais tomber en panne. */
    private static void testPiloteAutomatique() {
        PiloteAutomatique pilote = new PiloteAutomatique();
        boolean toutBon = true;
        for (int graine = 0; graine < 200; graine++) {
            Port port = new Port();
            port.placerObjetsAuHasard(12, new Random(graine));
            Robot robot = new Robot();
            int tours = 0;
            while ((port.compterObjets() > 0 || !robot.estAuQuai()) && tours < 1000) {
                robot.deplacer(pilote.choisirDirection(port, robot), port);
                tours++;
            }
            int traites = robot.getDechetsDeposes() + robot.getObjetsRelaches();
            if (robot.estEnPanne() || traites != 12) {
                toutBon = false;
            }
        }
        verifier("le pilote automatique nettoie 200 ports sans panne", toutBon);
    }

    private static void avancer(Robot robot, Port port, String directions) {
        for (char direction : directions.toCharArray()) {
            robot.deplacer(direction, port);
        }
    }

    private static void verifier(String description, boolean condition) {
        console.println((condition ? "[OK]    " : "[ECHEC] ") + description);
        if (!condition) {
            echecs++;
        }
    }
}
