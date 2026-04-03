package game.chess;

import game.InvalidMoveException;
import game.Piece;
import game.Plateau;
import game.Position;

public class Roi extends Piece {

    public boolean firstMove = true; // vérif pour roque, à voir plus tard

    public Roi(boolean estNoir) {
        super(estNoir, "Roi");
    }

    @Override
    public boolean isValidMove(Position start, Position end, boolean isCapture, Plateau board) {
        
      int dx = Math.abs(end.x - start.x);
      int dy = Math.abs(end.y - start.y);

      if (dx == 2 && dy == 0){ // si le joueur esaaye de faire un mouvement qui s'apparente au roque

        if (!this.firstMove){ // on vérifie que c'est bien la première fois que le roi bouge
          return false;
        }

        int tourX;

        if (start.x > end.x){ // permet de savoir si on fait un grand roque ou petit roque
          tourX = 0; // si grand roque
        }
        else {
          tourX = 7; // si petit roque
        }

        try{ // necessaire à cause de board.getPiece(Tourpos);
        Position Tourpos = new Position(tourX, start.y);
        Piece pieceTour = board.getPiece(Tourpos);

        if (pieceTour == null || !(pieceTour instanceof Tour)) { // vérifie que la case contient bien une tour
          return false; // on annule le roque
        }
        
        Tour Vtour = (Tour) pieceTour; // casting pour acceder aux attributs specifiques de la classe Tour
        if (!Vtour.firstMove) { // s'assure que c'est le premier tour de la Tour aussi
          return false;
        }

        int dir;
        if (tourX > start.x){ // détermine la direction dans laquelle on vas vérifier que le chemin entre le Roi et le Tour est vide
          dir = 1;
        }
        else {
          dir = -1;
        }

        for (int i = start.x + dir; i != tourX; i += dir){
          if (board.getPiece(new Position(i, start.y)) != null){ // vérifie que chaque case entre le roi et la tour est vide
            return false;
          }
        }

        return true; // si tout au dessus est validé on autorise le roque

        }
        catch (InvalidMoveException e) {
          return false; // roque annulé si la case existe pas
        }

      }

      if (dx > 1 || dy > 1 || (dx == 0 && dy == 0)) { // vérifie que le roi ne déplace pas de plus d'une case
        return false;
      }

      return true;
    }
}