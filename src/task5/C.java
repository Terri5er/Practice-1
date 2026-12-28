package task5;
class A {
    A() { System.out.print("A "); }
    void hi() { System.out.print("a "); }
}
class B extends A {
    B() { System.out.print("B "); }
    @Override
    void hi() { super.hi(); System.out.print("b "); }
}
public class C extends B {
    C() { System.out.print("C "); }
    public static void main(String[] args) { new C().hi(); }
}
