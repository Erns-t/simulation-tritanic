import java.util.Random;

/**
 * Représente le bassin du port sous la forme d'une grille.
 * La case (0, 0), en haut à gauche, est le quai.
 */
public class Port {

    public static final int LARGEUR = 10;
    public static final int HAUTEUR = 6;

    // objets[y][x] vaut null quand la case est vide
    private final TypeObjet[][] objets = new TypeObjet[HAUTEUR][LARGEUR];

    /** Place des objets au hasard, sur des cases vides et jamais sur le quai. */
    public void placerObjetsAuHasard(int nombre, Random hasard) {
        // Garde-fou : sans lui, la boucle serait infinie dans un port plein
        int casesLibres = LARGEUR * HAUTEUR - 1 - compterObjets();
        int restants = Math.min(nombre, casesLibres);
        TypeObjet[] types = TypeObjet.values();

        while (restants > 0) {
            int x = hasard.nextInt(LARGEUR);
            int y = hasard.nextInt(HAUTEUR);
            boolean quai = (x == 0 && y == 0);
            if (!quai && objets[y][x] == null) {
                objets[y][x] = types[hasard.nextInt(types.length)];
                restants--;
            }
        }
    }

    public void placerObjet(int x, int y, TypeObjet objet) {
        objets[y][x] = objet;
    }

    public TypeObjet getObjet(int x, int y) {
        return objets[y][x];
    }

    public void retirerObjet(int x, int y) {
        objets[y][x] = null;
    }

    public int compterObjets() {
        int total = 0;
        for (TypeObjet[] ligne : objets) {
            for (TypeObjet objet : ligne) {
                if (objet != null) {
                    total++;
                }
            }
        }
        return total;
    }

    /** Affiche la grille : R = robot, Q = quai, o = objet non identifié, . = eau. */
    public void afficher(Robot robot) {
        for (int y = 0; y < HAUTEUR; y++) {
            for (int x = 0; x < LARGEUR; x++) {
                if (x == robot.getX() && y == robot.getY()) {
                    System.out.print("R ");
                } else if (x == 0 && y == 0) {
                    System.out.print("Q ");
                } else if (objets[y][x] != null) {
                    System.out.print("o ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}
