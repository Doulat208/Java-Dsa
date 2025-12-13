import java.util.ArrayList;
import java.util.List;

public class Maze_1 {

    static int countPath(int r, int c){
        if(r == 1 || c == 1){
            return 1;
        }
        return countPath(r-1, c) + countPath(r, c-1);
    }

    static void path(String p, int r, int c){
        if(r == 1 && c == 1){
            System.out.println(p);
            return;
        }
        if( r > 1){
            path(p + 'D', r-1, c);
        }
        if(c > 1){
            path(p + 'R', r, c-1);
        }

    }

    static List<String> pathRet(String p, int r, int c){
        if(r == 1 && c == 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        
        ArrayList<String> list = new ArrayList<>();

        if( r > 1){
            list.addAll(pathRet(p + 'D', r-1, c));
        }
        if(c > 1){
            list.addAll(pathRet(p + 'R', r, c-1));
        }

        return list;


    }
    static List<String> pathRetDiagonal (String p, int r, int c){
        if(r == 1 && c == 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        
        ArrayList<String> list = new ArrayList<>();

        if( r > 1){
            list.addAll(pathRetDiagonal(p + 'D', r-1, c));
        }

        if( r>1 && c>1){
            list.addAll(pathRetDiagonal(p + "T", r-1, c-1));
        }
        if(c > 1){
            list.addAll(pathRetDiagonal(p + 'R', r, c-1));
        }

        return list;

    }


    public static void main(String[] args) {
        System.out.println(countPath(3, 3));
        path("", 3, 3);
        // System.out.println(pathRet("", 4, 4));
        System.out.println(pathRetDiagonal("", 3, 3));
    }
}