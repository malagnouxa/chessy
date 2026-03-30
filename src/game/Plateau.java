package game;
import java.util.Stack; // pour la pile d'historique de coup

import game.chess.Pion;
import game.chess.Tour;
import game.chess.Roi;

public abstract class Plateau {

    protected Piece[][] plateau;
    protected int hauteur;
    protected int largeur;
    protected Stack<Coup> histo;

    protected Plateau(int hauteur, int largeur){
        this.hauteur = hauteur;
        this.largeur = largeur;
        this.plateau = new Piece[largeur][hauteur];
        this.histo = new Stack<>();
    }

    //getters
    public int getHeight(){
        return hauteur;
    }

    public int getWidth(){
        return largeur;
    }

    // méthode abstraite pour le setup
    public abstract void conditionsInitiales();

    public void ajoute(Piece pi, Position pos){ // public pour les mettre les pieces où on veut dans les tests
        if (estDedans(pos)) {
            plateau[pos.x][pos.y]=pi;
        }
        else{
            System.out.println("Position hors plateau");
        }
    }

    // déplace une piuce sans vérifier les regles de déplacement
    protected void deplace(Position start, Position end) {
        if (estDedans(start) == true && estDedans(end) == true) {
            plateau[end.x][end.y] = plateau[start.x][start.y]; // on copie la piece sur la case d'arrivee
            plateau[start.x][start.y] = null; // puis on supprime cette piece de la case de depart, qui devient vide
        }

    }

    public boolean estDedans(Position pos){
        if ((pos.x >= 0 && pos.x < largeur) && (pos.y >= 0 && pos.y < hauteur)) {
            return true;
        }
        return false;
    }

    public Piece getPiece(Position pos) throws InvalidMoveException{
        if (!estDedans(pos)) {
            throw new InvalidMoveException("Position hos plateau : "+pos);
        } else {
            return plateau[pos.x][pos.y];
        }
    }

    public void annulerDernierCoup() {
        if (!histo.isEmpty()){
            Coup dernierCoup = histo.pop();
            plateau[dernierCoup.depart.x][dernierCoup.depart.y] = dernierCoup.pieceDeplacee; // on remet la piece qui a bougé sur sa case de depart
            plateau[dernierCoup.arrivee.x][dernierCoup.arrivee.y] = dernierCoup.pieceCapturee; // on remet la piece capturée ou null si pas de piece mangée
        }
    }

    public void joue(Position start, Position end, boolean turnNoir) throws InvalidMoveException{

        Piece pieceDepart = getPiece(start); 
       
        if (pieceDepart == null) { // vérifie que la case de départ n'est pas vide et que la position est dans le plateau
          throw new InvalidMoveException("Mouvement impossible, la case de départ est vide");
        }

        if (pieceDepart.estNoir() != turnNoir) { // vérifie que la pièce que le joeur tente de bouger lui appartient bien (noir si c'est au tour des noirs et blanc si c'est au tour des blancs)
          throw new InvalidMoveException("Mouvement impossible, cette pièce appartient à l'aderversaire");
        }

        Piece pieceArrive = getPiece(end);

        if (pieceArrive != null && pieceArrive.estNoir() == turnNoir){ // vérifie que si la case d'arrivé n'est pas vide, la pièce sur la case d'arrivé appartient à l'adversaire
          throw new InvalidMoveException("Mouvement impossible, la pièce sur la case d'arrivée vous appartient");
        }

        if (!pieceDepart.isValidMove(start, end, pieceArrive != null, this)) { // vérifie que la pièce respecte ses règles de déplacements
          throw new InvalidMoveException("Mouvement impossible, la pièce ne peut pas se déplacer de cette manière");
        }

        deplace(start, end); // si tout au dessus est valider on déplace la pice

        if (pieceDepart instanceof Pion) { //  si c'est un pion, on met firstmove à false pour qu'il ne puisse pas se déplacer de 2 cases à nouveau
          Pion pion = (Pion) pieceDepart;
          pion.firstMove = false;
        }

        if (pieceDepart instanceof Roi) { //  pareil pour Roi concernant le roque
          Roi roi = (Roi) pieceDepart;
          roi.firstMove = false;
        }

        if (pieceDepart instanceof Tour) { //  pareil pour Tour
          Tour tour = (Tour) pieceDepart;
          tour.firstMove = false;
        }

        histo.push(new Coup(start, end, pieceDepart, pieceArrive)); // on ajoute ce coup dans l'histo
        
    }

}