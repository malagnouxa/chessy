package game;
import java.util.Stack; // pour la pile d'historique de coup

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
        if ((pos.x >= 0 && pos.x <= largeur) && (pos.y >= 0 && pos.y <= hauteur)) {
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
        //TODO : logique des échecs ici
    }

}