import java.util.Scanner;

/** Point d'entrée du programme. */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Simulation Tri'Tanic ===");
        Scanner clavier = new Scanner(System.in);
        Port port = new Port();
        Robot robot = new Robot();

        port.afficher(robot);
        System.out.print("Direction (z/q/s/d, x pour quitter) : ");
        while (clavier.hasNextLine()) {
            String saisie = clavier.nextLine().trim().toLowerCase();
            if (saisie.equals("x")) {
                break;
            }
            if (saisie.length() != 1 || !robot.deplacer(saisie.charAt(0))) {
                System.out.println("Déplacement impossible.");
            }
            port.afficher(robot);
            System.out.print("Direction (z/q/s/d, x pour quitter) : ");
        }
        clavier.close();
    }
}
