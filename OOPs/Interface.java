import java.util.*;
public class Interface {
    public static void main(String args[]){

    }
}

interface ChessPlayer{
    void moves();//ye mere pass by default public bhi h aur abstract bhi hai
}

class Queen implements ChessPlayer{
    public void moves(){
        System.out.println("up,down,left,right,diagonal(in all 4 dirxns)");
    }
}

class Rook implements ChessPlayer{
    public void moves(){
        System.out.println("up down left right");
    }
}
