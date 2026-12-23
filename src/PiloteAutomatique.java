/** Choisit tout seul la prochaine direction du robot. */
public class PiloteAutomatique {

    /**
     * Stratégie : aller vers l'objet le plus proche, sauf si le stockage est
     * plein ou si la batterie ne permet plus d'y aller PUIS de rentrer au quai.
     */
    public char choisirDirection(Port port, Robot robot) {
        // Par défaut, la cible est le quai
        int cibleX = 0;
        int cibleY = 0;

        if (!robot.estPlein()) {
            int meilleureDistance = Integer.MAX_VALUE;
            for (int y = 0; y < Port.HAUTEUR; y++) {
                for (int x = 0; x < Port.LARGEUR; x++) {
                    if (port.getObjet(x, y) == null) {
                        continue;
                    }
                    int aller = distance(robot.getX(), robot.getY(), x, y);
                    int retour = distance(x, y, 0, 0);
                    if (aller + retour <= robot.getBatterie() && aller < meilleureDistance) {
                        meilleureDistance = aller;
                        cibleX = x;
                        cibleY = y;
                    }
                }
            }
        }
        return directionVers(robot, cibleX, cibleY);
    }

    /** Nombre de cases à parcourir (pas de déplacement en diagonale). */
    private int distance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    private char directionVers(Robot robot, int cibleX, int cibleY) {
        if (robot.getX() < cibleX) {
            return 'd';
        }
        if (robot.getX() > cibleX) {
            return 'q';
        }
        if (robot.getY() < cibleY) {
            return 's';
        }
        return 'z';
    }
}
