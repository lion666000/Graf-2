public class Hrana {
    private Vrchol u;
    private Vrchol v;

    public Hrana(Vrchol u, Vrchol v) {
        this.u = u;
        this.v = v;
    }

    public Vrchol getU() {
        return u;
    }

    public Vrchol getV() {
        return v;
    }

    public String toString(){
        return u + "-" + v;
    }
}
