class ArrayList {
    int[] arr;
    int capacity;
    int idx = 0;
    int size = 0;
    ArrayList(int capacity) {
        arr = new int[capacity];
    }
    void add(int ele) {
        if(idx== arr.length){ // array is full
            int[] arr2 = new int[arr.length*2];
            for(int i = 0;i< arr.length;i++){  // copy paste
                arr2[i] = arr[i];
            }
            arr = arr2;
        }
        arr [idx++] = ele;
        size++;
    }
    int capacity() {
        return arr.length;
    }
    void display(){
        for(int i = 0;i<size;i++){
            System.out.print(" "+arr[i]);
        }
    }
}
public class ownArrayList {
    public static void main(String[] args) {
        ArrayList arr = new ArrayList(3);
        System.out.println(arr.capacity());
        arr.add(10);   arr.add(20); arr.add(30);  arr.add(40);
        arr.display();
    }
}