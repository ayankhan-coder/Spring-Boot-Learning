package in.coderArmy.learning.dependencyinjection.circulardependency;


public class B {
    private A a;
    public B() {
        System.out.println("B");
        this.a = new A();
    }
}
