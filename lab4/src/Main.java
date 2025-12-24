class Main {
    public static void main(String[] args) {

    }

}

class LongStack {
    private long[] data;
    private int size; // 当前元素个数（栈顶在 size-1）

    // 默认容量
    public LongStack() {
        this(16);
    }

    public LongStack(int initialCapacity) {
        if (initialCapacity < 1) initialCapacity = 1;
        this.data = new long[initialCapacity];
        this.size = 0;
    }

    // 入栈
    public void push(long x) {
        ensureCapacity(size + 1);
        data[size++] = x;
    }

    // 出栈：空栈抛异常
    public long pop() {
        if (size == 0) throw new IllegalStateException("Stack is empty");
        long v = data[--size];
        // 可选：清理位置（对 long 没必要，但保留习惯）
        // data[size] = 0L;
        return v;
    }

    // 看栈顶：不弹出
    public long peek() {
        if (size == 0) throw new IllegalStateException("Stack is empty");
        return data[size - 1];
    }

    // 栈是否为空
    public boolean isEmpty() {
        return size == 0;
    }

    // 当前栈大小
    public int size() {
        return size;
    }

    // 清空栈
    public void clear() {
        size = 0;
    }

    // 扩容（翻倍）
    private void ensureCapacity(int need) {
        if (need <= data.length) return;
        int newCap = data.length * 2;
        while (newCap < need) newCap *= 2;

        long[] newData = new long[newCap];
        for (int i = 0; i < size; i++) newData[i] = data[i];
        data = newData;
    }
}

class LongCircularQueue {
    private long[] data;
    private int head; // 队首下标
    private int tail; // 下一个入队位置
    private int size; // 当前元素个数

    public LongCircularQueue() {
        this(16);
    }

    public LongCircularQueue(int initialCapacity) {
        if (initialCapacity < 1) initialCapacity = 1;
        data = new long[initialCapacity];
        head = 0;
        tail = 0;
        size = 0;
    }

    // 入队
    public void offer(long x) {
        ensureCapacity(size + 1);
        data[tail] = x;
        tail = (tail + 1) % data.length;
        size++;
    }

    // 出队：空队列抛异常
    public long poll() {
        if (size == 0) throw new IllegalStateException("Queue is empty");
        long v = data[head];
        head = (head + 1) % data.length;
        size--;
        return v;
    }

    // 查看队首
    public long peek() {
        if (size == 0) throw new IllegalStateException("Queue is empty");
        return data[head];
    }

    // 查看队尾（最后一个元素）
    public long peekLast() {
        if (size == 0) throw new IllegalStateException("Queue is empty");
        int lastIdx = (tail - 1 + data.length) % data.length;
        return data[lastIdx];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return data.length;
    }

    public void clear() {
        head = 0;
        tail = 0;
        size = 0;
    }

    // 扩容：把队列按逻辑顺序拷贝到新数组 [0..size-1]
    private void ensureCapacity(int need) {
        if (need <= data.length) return;

        int newCap = data.length * 2;
        while (newCap < need) newCap *= 2;

        long[] newData = new long[newCap];
        for (int i = 0; i < size; i++) {
            newData[i] = data[(head + i) % data.length];
        }

        data = newData;
        head = 0;
        tail = size;
    }
}

