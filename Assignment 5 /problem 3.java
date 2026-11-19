import java.util.Scanner;


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[][] grid = new char[3][4];

        System.out.println("enter 3 w0rds 4 letters each");
        for (int i = 0; i < 3; i++) {
            String word = input.next();
            for (int j = 0; j < 4; j++) {
                grid[i][j] = word.charAt(j);
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("columns ");
        for (int j = 0; j < 4; j++) {
            String colWord = "";
            for (int i = 0; i < 3; i++) {
                colWord = colWord.concat(String.valueOf(grid[i][j]));
            }
            System.out.print(colWord + " ");
        }
        System.out.println();

        int vowels = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                if ("aeiou".indexOf(grid[i][j]) != -1) { //no idea what this means
                    vowels++;
                }
            }
        }
        System.out.println("vowels " + vowels);

       
    }
