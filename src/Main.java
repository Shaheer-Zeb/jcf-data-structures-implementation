import linear.ArrayList;
import linear.LinkedListDeque;
import linear.ArrayDeque;
import linear.HashMap;
import linear.LinkedList;
import linear.Stack;
import linear.Queue;
import graph.UnweightedGraph;
import heap.Heap;
import heap.MaxHeap;
import heap.MinHeap;
import tree.BST;
import tree.BinaryTree;

/**
 * @author ShaheerZK
 */
public class Main 
{
    public static void main(String[] args) 
    {
        //stackExample();
        //arrayListExample();
        //queueExample();
        //linkedListExample();
        //hashMapExample();
        //arrayDequeExample();
        //linkedListDeque();
        //binaryTreeExample();
        //bstExample();
        //graphExample();
        minHeapExample();
        //maxHeapExample();
        
    }
    public static void stackExample()
    {
        final int SIZE = 10;
        Stack<Integer> stackOfStrings = new Stack<>(SIZE);
        
        for (int i = 0; i < SIZE; i++)
        {
            stackOfStrings.push(i);
        }
        for (int i = 0; i < SIZE; i++)
        {
            System.out.println(stackOfStrings.pop());
        }
        System.out.println(stackOfStrings.getStackType());
    }
    public static void arrayListExample()
    {
        final int SIZE = 50;
        ArrayList<Integer> arrayList = new ArrayList<>(SIZE);
        for (int i = 0; i < SIZE * 2; i++)
        {
            arrayList.add(i);
        }
        for (Integer i : arrayList)
            System.out.println(i);
        arrayList.clear();
        for (int i = 0; i < arrayList.size(); i++)
        {
            System.out.println(arrayList.get(i));
        }
    }
    public static void queueExample()
    {
        Queue<Double> queue = new Queue<>();
        
        for (int i = 0; i < 10; i++)
        {
            queue.enqueue((double)i);
        }
        while (!queue.isEmpty())
            System.out.println(queue.dequeue());
    }
    public static void linkedListExample()
    {
        final int size = 20;
        LinkedList<Integer> linkedList = new LinkedList();
        
        for (int i = 0; i < size; i++)
        {
            linkedList.add(i);
        }
        for (Integer i : linkedList)
            System.out.println(i);
    }
    public static void hashMapExample()
    {
        final int SIZE = 100;
        HashMap<Integer, String> hashmap = new HashMap<>();
        for (int i = 0; i < SIZE; i++)
        {
            hashmap.put(i, "Shaheer " + i);
        }
        for (int i = 0; i < SIZE; i++)
        {
            System.out.println(hashmap.get(i));
        }
    }
    public static void arrayDequeExample()
    {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        
        deque.insertStart(1);
        System.out.println(deque.getStart());
        
        deque.insertEnd(0);
        System.out.println(deque.getEnd());
    }
    public static void linkedListDeque()
    {
        LinkedListDeque deque = new LinkedListDeque();
        
        deque.insertStart(100);
        System.out.println(deque.getStart());
        
        deque.insertEnd(200);
        System.out.println(deque.getEnd());
    }
    public static void binaryTreeExample()
    {
        BinaryTree binaryTree = new BinaryTree();
        
        for (int i = 0; i < 7; i++)
            binaryTree.insert(i + 1);
        
        binaryTree.remove(5);
        
        binaryTree.inorderTraversal(binaryTree.getRoot());
        System.out.println("");
        
        binaryTree.preorderTraversal(binaryTree.getRoot());
        System.out.println("");
        
        binaryTree.postorderTraversal(binaryTree.getRoot());
        System.out.println("");
                
        ArrayList<ArrayList<Integer>> list = binaryTree.levelorderTraversal(binaryTree.getRoot());
        for (ArrayList subList : list)
        {
            for (var i : subList)
                System.out.print(i + " ");
            System.out.print("");
        }
        System.out.println("");
        System.out.println("Height: " + binaryTree.getHeight(binaryTree.getRoot()));
    }
    public static void bstExample()
    {
        BST bst = new BST(10);
        bst.insert(90);
        bst.insert(8);
        bst.insert(80);
        bst.insert(1);
        bst.insert(9);
                
        bst.remove(10);
        bst.inorderTraversal(bst.getRoot());
        
        System.out.println(bst.search(99));
    }
    public static void graphExample()
    {
        UnweightedGraph<Integer> graph = new UnweightedGraph(false);
        
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);
        
        graph.addEdge(1, 2);
        graph.addEdge(1, 4);
        
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        
        graph.bfs(1);
    }
    public static void minHeapExample()
    {
        Heap<Integer> heap = new MinHeap<>();
        heap.insert(10);
        heap.insert(3);
        heap.insert(19);
        heap.insert(1);
        
        for (Integer i : heap.heapSort())
            System.out.println(i);
    }
    public static void maxHeapExample()
    {
        Heap<Integer> heap = new MaxHeap<>();
        heap.insert(10);
        heap.insert(3);
        heap.insert(19);
        heap.insert(1);
        heap.insert(99);
        
        for (Integer i : heap.heapSort())
            System.out.println(i);
    }
}
