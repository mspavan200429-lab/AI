import java.util.*;

public class TowerOfHanoi_DFS {

    static void dfs(int n, char from, char to, char aux, List<String> moves) {
        if (n == 0) return;
        dfs(n - 1, from, aux, to, moves);
        moves.add("Move disk " + n + " from " + from + " to " + to);
        dfs(n - 1, aux, to, from, moves);
    }

    public static void main(String[] args) {
        int n = 3;
        List<String> moves = new ArrayList<>();

        dfs(n, 'A', 'C', 'B', moves);

        System.out.println("DFS Solution (Tower of Hanoi 3 Disks):");
        for (String move : moves) {
            System.out.println(move);
        }
    }
}
