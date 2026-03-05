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

    public int getHeight(){
        return hauteur;
    }

    public int getWidth(){
        return largeur;
    }

    public abstract void conditionsInitiales();

    protected void ajoute(Piece pi, Position pos) {

    }

    protected void deplace(Position start, Position end) {

    }

    public boolean estDedans(Position pos) {
        return true;
    }

    public Piece getPiece(Position pos) throws InvalidMoveException{
        return null;
    }

    public void joue(Position start, Position end, boolean turnNoir) throws InvalidMoveException{

    }

}