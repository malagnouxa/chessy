package game;

public class Position {

    final public int x;
    final public int y;

    // Constructeurs

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Position(Position p, int dx, int dy) {
        this.x = p.x + dx;
        this.y = p.y + dy;
    }

    public Position(String str) {
        char colonneChar = str.charAt(0);
        this.x = colonneChar - 'A';

        String chiffreStr = str.substring(1);
        this.y = Integer.parseInt(chiffreStr) - 1;  // -1 carla ligne 1 de l'échec correspond ) l'index 0
    }

    @Override
    public String toString() {
        // l'inverse de la construction

        char col = (char)('A' + this.x);    // 0 devient 'A', 1 devient 'B' etc
        int lig = this.y + 1;               // 0 devient 1, 1 devient 2 etc

        return "" + col + lig;              // le "" transforme tout ce à quoi on l'additionne en string
    }
}
