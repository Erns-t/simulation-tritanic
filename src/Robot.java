/** Le robot nettoyeur : il se déplace d'une case à la fois dans le port. */
public class Robot {

    // Le robot démarre au quai, en (0, 0)
    private int x = 0;
    private int y = 0;

    /**
     * Déplace le robot d'une case.
     *
     * @param direction z = haut, s = bas, q = gauche, d = droite
     * @return true si le déplacement a eu lieu, false s'il est impossible
     */
    public boolean deplacer(char direction) {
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
        return true;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
