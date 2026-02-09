package game;

public abstract class Piece {

    final private String nom;
    final private boolean estNoir;  // ture = noir et false = blanc

    // Constructeur
    public Piece(boolean estNoir, String nom) {
        this.estNoir = estNoir;
        this.nom = nom;
    }

    // méthode abstraite
    // sorte de "contrat" où toutes les filles (les différentes pi_ces) doivent implémenter cette méthode
    // la classe Piece ne sait pas comment bouger, mais les Pions, Tours etc savent
    public abstract boolean isValidMove(Position start, Position end, boolean isCapture, Plateau board);

    // getters
    public String getNom() { return nom; }
    public boolean estNoir() { return estNoir;}

    @Override
    public String toString() {
        String res = nom.substring(0, 2);   // on prend les 2 première lettres du nom (ex : tour -> to ; pion -> pi etc)
        if (estNoir) {
            return res.substring(0, 1).toUpperCase() + res.substring(1).toLowerCase();
        } else {
            return res.toLowerCase();
        }
    }
}
