import java.util.*;

class Solution {
    
    private static final int COUNT = 8;
    private static final char[] FRIENDS = {'A', 'C', 'F', 'J', 'M', 'N', 'R', 'T'};
    
    private static final int[] position = new int[COUNT];
    private static final Map<Integer, List<Cond>> condList = new HashMap<>();
    
    public int solution(int n, String[] data) {
        for (int i = 0; i < 8; i++) {
            condList.put(i, new ArrayList<>());
        }
        
        for (String dat : data) {
            int friend1 = getIndex(dat.charAt(0));
            int friend2 = getIndex(dat.charAt(2));
            char type = dat.charAt(3);
            int dist = dat.charAt(4) - '0';
            condList.get(friend1).add(new Cond(friend2, dist, type));
            condList.get(friend2).add(new Cond(friend1, dist, type));
        }
        
        Arrays.fill(position, -1);
        
        int answer = comb(0);
        return answer;
    }
    
    private int comb(int curr) {
        if (curr == COUNT) {
            return 1;
        }
        
        int total = 0;
        
        for (int i = 0; i < COUNT; i++) {
            if (position[i] != -1) {
                continue;
            }
            
            if (checkCond(i, curr)) {
                position[i] = curr;
                total += comb(curr + 1);
                position[i] = -1;
            }
        }
       
        return total;
    }
    
    private int getIndex(char friend) {
        for (int i = 0; i < COUNT; i++) {
            if (FRIENDS[i] == friend) {
                return i;
            }
        }
        return -1;
    }
    
    private boolean checkCond(int friend, int pos) {
        for (Cond cond : condList.get(friend)) {
            if (position[cond.target] == -1) {
                continue;
            }
            
            int targetPos = position[cond.target];
            
            if (cond.type == '=' && dist(pos, targetPos) != cond.dist) {
                return false;
            }
            
            if (cond.type == '<' && dist(pos, targetPos) >= cond.dist) {
                return false;
            }
            
            if (cond.type == '>' && dist(pos, targetPos) <= cond.dist) {
                return false;
            }
        }
        
        return true;
    }
    
    private int dist(int p1, int p2) {
        return Math.abs(p1 - p2) - 1;
    }
    
    private class Cond {
        private int target;
        private int dist;
        private char type;
        
        public Cond(int target, int dist, char type) {
            this.target = target;
            this.dist = dist;
            this.type = type;
        }
    }
}