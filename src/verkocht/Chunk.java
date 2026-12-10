public class Chunk {
    final int Chunksize = 16;
    Tile[][] Tiles;
    int ChunkX; 
    int ChunkY;
    
    public Chunk(int x, int y) {
        ChunkX = x;
        ChunkY = y;
    }
}
