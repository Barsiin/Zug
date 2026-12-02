public class TestObjectReference
{
    public void testen()
    {
        Zug a, b, c, d, e;

        c = new Zug("Railjet", 7, true);
        a = new Zug("Cityjet", 4, false);
        d = c;
        d.setWagen(8);
        e = new Zug("Intercity", 9, false);
        b = a;

        c = e;
        c.setWagen(10);
        a.setKlimatisiert(false);
        b.setBezeichnung("Regionalexpress");

        e = d;
        e.setBezeichnung("Nightjet");
        e.setKlimatisiert(false);
        d = new Zug("S-Bahn", 3, true);
        d.setWagen(5);

        a = c;
        a.setBezeichnung("Eurocity");
        b.setWagen(6);
        c.setKlimatisiert(true);

        e = b;
        e.setWagen(11);
        b = new Zug("Talent", 12, false);
        b.setBezeichnung("Westbahn");

        System.out.println(a);
        a.printZug();
        System.out.println(b);
        b.printZug();
        System.out.println(c);
        c.printZug();
        System.out.println(d);
        d.printZug();
        System.out.println(e);
        e.printZug();
    }
}