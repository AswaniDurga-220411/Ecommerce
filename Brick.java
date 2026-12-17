import java.util.*;

public class Brick {

    static int n;
    static int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

 
        n = sc.nextInt();
        sc.nextLine();

        char[][] grid = new char[n][];

        int startRow = -1, startCol = -1;
        int destRow = -1, destCol = -1;

 
        for (int i = 0; i < n; i++) {

            String input = sc.nextLine().trim();

            StringBuilder row = new StringBuilder();

            int j = 0;

            while (j < input.length()) {

         
                int count = 0;

                while (j < input.length()
                        && Character.isDigit(input.charAt(j))) {

                    count = count * 10 + (input.charAt(j) - '0');
                    j++;
                }

           
                char brick = input.charAt(j);
                j++;

            
                for (int k = 0; k < count; k++) {
                    row.append(brick);
                }
            }

            grid[i] = row.toString().toCharArray();

        
            for (int col = 0; col < grid[i].length; col++) {

                if (grid[i][col] == 'S') {
                    startRow = i;
                    startCol = col;
                }

                if (grid[i][col] == 'D') {
                    destRow = i;
                    destCol = col;
                }
            }
        }

       
        int[][] distance = new int[n][];

        for (int i = 0; i < n; i++) {
            distance[i] = new int[grid[i].length];

            Arrays.fill(distance[i], Integer.MAX_VALUE);
        }

        
        Deque<int[]> deque = new ArrayDeque<>();

        distance[startRow][startCol] = 0;

        deque.addFirst(new int[]{startRow, startCol});

        while (!deque.isEmpty()) {

            int[] current = deque.removeFirst();

            int row = current[0];
            int col = current[1];

     
            if (row == destRow && col == destCol) {
                break;
            }

     
            for (int[] direction : directions) {

                int newRow = row + direction[0];
                int newCol = col + direction[1];

                if (newRow < 0 || newRow >= n
                        || newCol < 0
                        || newCol >= grid[newRow].length) {
                    continue;
                }

                if (grid[newRow][newCol] == 'R') {
                    continue;
                }
                int cost = 0;

                if (grid[newRow][newCol] == 'G') {
                    cost = 1;
                }

                int newDistance =
                    distance[row][col] + cost;

                // Found a cheaper path
                if (newDistance < distance[newRow][newCol]) {

                    distance[newRow][newCol] = newDistance;

                    if (cost == 0) {
                        deque.addFirst(
                            new int[]{newRow, newCol}
                        );

                    } else {
                             new int[]{newRow, newCol}
                        );
                    }
                }
            }
        }

        System.out.println(distance[destRow][destCol]);

        sc.close();
    }
}