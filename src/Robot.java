/** Le robot nettoyeur : il se déplace, ramasse les déchets et relâche le vivant. */
public class Robot {

    public static final int BATTERIE_MAX = 40; // 1 déplacement = 1 unité
    public static final int STOCKAGE_MAX = 5;  // nombre de déchets à bord

    // Le robot démarre au quai, en (0, 0)
    private int x = 0;
    private int y = 0;

    private int batterie = BATTERIE_MAX;
    private int stockage = 0;

    // Compteurs pour le bilan de la mission
    private int dechetsDeposes = 0;
    private int objetsRelaches = 0;
    private int deplacements = 0;

    /**
     * Déplace le robot d'une case, puis traite l'objet éventuellement présent.
     *
     * @param direction z = haut, s = bas, q = gauche, d = droite
     * @return true si le déplacement a eu lieu, false s'il est impossible
     */
    public boolean deplacer(char direction, Port port) {
        if (batterie == 0) {
            return false;
        }

        int nouveauX = x;
        int nouveauY = y;

        switch (direction) {
            case 'z': nouveauY--; break;
            case 's': nouveauY++; break;
            case 'q': nouveauX--; break;
            case 'd': nouveauX++; break;
            default: return false; // touche inconnue
        }

        // On refuse de sortir du port
        if (nouveauX < 0 || nouveauX >= Port.LARGEUR
                || nouveauY < 0 || nouveauY >= Port.HAUTEUR) {
            return false;
        }

        x = nouveauX;
        y = nouveauY;
        batterie--;
        deplacements++;

        if (estAuQuai()) {
            viderEtRecharger();
        } else {
            trierObjet(port);
        }
        return true;
    }

    /** Tri : un déchet est gardé, un poisson ou une algue est remis à l'eau. */
    private void trierObjet(Port port) {
        TypeObjet objet = port.getObjet(x, y);
        if (objet == null) {
            return;
        }
        if (!objet.estDechet()) {
            objetsRelaches++;
            port.retirerObjet(x, y);
            System.out.println("Relâché à l'arrière : " + objet.getNom());
        } else if (estPlein()) {
            // Plus de place : le déchet reste dans l'eau pour un prochain passage
            System.out.println("Stockage plein, déchet laissé sur place.");
        } else {
            stockage++;
            port.retirerObjet(x, y);
            System.out.println("Déchet ramassé : " + objet.getNom());
        }
    }

    private void viderEtRecharger() {
        dechetsDeposes += stockage;
        System.out.println("Au quai : " + stockage + " déchet(s) déposé(s), batterie rechargée.");
        stockage = 0;
        batterie = BATTERIE_MAX;
    }

    public boolean estAuQuai() {
        return x == 0 && y == 0;
    }

    public boolean estPlein() {
        return stockage == STOCKAGE_MAX;
    }

    /** Le robot est en panne s'il n'a plus de batterie loin du quai. */
    public boolean estEnPanne() {
        return batterie == 0 && !estAuQuai();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getBatterie() {
        return batterie;
    }

    public int getStockage() {
        return stockage;
    }

    public int getDechetsDeposes() {
        return dechetsDeposes;
    }

    public int getObjetsRelaches() {
        return objetsRelaches;
    }

    public int getDeplacements() {
        return deplacements;
    }
}
