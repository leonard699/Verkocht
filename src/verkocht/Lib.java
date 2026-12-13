package verkocht;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import java.lang.Math;
import java.util.Arrays;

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
        Tile[][] Map = Verkocht.Map;
        long start = System.nanoTime();
        ArrayList<Tile> openList = new ArrayList<>();
        ArrayList<Tile> closedList = new ArrayList<>();
        startingTile.f = Integer.MAX_VALUE;
        openList.add(startingTile);
        ArrayList<Tile> path = new ArrayList<>();

        while (!openList.isEmpty()) {
            Tile q = openList.getFirst();

            //find the node with the least f on the open list, call it "q"
            for (Tile t : openList) {
                if (t.f < q.f) {
                    q = t;
                }
            }

            openList.remove(q); // pop q off the open list

            //generate q's 8 successors

            for (int x = q.x - 1; x <= q.x + 1; x++) {
                for (int y = q.y - 1; y <= q.y + 1; y++) {
                    if (x == q.x && y == q.y) { continue; } // if the coordinates are the same as q, skip
                    if (x >= Map[0].length || x < 0 || y < 0 || y >= Map[1].length) { continue; } //check if the coordinates are out of bounds
                    Tile successor = Map[x][y]; // get the successor
                    if (!closedList.contains(successor)) {
                        successor.parent = q;
                    }//set their parents to q

                    // if the successor is the goal, return it
                    if (successor.x == goalTile.x && successor.y == goalTile.y) {
                        path.add(successor);
                        path.add(goalTile);
                        System.out.println("path: " + Arrays.toString(path.toArray()));
                        System.out.println("Finished in " + ((System.nanoTime() - start) / 1000) + " ms");
                        return successor;
                    }
                    successor.g = ((Math.abs(q.x - successor.x) + Math.abs(q.y - successor.y)) > 2) ? q.g + (Math.abs(q.x - successor.x) + Math.abs(q.y - successor.y)) / 2 : q.g + Math.abs(q.x - successor.x) + Math.abs(q.y - successor.y);
                    successor.h = Math.abs(successor.x - goalTile.x) + Math.abs(successor.y - goalTile.y);
                    successor.f = successor.g + successor.h;

                    // if a node with the same position as successor is in the OPEN list which has a lower f than successor, skip this successor
                    boolean skip = false;

                    if (!openList.isEmpty()) {
                        for (Tile t : openList) {
                            if (!(t.x == successor.x && t.y == successor.y)) {
                                continue;
                            }
                            if (t.f < successor.f) {
                                skip = true;
                            }
                        }
                    }

                    if (!closedList.isEmpty()) {
                        for (Tile t : closedList) {
                            if (!(t.x == successor.x && t.y == successor.y)) {
                                continue;
                            }
                            if (t.f < successor.f) {
                                skip = true;
                            }
                        }
                    }
                    if (skip) {
                        continue;
                    }
                    openList.add(successor);
                }
            }

            closedList.add(q);
        }

        System.out.println("Couldn't find path \nclosed List:" + Arrays.toString(closedList.toArray()) + "\nopenList: " + Arrays.toString(openList.toArray()));
        System.out.println("Finished in " + ((System.nanoTime() - start) / 1000) + " ms");
        return null;
    }

    public static Tile findPath(Tile startingTile, Tile goalTile, Tile[][] Map) {
        long start = System.nanoTime();
        ArrayList<Tile> openList = new ArrayList<>();
        ArrayList<Tile> closedList = new ArrayList<>();
        startingTile.f = Integer.MAX_VALUE;
        openList.add(startingTile);
        ArrayList<Tile> path = new ArrayList<>();

        while (!openList.isEmpty()) {
            Tile q = openList.getFirst();

            //find the node with the least f on the open list, call it "q"
            for (Tile t : openList) {
                if (t.f < q.f) {
                    q = t;
                }
            }

            openList.remove(q); // pop q off the open list

            //generate q's 8 successors

            for (int x = q.x - 1; x <= q.x + 1; x++) {
                for (int y = q.y - 1; y <= q.y + 1; y++) {
                    if (x == q.x && y == q.y) { continue; } // if the coordinates are the same as q, skip
                    if (x >= Map[0].length || x < 0 || y < 0 || y >= Map[1].length) { continue; } //check if the coordinates are out of bounds
                    Tile successor = Map[x][y]; // get the successor
                    if (!closedList.contains(successor)) {
                        successor.parent = q;
                    }//set their parents to q

                    // if the successor is the goal, return it
                    if (successor.x == goalTile.x && successor.y == goalTile.y) {
                        path.add(successor);
                        path.add(goalTile);
                        System.out.println("path: " + Arrays.toString(path.toArray()));
                        System.out.println("Finished in " + ((System.nanoTime() - start) / 1000) + " ms");
                        return successor;
                    }
                    successor.g = ((Math.abs(q.x - successor.x) + Math.abs(q.y - successor.y)) > 2) ? q.g + (Math.abs(q.x - successor.x) + Math.abs(q.y - successor.y)) / 2 : q.g + Math.abs(q.x - successor.x) + Math.abs(q.y - successor.y);
                    successor.h = Math.abs(successor.x - goalTile.x) + Math.abs(successor.y - goalTile.y);
                    successor.f = successor.g + successor.h;

                    // if a node with the same position as successor is in the OPEN list which has a lower f than successor, skip this successor
                    boolean skip = false;

                    if (!openList.isEmpty()) {
                        for (Tile t : openList) {
                            if (!(t.x == successor.x && t.y == successor.y)) {
                                continue;
                            }
                            if (t.f < successor.f) {
                                skip = true;
                            }
                        }
                    }

                    if (!closedList.isEmpty()) {
                        for (Tile t : closedList) {
                            if (!(t.x == successor.x && t.y == successor.y)) {
                                continue;
                            }
                            if (t.f < successor.f) {
                                skip = true;
                            }
                        }
                    }
                    if (skip) {
                        continue;
                    }
                    openList.add(successor);
                }
            }

            closedList.add(q);
        }

        System.out.println("Couldn't find path \nclosed List:" + Arrays.toString(closedList.toArray()) + "\nopenList: " + Arrays.toString(openList.toArray()));
        System.out.println("Finished in " + ((System.nanoTime() - start) / 1000) + " ms");
        return null;
    }
}