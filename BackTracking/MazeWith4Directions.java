import java.util.ArrayList;
import java.util.List;

public class MazeWith4Directions {

    static ArrayList<String> allPaths(String p,boolean maze[][], int r, int c){
        if(r == maze.length-1 && c == maze[0].length - 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        
        ArrayList<String> list = new ArrayList<>();

        // If this box already visited in this recursive path then stop here
        if(!maze[r][c]){
            return list;
        }

        // Here w emake it as visited for current recursive path
        maze[r][c] = false;

        if(r < maze.length-1 ){
            list.addAll(allPaths(p + 'D', maze, r+1, c));
        }

        if(c < maze[0].length-1){
            list.addAll(allPaths(p + 'R', maze, r, c+1));
        }

        if(r > 0){
            list.addAll(allPaths(p + 'U', maze, r-1, c));
        }

        if(c > 0){
            list.addAll(allPaths(p + 'L', maze, r, c-1));
        }


        // Here the function will be over for this recursive call
        // and before going back we undo the changes and make it as true so that it will not affect other recursive path callls
        maze[r][c] = true;

        return list; 

    }


    static void allPathPrint(String p, boolean[][] maze, int r, int c,int[][] path, int step){
        if(r == maze.length-1 && c == maze[0].length-1){
            path[r][c] = step;
            System.out.println(p);
            for(int i=0; i < path.length; i++){
                for(int j =0; j < path[0].length; j++){
                    System.out.print(path[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println("------------");
            return;
        }

        if(!maze[r][c]){
            return;
        }

        maze[r][c] = false;

        path[r][c] = step;

        if(c < maze[0].length-1){
            allPathPrint(p + 'R', maze, r, c+1,path, step+1);
        }

        if(r < maze.length-1){
            allPathPrint(p + 'D', maze, r+1, c, path, step+1);
        }

        if(r > 0){
            allPathPrint(p + 'U', maze, r-1, c, path, step+1);
        }

        if(c > 0){
            allPathPrint(p + 'L', maze, r, c-1, path, step+1);
        }

        maze[r][c] = true;
        path[r][c] = 0;
    }

    public static void main(String[] args) {
        boolean[][] board = {
            {true, true, true},
            {true, true, true},
            {true, true, true},
            {true, true, true}
        };
        int[][] path = new int[board.length][board[0].length];
        // System.out.println(allPaths("", board, 0, 0));
        allPathPrint("", board, 0, 0, path, 1);
    }
}
