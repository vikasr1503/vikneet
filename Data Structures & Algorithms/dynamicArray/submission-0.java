class DynamicArray {
        private int[] arra;
        private int size;
        private int capacity;

    public DynamicArray(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.arra = new int[capacity];
    }

    public int get(int i) {
        return arra[i];
    }

    public void set(int i, int n) {
        arra[i] = n;
    }

    public void pushback(int n) {
        if(size == capacity){
            resize();
        }
        arra[size] = n;
        size++;
    }

    public int popback() {
        int temp = arra[size-1];
        size--;
        return temp;
    }

    private void resize() {
        capacity*=2;
        int[] arr = new int[capacity];
        for(int i = 0;i<size;i++){
            arr[i] = arra[i];
        }
        arra = arr;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }
}
