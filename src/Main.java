import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        //LinkedList
        LinkedList<Character> list = new LinkedList<Character>();
        list.add('a');
        list.add(1,'b');
        list.remove(0);
        list.remove(new Character('K'));
        for(char c : list){}
        System.out.println("*****************");
        BST tree = new BST();
        tree.add(10);
        tree.add(4);
        tree.add(1);
        tree.add(3);
        tree.add(7);
        tree.print();
    }
}