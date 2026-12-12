
public interface WaitingList {


    void enqueue(Patient patient);


    Patient dequeue();

    Patient first();

    int size();

    boolean isEmpty();

    String getName();
}
