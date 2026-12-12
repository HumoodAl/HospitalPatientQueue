public class ArrayPatientQueue implements WaitingList {

    private static final int INITIAL_CAPACITY = 16;

    private Patient[] data;
    private int front; // index of the first patient in line
    private int size;  // number of patients waiting

    public ArrayPatientQueue() {
        data = new Patient[INITIAL_CAPACITY];
        front = 0;
        size = 0;
    }

    @Override
    public void enqueue(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Patient cannot be null");
        }
        if (size == data.length) {
            resize(2 * data.length);
        }
        int rear = (front + size) % data.length; // wraps around to index 0
        data[rear] = patient;
        size++;
    }

    @Override
    public Patient dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("No patients are waiting");
        }
        Patient result = data[front];
        data[front] = null;                 // help garbage collection
        front = (front + 1) % data.length;  // move front forward (circular)
        size--;
        return result;
    }

    @Override
    public Patient first() {
        if (isEmpty()) {
            throw new IllegalStateException("No patients are waiting");
        }
        return data[front];
    }

    /** Copies the patients, in line order, into a bigger array starting at index 0. */
    private void resize(int newCapacity) {
        Patient[] bigger = new Patient[newCapacity];
        for (int i = 0; i < size; i++) {
            bigger[i] = data[(front + i) % data.length];
        }
        data = bigger;
        front = 0;
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public String getName() { return "A: Array Queue"; }
}
