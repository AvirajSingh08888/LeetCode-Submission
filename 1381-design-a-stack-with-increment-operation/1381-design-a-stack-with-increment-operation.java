class CustomStack {
    private Stack<Integer> s1;
    private Stack<Integer> s2;
    private int mxsize;

    public CustomStack(int maxSize) {
        mxsize = maxSize;
        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    public void push(int x) {
        if (s1.size() < mxsize) {
            s1.push(x);
        }
    }

    public int pop() {
        if (s1.isEmpty()) {
            return -1;
        }
        return s1.pop();
    }

    public void increment(int k, int val) {
        while (!s1.isEmpty()) {
            s2.push(s1.pop());
        }
        while (!s2.isEmpty() && k > 0) {
            s1.push(s2.pop() + val);
            k--;
        }
        while (!s2.isEmpty()) {
            s1.push(s2.pop());
        }
    }
}