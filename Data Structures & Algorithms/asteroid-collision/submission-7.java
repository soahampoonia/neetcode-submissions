class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();
        
            for (int a : asteroids) {
            
                boolean alive = true;

                while (alive && !stack.isEmpty() && stack.peek() > 0 && a < 0) {
                
                    if (Math.abs(a) > Math.abs(stack.peek())) {
                        stack.pop();
                    } else if (Math.abs(a) == Math.abs(stack.peek())) {
                        stack.pop();
                        alive = false;
                    } else {
                        alive = false;
                    }
                }
                if (alive) stack.push(a);
            }
        
        int[] arr = new int[stack.size()];
        int i = 0;
        while (!stack.isEmpty()) {
            arr[stack.size() - 1] = stack.pop();
        }
        return arr;
    }
}