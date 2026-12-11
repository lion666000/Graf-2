import java.util.ArrayList;
import java.util.List;

public class Graf {
    private final List<Vrchol> vrcholy = new ArrayList<>();
    private final List<Hrana> hrany = new ArrayList<>();

    public Vrchol najdiVrchol(String nazev) {
        for (Vrchol vrchol : vrcholy) {
            if (vrchol.getNazev().equals(nazev)) {
                return vrchol;
            }
        }
        return null;
    }

    public Vrchol pridejVrchol(String nazev) {
        Vrchol existujici = najdiVrchol(nazev);
        if (existujici != null) {
            return existujici;
        }
        Vrchol vrchol = new Vrchol(nazev);
        vrcholy.add(vrchol);
        return vrchol;
    }

    public void pridejHranu(Vrchol u, Vrchol v) {
        if (u == null || v == null) {
            throw new IllegalArgumentException("Vrcholy hrany nesmí být null.");
        }
        pridejVrchol(u.getNazev());
        pridejVrchol(v.getNazev());
        hrany.add(new Hrana(u, v));
    }

    public void pridejHranuPodleNazvu(String uNazev, String vNazev) {
        Vrchol u = pridejVrchol(uNazev);
        Vrchol v = pridejVrchol(vNazev);
        hrany.add(new Hrana(u, v));
    }

    public void vypisVrcholy() {
        System.out.println(vrcholy);
    }

    public void vypisHrany() {
        System.out.println(hrany);
    }

    public void vypisSousedy(String nazevVrcholu) {
        for (Vrchol soused : vratSousedy(nazevVrcholu)) {
            System.out.println(soused.getNazev());
        }
    }

    public List<Vrchol> vratSousedy(String nazevVrcholu) {
        List<Vrchol> sousedi = new ArrayList<>();
        for (Hrana hrana : hrany) {
            if (hrana.getU().getNazev().equals(nazevVrcholu)) {
                sousedi.add(hrana.getV());
            } else if (hrana.getV().getNazev().equals(nazevVrcholu)) {
                sousedi.add(hrana.getU());
            }
        }
        return sousedi;
    }

    public boolean jeSouvisly() {
        if (vrcholy.isEmpty()) {
            return true;
        }

        List<Vrchol> navstivene = new ArrayList<>();
        List<Vrchol> fronta = new ArrayList<>();

        Vrchol start = vrcholy.get(0);
        fronta.add(start);
        navstivene.add(start);

        while (!fronta.isEmpty()) {
            Vrchol aktualni = fronta.remove(0);
            for (Hrana h : hrany) {
                Vrchol soused = null;
                if (h.getU().equals(aktualni)) {
                    soused = h.getV();
                } else if (h.getV().equals(aktualni)) {
                    soused = h.getU();
                }

                if (soused != null && !navstivene.contains(soused)) {
                    navstivene.add(soused);
                    fronta.add(soused);
                }
            }
        }

        return navstivene.size() == vrcholy.size();
    }
}