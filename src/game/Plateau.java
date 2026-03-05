package game;

public abstract class Plateau {

    protected Piece[][] plateau;
    protected int hauteur;
    protected int largeur;

    protected Plateau(int hauteur, int largeur){
        this.hauteur = hauteur;
        this.largeur = largeur;
        this.plateau = new Piece[largeur][hauteur];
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

    protected void ajoute(Piece pi, Position pos) {
        if (estDedans(pos) == true) {
            plateau[pos.x][pos.y] = pi;
        }
    }

    protected void deplace(Position start, Position end) {

    }

    public boolean estDedans(Position pos) {
        if ((pos.x >= 0 && pos.x <= largeur && pos.y >= 0 && pos.y <= hauteur) == true) {
            return true;
        }
        return false;
    }

    public Piece getPiece(Position pos) throws InvalidMoveException{
        return null;
    }

    public void joue(Position start, Position end, boolean turnNoir) throws InvalidMoveException{

    }

}