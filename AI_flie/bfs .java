import java.util.*;

public class TowerOfHanoi_BFS {

    static class State {
        String[] pegs;          // example: ["321", "", ""]
        List<String> moves;     // move history

        State(String[] pegs, List<String> moves) {
            this.pegs = pegs.clone();
            this.moves = new ArrayList<>(moves);
        }
    }

    static boolean isGoal(State s) {
        return s.pegs[0].isEmpty() && s.pegs[1].isEmpty() && s.pegs[2].equals("321");
    }

    public static void main(String[] args) {

        Queue<State> queue = new LinkedList<>();

        // Initial State: all disks on peg A
        State start = new State(new String[]{"321", "", ""}, new ArrayList<>());
        queue.add(start);

        char[] names = {'A', 'B', 'C'};

        System.out.println("BFS Solution (Tower of Hanoi 3 Disks):");

        while (!queue.isEmpty()) {
            State current = queue.poll();

            if (isGoal(current)) {
                for (String move : current.moves)
                    System.out.println(move);
                return;
            }

            // Try all valid moves
            for (int from = 0; from < 3; from++) {
                if (current.pegs[from].isEmpty()) continue;

                char disk = current.pegs[from].charAt(current.pegs[from].length() - 1);

                for (int to = 0; to < 3; to++) {
                    if (to == from) continue;

                    // Valid move: to peg empty OR top disk is bigger
                    if (current.pegs[to].isEmpty() ||
                            current.pegs[to].charAt(current.pegs[to].length() - 1) > disk) {

                        String[] newPegs = current.pegs.clone();

                        // Remove disk from source
                        newPegs[from] = newPegs[from].substring(0, newPegs[from].length() - 1);

                        // Add disk to destination
                        newPegs[to] = newPegs[to] + disk;

                        List<String> newMoves = new ArrayList<>(current.moves);
                        newMoves.add("Move disk " + disk + " from " + names[from] + " to " + names[to]);

                        queue.add(new State(newPegs, newMoves));
                    }
                }
            }
        }
    }
}
