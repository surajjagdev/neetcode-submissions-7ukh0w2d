class MinStack {
    // we can keep 2 stacks. One for all the elements, and one just tracking the minimum element
    ArrayDeque<Integer> stk;
    ArrayDeque<Integer> minStk;

    public MinStack() {
        stk = new ArrayDeque<Integer>();
        minStk = new ArrayDeque<Integer>();
    }
    
    public void push(int val) {
        // push val onto normal stk
        stk.offerLast(val);

        if(minStk.isEmpty() || val <= minStk.peekLast()) {
            minStk.offerLast(val);
        }
    }
    
    public void pop() { 
        if(stk.isEmpty()) {
            return;
        }

        // remove from stk, and if the value is the same as the 
        // min stack, remove from min stack as well
        Integer val = stk.pollLast();
        Integer minStkVal = minStk.peekLast();

        if(val.equals(minStkVal)) {
            minStk.pollLast();
        }
    }
    
    public int top() {
        if(stk.isEmpty()) {
            return (int) Integer.MIN_VALUE;
        }

        return (int) stk.peekLast();
    }
    
    public int getMin() {
        if(stk.isEmpty()) {
            return (int) Integer.MIN_VALUE;
        }


        return (int) minStk.peekLast();
    }
}
