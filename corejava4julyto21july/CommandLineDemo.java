class A {
    String name = "riya";

    public void process() {
        B b = new B();
        b.pass(this); // send A's object to B
    }

    public static void main(String[] args) {
        A a = new A();
        a.process();
    }
}

class B {
    public void pass(A a) {
        C c = new C();
        a = c.pass(a); // send A to C and get A back
        System.out.println(a.name); // print from A after round trip
    }
}

class C {
    public A pass(A a) {
        return a; // return A back to B
    }
}
