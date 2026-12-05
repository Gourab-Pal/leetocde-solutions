class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> stQueue = new ArrayDeque<>();
        Deque<Integer> swQueue = new ArrayDeque<>();

        for(int elem : students) {
            stQueue.offer(elem);
        }

        for(int elem : sandwiches) {
            swQueue.offer(elem);
        }

        while(!stQueue.isEmpty()) {
            if(stQueue.peek() == swQueue.peekFirst()) {
                stQueue.poll();
                swQueue.poll();
            } else {
                int size = stQueue.size();
                boolean flag = false;
                for(int i=0; i<size-1; i++) {
                    stQueue.offer(stQueue.poll());
                    if(stQueue.peek() == swQueue.peekFirst()) {
                        stQueue.poll();
                        swQueue.poll();
                        flag = true;
                        break;
                    }
                }
                if(!flag) return stQueue.size();
            }
        }

        return 0;
    }
}