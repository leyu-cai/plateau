package Dessine;
import java.io.*;
import java.security.cert.TrustAnchor;
import java.util.Scanner;

public class Plateau{

   static int BLACK = 1;
   static int WHITE = 2;
   static int N = 5;
   static int scoreBlack = 0;
   static int scoreWhite = 0;
   static int[][] board = new int[2*N-1][2*N-1];
   static int[][] gem = new int[2*N-1][2*N-1];
   static boolean[][] revealed = new boolean[2*N-1][2*N-1];
   static boolean[][] visitedTriangle = new boolean[2*N-1][2*N-1];
   static boolean[][] visitedLine = new boolean[2*N-1][2*N-1];
   static boolean[][] visitedStar = new boolean[2*N-1][2*N-1];
   static int[][] dirs = {{-1, 0},{1, 0},{0, -1},{0, 1},{-1, 1},{1, -1}};  //6 voisines d'une case


   public static void drawPlateau(int N, double r) {
    double startX = 200;
    double startY = 20;
    int nbCases;

    for (int i = 0; i < 2*N - 1; i++) {

        if (i < N) {
            nbCases = N + i;
        }
        else {
            nbCases = N + (2*N - 2 - i);
        }

        double offsetX = (N - nbCases) * r;

        for (int j = 0; j < nbCases; j++) {
            double cx = startX + offsetX + j * 2 * r;
            double cy = startY + i * r * Math.sqrt(3);

        Ellipse tour= new Ellipse(cx, cy, r,r);
        Ellipse full=  new Ellipse(cx, cy, r,r);

        if (board[i][j] == BLACK) {
        full.setColor(Color.BLACK);
        tour.draw();
        full.fill();
        } else if (board[i][j] == WHITE) { 
        tour.draw();
        full.setColor(Color.WHITE);
        full.fill();
        } else {
        full.setColor(Color.LIGHT_GRAY);
        full.fill();  
        tour.draw();
        }

        if (revealed[i][j]) {

    if (gem[i][j] == 1) {
        full.setColor(Color.YELLOW);
    }

    if (gem[i][j] == 2) {
        full.setColor(Color.PINK);
    }
}
     }
   } 

   
    
   }

   public static void initBoard() {
    for (int i = 0; i < 2*N-1; i++) {
        for (int j = 0; j < 2*N-1; j++) {
            board[i][j] = 0; 
        }
    }
   }

   public static void initGem() {

    int placed = 0;

    while (placed < 10) {

        int i = (int)(Math.random() * (2*N-1));
        int j = (int)(Math.random() * (2*N-1));

        if (isInside(i,j) && gem[i][j] == 0) {

            gem[i][j] = (Math.random() < 0.7) ? 1 : 2;
            placed++;
        }
    }
 }

   

   public static boolean isInside(int i, int j) {
    int nbCases;
    if (i < N) {
        nbCases = N + i;
    } else {
        nbCases = N + (2*N - 2 - i);
    }

    return j >= 0 && j < nbCases;
  }

   public static boolean choisiColor(int i, int j, boolean noirTurn) {

    if (board[i][j] == 0) {

        if (noirTurn) {
            board[i][j] = BLACK;
        } else {
            board[i][j] = WHITE;
        }

    }

    return noirTurn;
}

public static boolean valid(int i, int j) {
    if (i < 0 || i >= 2*N-1) return false;
    if (j < 0 || j >= 2*N-1) return false;
    return isInside(i, j);
}


public static void reveal(int i, int j, boolean noirTurn) {

    if (!revealed[i][j] && gem[i][j] != 0) {

        revealed[i][j] = true;

        if (noirTurn) {
            scoreBlack += gem[i][j];
        } else {
            scoreWhite += gem[i][j];
        }
    }
}

public static void scanBoard(int player) {

    for (int i = 0; i < 2*N-1; i++) {
        for (int j = 0; j < 2*N-1; j++) {

            if (valid(i,j) && board[i][j] == player) {
                detectFromCell(i, j, player);
            }
        }
    }
}

public static void detectFromCell(int i, int j, int player) {

    if (!visitedTriangle[i][j] && checkTriangle(i, j, player)) {
        visitedTriangle[i][j] = true;
        System.out.println("Triangle détecté en ("+i+","+j+")");
    }

    if (!visitedLine[i][j] && checkLine(i, j, player)) {
        visitedLine[i][j] = true;
        System.out.println("Ligne détectée en ("+i+","+j+")");
    }

    if (!visitedStar[i][j] && checkStar(i, j, player)) {
        visitedStar[i][j] = true;
        System.out.println("Étoile détectée en ("+i+","+j+")");
    }
}

public static boolean checkTriangle(int i, int j, int player) {

    if (!isInside(i, j)) return false;
    if (board[i][j] != player) return false;

    for (int[] d1 : dirs) {
        for (int[] d2 : dirs) {

            int i2 = i + d1[0];
            int j2 = j + d1[1];

            int i3 = i + d2[0];
            int j3 = j + d2[1];

            if (!valid(i2, j2)) continue;
            if (!valid(i3, j3)) continue;

            if (board[i2][j2] == player &&
                board[i3][j3] == player) {

                return true;
            }
        }
    }

    return false;
}

public static boolean checkLine(int i, int j, int player) {

    for (int[] d : dirs) {

        int count = 1;

        for (int k = 1; k < 5; k++) {

            int ni = i + d[0] * k;
            int nj = j + d[1] * k;

            if (!valid(ni,nj)) break;

            if (board[ni][nj] == player) {
                count++;
            } else {
                break;
            }
        }

        if (count == 5) return true;
    }

    return false;
}

public static boolean checkStar(int i, int j, int player) {

    if (board[i][j] != player) return false;

    for (int[] d : dirs) {

        int ni = i + d[0];
        int nj = j + d[1];

        if (!valid(ni,nj)) return false;

        if (board[ni][nj] != player) return false;
    }

    return true;
}
   



   public static void main(String[] args) {
    
    String joueur = "Joueur 1 (Noir)";

    initBoard();
    initGem();

    boolean noirTurn = true;

    while (true) {

    String turn = noirTurn ? "Joueur 1 (Noir)" : "Joueur 2 (Blanc)";
    System.out.println("Tour de " + turn);

    drawPlateau(5, 40);

    Scanner sc = new Scanner(System.in);

    System.out.print("Entrez i: ");
    int i = sc.nextInt() - 1;

    System.out.print("Entrez j: ");
    int j = sc.nextInt() - 1;

    if (!isInside(i, j)) {
        System.out.println("Case invalide !");
        continue;
    }

    if (board[i][j] != 0) {
        System.out.println("Case déjà occupée !");
        continue;
    }

    noirTurn = choisiColor(i, j, noirTurn);

    scanBoard(noirTurn ? BLACK : WHITE);

    reveal(i, j, noirTurn);

    System.out.println("Score Noir: " + scoreBlack);
    System.out.println("Score Blanc: " + scoreWhite);

    noirTurn = !noirTurn;
}
}
    

    


}
