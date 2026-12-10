package verkocht;

public class Tile {
    int x;
    int y;
    Tile parent;
    boolean isfilled;
    Structure struct;
    Chunk parentChunk;
    public int f, g, h;

    public Tile(int x, y) {
        this.x = x;
        this.y = y;
    }

    public void placeStructure(Structure building) {
        struct = building;
        isfilled = true;
    }

    public void removeStructure() {
        struct = null;
        isfilled = true;
    }

    public int[] getLocation() {
        return new int[] {x, y};
    }
}
