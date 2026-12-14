package in.coderArmy.learning.dependencyinjection.circulardependency;


public class A {
    private B b;
    public A() {
        System.out.println("A");
        this.b = new B();
    }
}
