package generic;

interface Data<T> {
    void display(T value);
}

class Mydata<T> implements Data<T> {

    public void display(T value) {
        System.out.println(value);
    }
}

public class GenericInterface {

    public static void main(String[] args) {

        Mydata<Integer> ob = new Mydata<>();
        ob.display(100);

        Mydata<String> ob1 = new Mydata<>();
        ob1.display("Swathi");
    }
}