package linkedList;

public class IntersectionOfLinkedList {
    public Node intersection(Node headA, Node headB){
        Node tempA = headA;
        Node tempB = headB;

        int lengthA = 0;
        int lengthB = 0;

        while(tempA != null){
            tempA = tempA.next;
            lengthA++;
        }
        while(tempB != null){
            tempB = tempB.next;
            lengthB++;
        }

        tempA= headA;
        tempB = headB;

        if(lengthA > lengthB){
            for (int i = 0; i < lengthA - lengthB; i++) {
                tempA = tempA.next;
            }
        }

        if(lengthB > lengthA){
            for (int i = 0; i < lengthB - lengthA; i++) {
                tempB = tempB.next;
            }
        }

        while(tempA.next != null && tempB.next != null){
            if(tempA == tempB){
                return tempA;
            }

            tempA = tempA.next;
            tempB = tempB.next;

        }
        return null;
    }
}
