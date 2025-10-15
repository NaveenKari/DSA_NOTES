package com.demo.LinkedList;

class Node {
    int data;
    Node next;

    // Constructor to initialize a new node with data
    Node(int new_data) {
        this.data = new_data;
        this.next = null;
    }
}

public class SingleLinkedList{

    public static void traverse(Node head){
        while(head!=null){
            System.out.print(head.data + " -> ");
            head = head.next;
        }
        System.out.println(" ");
    }

    public static boolean search(Node head,int val){
        while(head!=null){
            if(head.data == val){
                return true;
            }
            head = head.next;
        }
        return false;
    }

    //Insertion
    public static void insertAtFront(Node head, int val){
        Node new_node = new Node(val);

        new_node.next = head;
        System.out.println("After inserting at front..");
        traverse(new_node);
    }
    public static void insertAtEnd(Node head, int val){
        Node new_node = new Node(val);

        if(head == null){
            traverse(new_node);
        }
        Node last = head;

        while(last.next != null){
            last = last.next;
        }
        last.next = new_node;
        System.out.println("After inserting at end");
        traverse(head);
    }
    public static void insertAtPos(Node head, int pos, int val){
        Node new_node = new Node(val);
        int start = 0;
        Node temp = head;

        while(temp!=null){
            if(start == pos-1){
                break;
            }
            start++;
            temp = temp.next;
        }

        new_node.next = temp.next;
        temp.next =new_node;

        System.out.println("After inserting at a certain position");
        traverse(head);

    }

    //Deletion
    public static void deleteAtFront(Node head){
        if(head == null){
            System.out.println("No linked list");
            return;
        }
        Node temp = head;
        if(head.next == null){
            head = temp.next;
        }

        temp = temp.next;
        head = temp;
        System.out.println("After Deleting at Front");
        traverse(head);

    }
    public static void deleteAtEnd(Node head){
        if(head == null){
            System.out.println("No linked list");
            return;
        }
        Node temp = head;
        if(head.next == null){
            head = temp.next;
        }

        while(temp.next.next!=null){
            temp = temp.next;
        }

        temp.next = null;
        System.out.println("After deleting at end");
        traverse(head);

    }
    public static void deleteAtPos(Node head,int pos){
        if(head == null){
            System.out.println("No linked list");
            return;
        }
        Node prev = null;
        Node temp = head;
        if(pos == 1){
            head = temp.next;
            return;
        }

        for(int i =1; temp!=null && i<pos;i++){
            prev = temp;
            temp = temp.next;
        }

        prev.next = temp.next;
        temp.next = null;

        System.out.println("After deleting at a certain position");
        traverse(head);

    }

    //Reverse LinkedList O(n),O(1)
//    public static void reverse(Node head){
//        Node current = head,prev = null,next;
//
//        while (current!=null){
//            next = current.next;
//            current.next = prev;
//
//            prev = current;
//            current = next;
//        }
//
//        System.out.println("After reversing linked list");
//        traverse(prev);
//
//    }

    public static Node reverse(Node head){
        Node curr = head, prev = null, next;

        while(curr!=null){

            next = curr.next;

            curr.next = prev;
            prev = curr;

            curr = next;

        }

        return head;
    }

    public static Node add(Node head1,Node head2){
        if(head1 == null){
            return head2;
        }
        while(head1!= null){
            if(head1.next == null){
                head1.next = head2;
                break;
            }
            head1 = head1.next;
        }

        return head1;

    }

    public static Node reverseKGroup(Node head, int k) {
        // code here

        if(head == null || head.next == null){
            return head;
        }
        Node res = null;
        int counter = 1;
        Node temp = head;
        Node first = head;

        while(head!= null){

            if(head.next == null){
                Node metRes = reverse(head);
                res = add(res,metRes);
            }
            else if(counter/(k) == 0){
                temp.next = null;
                Node metRes = reverse(temp);
                res = add(res,metRes);
                temp = head.next;
            }
            else {
                temp = temp.next;
            }
            head = head.next;
            counter++;
        }

        System.out.println(counter);

        return res;

    }


    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);
        traverse(head);

        Node node = reverseKGroup(head, 3);
        traverse(node);

    }
}
