/** Les objets flottants que le robot peut rencontrer. */
public enum TypeObjet {

    BOUTEILLE("bouteille plastique", true),
    SAC("sac plastique", true),
    EMBALLAGE("emballage", true),
    POISSON("poisson", false),
    ALGUE("algue", false);

    private final String nom;
    private final boolean dechet; // false = à remettre à l'eau

    TypeObjet(String nom, boolean dechet) {
        this.nom = nom;
        this.dechet = dechet;
    }

    public String getNom() {
        return nom;
    }

    public boolean estDechet() {
        return dechet;
    }
}
