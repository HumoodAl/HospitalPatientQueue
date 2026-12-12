public class LinkedPatientQueue implements WaitingList {

    private static class Node {
        Patient patient;
        Node next;

        Node(Patient patient) {
            this.patient = patient;
            this.next = null;
        }
    }

    private Node head; // front of the line
    private Node tail; // end of the line
    private int size;

    public LinkedPatientQueue() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public void enqueue(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Patient cannot be null");
        }
        Node newNode = new Node(patient);
        if (isEmpty()) {
            head = newNode;      // first patient is both front and end
        } else {
            tail.next = newNode; // link after the current last patient
        }
        tail = newNode;
        size++;
    }

    @Override
    public Patient dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("No patients are waiting");
        }
        Patient result = head.patient;
        head = head.next;
        size--;
        if (isEmpty()) {
            tail = null; // the line is empty again
        }
        return result;
    }

    @Override
    public Patient first() {
        if (isEmpty()) {
            throw new IllegalStateException("No patients are waiting");
        }
        return head.patient;
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public String getName() { return "B: Linked List Queue"; }
}
