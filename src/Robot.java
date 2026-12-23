/** Le robot nettoyeur : il se déplace, ramasse les déchets et relâche le vivant. */
public class Robot {

    // Le robot démarre au quai, en (0, 0)
    private int x = 0;
    private int y = 0;

    private int dechetsRamasses = 0;
    private int objetsRelaches = 0;

    /**
     * Déplace le robot d'une case, puis traite l'objet éventuellement présent.
     *
     * @param direction z = haut, s = bas, q = gauche, d = droite
     * @return true si le déplacement a eu lieu, false s'il est impossible
     */
    public boolean deplacer(char direction, Port port) {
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
        trierObjet(port);
        return true;
    }

    /** Tri : un déchet est gardé, un poisson ou une algue est remis à l'eau. */
    private void trierObjet(Port port) {
        TypeObjet objet = port.getObjet(x, y);
        if (objet == null) {
            return;
        }
        if (objet.estDechet()) {
            dechetsRamasses++;
            System.out.println("Déchet ramassé : " + objet.getNom());
        } else {
            objetsRelaches++;
            System.out.println("Relâché à l'arrière : " + objet.getNom());
        }
        // Dans les deux cas l'objet est traité et quitte la grille
        port.retirerObjet(x, y);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getDechetsRamasses() {
        return dechetsRamasses;
    }

    public int getObjetsRelaches() {
        return objetsRelaches;
    }
}
