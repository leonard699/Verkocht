package verkocht;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;

public class Lib {
    private static BufferedImage placeholderImage = null;

    public static void init() {
        loadImage(new File("Assets/placeholder.png"));
    }

    public static BufferedImage loadImage(File Filepath) {
        try {
            return ImageIO.read(Filepath);
        } catch (IOException e) {
            System.out.println(e);
        }

        if (placeholderImage != null) {
            return placeholderImage;
        }
        return null;
    }

    public static BufferedImage loadImage(String path) {
        return loadImage(new File(path));
    }


    //A* Pathfinding
    public static Tile findPath(Tile startingTile, Tile goalTile) {
        ArrayList<Tile> openList = new ArrayList<>();
        ArrayList<Tile> closedList = new ArrayList<>();
        startingTile.f = 1;
        openList.add(startingTile);

        while (!openList.isEmpty()) {
            Tile q; //the node with the least f on the open list, call it "q"
            
            //find the node with the least f on the open list, call it "q"
            for (Tile t : openList) {
                if (t.f < q.f) {
                    q = t;
                }
            }

            openList.remove(q); // pop q off the open list

            //generate q's 8 successors
            for (int x = q.x - 1; i < q.x + 1; x++) {
                for (int y = q.y - 1; y < q.y + 1; y++) {
                    if (x == q.x && y == q.y) { continue; } // if the coordinates are the same as q, skip
                    if (x > Verkocht.Map[0].length || x < 0 || y < 0 || y > Verkocht.Map[1].length) { continue; } //check if the coordinates are out of bounds
                    Tile successor = Verkocht.Map[x][y]; // get the successor
                    successor.parent = q; //set their parents to q
                    
                    if (successor.getLocation() == goalTile.getLocation()) { return successor; } // if the successor is the goal, return it
                    successor.g = q.g + abs((q.x - successor.x) + (q.y - successor.y));
                    successor.h = abs(successor.x - goalTile.x) + abs(successor.y - goalTile.y);
                    successor.f = successor.g + successor.h;
                    
                    // if a node with the same position as successor is in the OPEN list which has a lower f than successor, skip this successor
                    for (Tile t : openList) {
                        if (!(t.x == successor.x && t.y == successor.y)) { continue; }
                        if (t.f < successor.f) {
                            continue;
                        }
                    }

                    for (Tile t : closedList) {
                        if (!(t.x == successor.x && t.y == successor.y)) { continue; }
                        if (t.f < successor.f) {
                            continue;
                        }
                    }
                    openList.add(successor);
                }
            }

            closedList.add(q)
        }
    }
}