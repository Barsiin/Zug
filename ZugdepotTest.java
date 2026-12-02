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
    railjet = new Zug("Railjet", 20, true);
    ice = new Zug("ICE", 15, true);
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

    depot = new Zugdepot("Wien Zugdepot");
    cityjet = new Zug("Cityjet", 5, false);
    regionalzug = new Zug("Regionalzug", 10, false);

    assertEquals(0, depot.anzKlimatisiert());
    depot.hinzufugen(cityjet);
    assertEquals(0, depot.anzKlimatisiert());
    depot.hinzufugen(regionalzug);
    assertEquals(0, depot.anzKlimatisiert());
}

@Test
public void testAnzKlimatisiert1()
{
    Zugdepot depot;
    Zug railjet, cityjet, regionalzug;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    cityjet = new Zug("Cityjet", 5, false);
    regionalzug = new Zug("Regionalzug", 10, false);

    assertEquals(0, depot.anzKlimatisiert());
    depot.hinzufugen(cityjet);
    assertEquals(0, depot.anzKlimatisiert());
    depot.hinzufugen(railjet);
    assertEquals(1, depot.anzKlimatisiert());
    depot.hinzufugen(regionalzug);
    assertEquals(1, depot.anzKlimatisiert());
}

@Test
public void testAnzKlimatisiert2()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    ice = new Zug("ICE", 15, true);
    cityjet = new Zug("Cityjet", 5, false);

    assertEquals(0, depot.anzKlimatisiert());
    depot.hinzufugen(railjet);
    assertEquals(1, depot.anzKlimatisiert());
    depot.hinzufugen(ice);
    assertEquals(2, depot.anzKlimatisiert());
    depot.hinzufugen(cityjet);
    assertEquals(2, depot.anzKlimatisiert());
}

@Test
public void testAnzKlimatisiert3()
{
    Zugdepot depot;
    Zug railjet, ice, nightjet;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    ice = new Zug("ICE", 15, true);
    nightjet = new Zug("Nightjet", 12, true);

    assertEquals(0, depot.anzKlimatisiert());
    depot.hinzufugen(railjet);
    assertEquals(1, depot.anzKlimatisiert());
    depot.hinzufugen(ice);
    assertEquals(2, depot.anzKlimatisiert());
    depot.hinzufugen(nightjet);
    assertEquals(3, depot.anzKlimatisiert());
}

@Test
public void testMinWagen0()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    ice = new Zug("ICE", 15, true);
    cityjet = new Zug("Cityjet", 5, false);

    assertEquals(999999, depot.minWagen());
    depot.hinzufugen(cityjet);
    assertEquals(5, depot.minWagen());
    depot.hinzufugen(ice);
    assertEquals(5, depot.minWagen());
    depot.hinzufugen(railjet);
    assertEquals(5, depot.minWagen());
}

@Test
public void testMinWagen1()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    ice = new Zug("ICE", 15, true);
    cityjet = new Zug("Cityjet", 5, false);

    assertEquals(999999, depot.minWagen());
    depot.hinzufugen(ice);
    assertEquals(15, depot.minWagen());
    depot.hinzufugen(cityjet);
    assertEquals(5, depot.minWagen());
    depot.hinzufugen(railjet);
    assertEquals(5, depot.minWagen());
}

@Test
public void testMinWagen2()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    ice = new Zug("ICE", 15, true);
    cityjet = new Zug("Cityjet", 5, false);

    assertEquals(999999, depot.minWagen());
    depot.hinzufugen(railjet);
    assertEquals(20, depot.minWagen());
    depot.hinzufugen(ice);
    assertEquals(15, depot.minWagen());
    depot.hinzufugen(cityjet);
    assertEquals(5, depot.minWagen());
}

@Test
public void testMaxWagen0()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    ice = new Zug("ICE", 15, true);
    cityjet = new Zug("Cityjet", 5, false);

    assertEquals(-9999, depot.maxWagen());
    depot.hinzufugen(railjet);
    assertEquals(20, depot.maxWagen());
    depot.hinzufugen(ice);
    assertEquals(20, depot.maxWagen());
    depot.hinzufugen(cityjet);
    assertEquals(20, depot.maxWagen());
}

@Test
public void testMaxWagen1()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    ice = new Zug("ICE", 15, true);
    cityjet = new Zug("Cityjet", 5, false);

    assertEquals(-9999, depot.maxWagen());
    depot.hinzufugen(ice);
    assertEquals(15, depot.maxWagen());
    depot.hinzufugen(railjet);
    assertEquals(20, depot.maxWagen());
    depot.hinzufugen(cityjet);
    assertEquals(20, depot.maxWagen());
}

@Test
public void testMaxWagen2()
{
    Zugdepot depot;
    Zug railjet, ice, cityjet;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    ice = new Zug("ICE", 15, true);
    cityjet = new Zug("Cityjet", 5, false);

    assertEquals(-9999, depot.maxWagen());
    depot.hinzufugen(cityjet);
    assertEquals(5, depot.maxWagen());
    depot.hinzufugen(ice);
    assertEquals(15, depot.maxWagen());
    depot.hinzufugen(railjet);
    assertEquals(20, depot.maxWagen());
}

@Test
public void testMaxWagenOhneKlimaanlage0()
{
    Zugdepot depot;
    Zug railjet, ice, nightjet;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    ice = new Zug("ICE", 15, true);
    nightjet = new Zug("Nightjet", 12, true);

    assertEquals(-9999, depot.maxWagenOhneKlimaanlage());
    depot.hinzufugen(railjet);
    assertEquals(-9999, depot.maxWagenOhneKlimaanlage());
    depot.hinzufugen(ice);
    assertEquals(-9999, depot.maxWagenOhneKlimaanlage());
    depot.hinzufugen(nightjet);
    assertEquals(-9999, depot.maxWagenOhneKlimaanlage());
}

@Test
public void testMaxWagenOhneKlimaanlage1()
{
    Zugdepot depot;
    Zug railjet, cityjet, regionalzug;

    depot = new Zugdepot("Wien Zugdepot");
    railjet = new Zug("Railjet", 20, true);
    cityjet = new Zug("Cityjet", 5, false);
    regionalzug = new Zug("Regionalzug", 10, false);

    assertEquals(-9999, depot.maxWagenOhneKlimaanlage());
    depot.hinzufugen(cityjet);
    assertEquals(5, depot.maxWagenOhneKlimaanlage());
    depot.hinzufugen(railjet);
    assertEquals(5, depot.maxWagenOhneKlimaanlage());
    depot.hinzufugen(regionalzug);
    assertEquals(10, depot.maxWagenOhneKlimaanlage());
}
}