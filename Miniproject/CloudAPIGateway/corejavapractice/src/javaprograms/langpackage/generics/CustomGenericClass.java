package javaprograms.langpackage.generics;

public class CustomGenericClass<T> {
    T ob;

    CustomGenericClass(T ob) {
        this.ob = ob;
    }

    public void show() {
        System.out.println("type of ob is: " + ob.getClass());
    }

    public T getOb() {
        return ob;
    }

    public static void main(String[] args) {
        CustomGenericClass<String> genericClass = new CustomGenericClass<String>("durga");
        genericClass.show();
        System.out.println(genericClass.getOb());
    }
}

