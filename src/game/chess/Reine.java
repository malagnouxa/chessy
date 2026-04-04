package game.chess;

import game.InvalidMoveException;
import game.Piece;
import game.Plateau;
import game.Position;
import java.util.ArrayList;
import java.util.List;

public class Reine extends Piece {

    public Reine(boolean estNoir) {
        super(estNoir, "Reine");
    }

    @Override
    public boolean isValidMove(Position start, Position end, boolean isCapture, Plateau board) {

        int dx = Math.abs(end.x - start.x);
        int dy = Math.abs(end.y - start.y);

        if ((dx != 0 && dy != 0 && dx != dy) || dx == 0 && dy == 0) { // vérifie qu'elle se déplace soit en ligne ou colonne ou en diagonale
          return false;
        }

        int sensX = Integer.signum(end.x - start.x); // sens de déplacement (vers droit/gauche)
        int sensY = Integer.signum(end.y - start.y); // sens de déplacement (vers haut/bas)

        int max = Math.max(dx, dy);


        for (int i = 1; i < max; i++){ // parcour chaque case de la case de départ + 1 à la case d'arrivé - 1

          int x = start.x + (i * sensX);
          int y = start.y + (i * sensY);

          Position nowPos = new Position(x, y);

          try{
            if (board.getPiece(nowPos) != null) { // vérifie que chaque case qu'elle est vide
              return false;
              }
          }
          catch (InvalidMoveException e){ // en cas d'erreur de math ou de calcul, s'assure que ça plante pas si jamais on sort du plateau
            return false;
          }
        }


        return true;

    }

    /**
     * Calcule toutes les positions valides que la reine peut atteindre
     * @require board!=null
     * @require start != null
     * @require board.estDedans(start) == true
     * @require board.getPiece(start) == this
     * @ensure return !=null
     * @ensure Tous les éléments de la liste retournée vérifient isValidMove(start,pos,board)==true
     * Axiomes :
     * La reine se déplace dans les axes horizontaux, verticaux et diagonaux.
     * Aucune pièce ne doit bloquer la trajectoire entre start et la position d'arrivée exclue
     * la case d'arrivée est soit vide soit occupée par une pièce adverse
     */
    public List<Position> getValidMoves(Position start, Plateau board){
      List<Position> moves = new ArrayList<>();
      // les 8 directions de la reine
      int[][] directions = {{1,0},{-1,0},{0,1},{0,-1},{1,1},{1,-1},{-1,-1},{-1,1}};

      for (int i=0 ; i<8 ; i++){
        int dx = directions[i][0];
        int dy = directions[i][1];
        int x = start.x + dx;
        int y = start.y  + dy;
        Position current = new Position(x,y);

        while (board.estDedans(current)){
          try{
            Piece p = board.getPiece(current);
            if (p==null){
              moves.add(current); // case vide -> on peut s'y arrêter et continuer
            } else {
              if (p.estNoir != this.estNoir){
                moves.add(current); // capture possible mais cette fois on s'arrete
              }
              break; // une piece bloque le chemin
            }
          } catch (InvalidMoveException e){
            break;
          }
          x+=dx;
          y+=dy;
          current = new Position(x,y);
        }
      }
      return moves;
    }
}