package tn.esprit.backend;

public class BugDemo {

    public int longueur(String texte) {
        if (texte == null) {
            System.out.println("texte est null");
        }
        return texte.length();
    }
}
