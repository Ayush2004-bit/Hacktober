class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LoopLength {

    
    static int findLoopLength(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;       
            fast = fast.next.next;  

            // Loop detected
            if (slow == fast) {
                return countLoopNodes(slow);
            }
        }

        return 0; 
    }

    // Count the number of nodes in the loop
    static int countLoopNodes(Node loopNode) {
        int count = 1;
        Node temp = loopNode;

        while (temp.next != loopNode) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    public static void main(String[] args) {
        // Create a linked list
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);



        head.next.next.next.next.next = head.next.next; // 5 -> 3

        int loopLength = findLoopLength(head);

        if (loopLength > 0)
            System.out.println("Loop detected with length: " + loopLength);
        else
            System.out.println("No loop found in the linked list");
    }
}
