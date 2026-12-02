interface Car {
    void engine();
}
interface Steering {
    void speed();
}
class Tata implements Car, Steering {
    String s;

    Tata(String name) {
        this.s = name;
    }
    @Override
    public void engine() {
        System.out.println("V12 engine");
    }
    @Override
    public void speed() {
        System.out.println("Can touch 100 in 4 seconds");
    }
    void service() {
        System.out.println("Service on time");
    }
    public static void main(String[] args) {
        Tata t = new Tata("Indica");
        t.engine();
        t.speed();
        t.service();
    }
}

