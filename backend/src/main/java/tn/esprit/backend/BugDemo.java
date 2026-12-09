package tn.esprit.backend;

public class BugDemo {

    // Bug 1 : NullPointerException potentiel
    public int longueur(String texte) {
        if (texte == null) {
            System.out.println("texte est null");
        }
        return texte.length();
    }

    // Bug 2 : comparaison d'une valeur avec elle-meme (toujours vrai)
    public boolean estEgal(int valeur) {
        return valeur == valeur;
    }
}
