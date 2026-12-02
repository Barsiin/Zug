import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ZugdepotTest
{
@Test
public void testAnzZug()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet, regionalzug;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 5, false);
    regionalzug = new Zug("Regionalzug", 10, false);

    assertEquals(0, depot.anzZug());

    depot.hinzufugen(railjet);
    assertEquals(1, depot.anzZug());

    depot.hinzufugen(ice);
    assertEquals(2, depot.anzZug());

    depot.hinzufugen(cityjet);
    assertEquals(3, depot.anzZug());

    depot.hinzufugen(regionalzug);
    assertEquals(3, depot.anzZug());
}

@Test
public void testAnzKlimatisiert0()
{
    Zugdepot depot;
    Zug cityjet, regionalzug;

    depot = new Zugdepot();
    cityjet = new Zug("Cityjet", 5, false);
    regionalzug = new Zug("Regionalzug", 10, false);

    assertEquals(0, depot.anzKlimatisiert());

    depot.hinzufugen(cityjet);
    depot.hinzufugen(regionalzug);

    assertEquals(0, depot.anzKlimatisiert());
}

@Test
public void testAnzKlimatisiert1()
{
    Zugdepot depot;
    Zug railjet, cityjet, regionalzug;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    cityjet = new Zug("Cityjet", 5, false);
    regionalzug = new Zug("Regionalzug", 10, false);

    depot.hinzufugen(railjet);
    depot.hinzufugen(cityjet);
    depot.hinzufugen(regionalzug);

    assertEquals(1, depot.anzKlimatisiert());
}

@Test
public void testAnzKlimatisiert2()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 5, false);

    depot.hinzufugen(railjet);
    depot.hinzufugen(ice);
    depot.hinzufugen(cityjet);

    assertEquals(2, depot.anzKlimatisiert());
}

@Test
public void testAnzKlimatisiert3()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 5, true);

    depot.hinzufugen(railjet);
    depot.hinzufugen(ice);
    depot.hinzufugen(cityjet);

    assertEquals(3, depot.anzKlimatisiert());
}

@Test
public void testMinWagen0()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 5, false);

    assertEquals(999999, depot.minWagen());

    depot.hinzufugen(cityjet);
    depot.hinzufugen(railjet);
    depot.hinzufugen(ice);

    assertEquals(5, depot.minWagen());
}

@Test
public void testMinWagen1()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 5, false);

    depot.hinzufugen(railjet);
    depot.hinzufugen(cityjet);
    depot.hinzufugen(ice);

    assertEquals(5, depot.minWagen());
}

@Test
public void testMinWagen2()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 5, false);

    depot.hinzufugen(railjet);
    depot.hinzufugen(ice);
    depot.hinzufugen(cityjet);

    assertEquals(5, depot.minWagen());
}

@Test
public void testMaxWagen0()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 5, false);

    assertEquals(-9999, depot.maxWagen());

    depot.hinzufugen(railjet);
    depot.hinzufugen(ice);
    depot.hinzufugen(cityjet);

    assertEquals(15, depot.maxWagen());
}

@Test
public void testMaxWagen1()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 5, false);

    depot.hinzufugen(ice);
    depot.hinzufugen(railjet);
    depot.hinzufugen(cityjet);

    assertEquals(15, depot.maxWagen());
}

@Test
public void testMaxWagen2()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 5, false);

    depot.hinzufugen(cityjet);
    depot.hinzufugen(ice);
    depot.hinzufugen(railjet);

    assertEquals(15, depot.maxWagen());
}

@Test
public void testMaxWagenOhneKlimaanlage0()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 5, true);

    assertEquals(-9999, depot.maxWagenOhneKlimaanlage());

    depot.hinzufugen(railjet);
    depot.hinzufugen(ice);
    depot.hinzufugen(cityjet);

    assertEquals(-9999, depot.maxWagenOhneKlimaanlage());
}

@Test
public void testMaxWagenOhneKlimaanlage1()
{
    Zugdepot depot;
    Zug railjet, cityjet, regionalzug;

    depot = new Zugdepot();
    railjet = new Zug("Railjet", 15, true);
    cityjet = new Zug("Cityjet", 5, false);
    regionalzug = new Zug("Regionalzug", 10, false);

    depot.hinzufugen(railjet);
    depot.hinzufugen(cityjet);
    depot.hinzufugen(regionalzug);

    assertEquals(10, depot.maxWagenOhneKlimaanlage());
}

// 10 10 10
@Test
public void testMaxWagen_NEW_alle_gleich()
{
    Zugdepot max;
    Zug railjet, ice, cityjet;
    
    max = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 10, true);
    ice = new Zug("ICE", 10, true);
    cityjet = new Zug("Cityjet", 10, false);
    
    assertEquals(null, max.maxWagen2());
    max.hinzufugen(railjet);
    assertEquals("Railjet", max.maxWagen2());
    max.hinzufugen(ice);
    assertEquals("Railjet", max.maxWagen2());
    max.hinzufugen(cityjet);
    assertEquals("Railjet", max.maxWagen2());
}
// 15 5 10
@Test
public void testMaxWagen_NEW_pos0()
{
    Zugdepot max;
    Zug railjet, ice, cityjet;
    
    max = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 15, true);
    ice = new Zug("ICE", 5, true);
    cityjet = new Zug("Cityjet", 10, false);
    
    assertEquals(null, max.maxWagen2());
    max.hinzufugen(railjet);
    assertEquals("Railjet", max.maxWagen2());
    max.hinzufugen(ice);
    assertEquals("Railjet", max.maxWagen2());
    max.hinzufugen(cityjet);
    assertEquals("Railjet", max.maxWagen2());
}
// 5 15 10
@Test
public void testMaxWagen_NEW_pos1()
{
    Zugdepot max;
    Zug railjet, ice, cityjet;
    
    max = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 5, true);
    ice = new Zug("ICE", 15, true);
    cityjet = new Zug("Cityjet", 10, false);
    
    assertEquals(null, max.maxWagen2());
    max.hinzufugen(railjet);
    assertEquals("Railjet", max.maxWagen2());
    max.hinzufugen(ice);
    assertEquals("ICE", max.maxWagen2());
    max.hinzufugen(cityjet);
    assertEquals("ICE", max.maxWagen2());
}
}










































