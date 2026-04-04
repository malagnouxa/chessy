package game;
import java.util.Stack; // pour la pile d'historique de coup
import java.io.FileWriter;
import java.io.PrintWriter; // tout ça pour la sauvegarde et la lecture de sauvegarde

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

    // Méthode qui a pour but de trouver la position du Roi blanc ou noir (pour l'échec qui suit)
    public Position getPosRoi(boolean isNoir) {
        for (int i = 0; i < largeur; i++) { // parcour tout l'échéquier
          for (int y = 0; y < hauteur; y++) {
            Piece piece = plateau[i][y];
            if (piece != null) { // check que la case est occupé
              if (piece instanceof Roi && piece.estNoir == isNoir) { // vérifie que c'est un Roi de la bonne couleur
                return new Position(i, y);
              }
            }
          }
        }
        return null; // au cas ou il trouve rien meme si c'est pas censé arrivé
    }

    // Méthode Pour l'échec
    public boolean Echec(boolean coulNoir) {
      Position posRoi = getPosRoi(coulNoir);
      for (int i = 0; i < largeur; i++) { // parcour tout l'échéquier
          for (int y = 0; y < hauteur; y++) {
            Piece piece = plateau[i][y];
            if (piece != null && piece.estNoir != coulNoir){ // si la case est occupé et que c'est une piece enemie
              Position piecePos = new Position(i, y);
              if (piece.isValidMove(piecePos, posRoi, true, this)) { // est ce que la pièce peux se déplacer jusqu'au Roi pour le manger ?
                return true;
              }
            }
          }
        }
      return false;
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

        if (pieceDepart.estNoir != turnNoir) { // vérifie que la pièce que le joeur tente de bouger lui appartient bien (noir si c'est au tour des noirs et blanc si c'est au tour des blancs)
          throw new InvalidMoveException("Mouvement impossible, cette pièce appartient à l'aderversaire");
        }

        Piece pieceArrive = getPiece(end);

        if (pieceArrive != null && pieceArrive.estNoir == turnNoir){ // vérifie que si la case d'arrivé n'est pas vide, la pièce sur la case d'arrivé appartient à l'adversaire
          throw new InvalidMoveException("Mouvement impossible, la pièce sur la case d'arrivée vous appartient");
        }

        if (!pieceDepart.isValidMove(start, end, pieceArrive != null, this)) { // vérifie que la pièce respecte ses règles de déplacements
          throw new InvalidMoveException("Mouvement impossible, la pièce ne peut pas se déplacer de cette manière");
        }

        deplace(start, end); // si tout au dessus est valider on déplace la piece
        histo.push(new Coup(start, end, pieceDepart, pieceArrive)); // on ajoute ce coup dans l'histo

        // téléportation de la Tour en cas de Roque :
        boolean roque = false; // sert pour savoir si un roque a été fait ou pas
        if (pieceDepart instanceof Roi && Math.abs(end.x - start.x) == 2) { // si la pièce est un Roi et que son mouvement indique un Roque
          int tourXdep = (end.x > start.x) ? 7 : 0; // on prend le x de départ de la tour en fonction de si c'est un grand ou petit roque
          int tourXarr = (end.x > start.x) ? 5 : 3; // on prend le x d'arrivé de la tour en fonction de si c'est un grand ou petit roque

          Position Tourpos = new Position(tourXdep, start.y); // on creer la pose de départ de la tour
          Piece pieceTour = getPiece(Tourpos); // on récup la piece (la tour) pour pourvoir l'enregistrer dans l'historique

          deplace(Tourpos, new Position(tourXarr, start.y)); // et on téléporte manuellement la tour à sa nouvelle position
          histo.push(new Coup(Tourpos, new Position(tourXarr, start.y), pieceTour, null)); // on enregistre ce coup
          roque = true;
        }

        if (Echec(turnNoir)) { // si le Roi du joeur est soit toujours en échec soit le devient après ce coup
          if (roque) { // si un roque à été fait, on doit annuler 2 fois car 2 coups (2 deplace) ont été fait
            annulerDernierCoup();
          }
          annulerDernierCoup(); // on annule son coup
          throw new InvalidMoveException("Mouvement impossible, votre Roi est en échec !");
        }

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
    }

    // on sauve l'historique de coup dans un fichier txt
    public void sauvegardePartie(String nomFichier){
      try{
        PrintWriter writer = new PrintWriter(new FileWriter(nomFichier));
        for (Coup c:histo){
          writer.println(c.depart.toString() + "," + c.arrivee.toString()); // format csv avec virgule entre les 2
        }
        writer.close();
        System.out.println("Partie sauvergardée dans "+ nomFichier+ ".");
      } catch (Exception e){
        System.out.println(e.getMessage());
      }
    }
}