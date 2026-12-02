import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ZugTest
{
@Test
public void test_setBezeichnung()
{
    Zug railjet;

    railjet = new Zug("Railjet", 10, true);
    assertEquals("Railjet", railjet.getBezeichnung());
}

@Test
public void test_klimatisiert_true()
{
    Zug railjet;

    railjet = new Zug("Railjet", 10, true);
    assertEquals(true, railjet.getKlimatisiert());
}

@Test
public void test_klimatisiert_false()
{
    Zug cityjet;

    cityjet = new Zug("Cityjet", 20, false);
    assertEquals(false, cityjet.getKlimatisiert());
}

// klimatisiert
// Zu gering
// 0 Wagen
// => Fehler
// wagen = 1
@Test
public void test_wagen_klimatisiert_zu_gering()
{
    Zug railjet;

    railjet = new Zug("Railjet", 0, true);
    // Fehler
    assertEquals(1, railjet.getWagen());
}

// klimatisiert
// OK
// 10 Wagen
@Test
public void test_wagen_klimatisiert_ok()
{
    Zug railjet;

    railjet = new Zug("Railjet", 10, true);
    assertEquals(10, railjet.getWagen());
}

// klimatisiert
// Zu hoch
// 16 Wagen
// => Fehler
// wagen = 15
@Test
public void test_wagen_klimatisiert_zuhoch()
{
    Zug railjet;

    railjet = new Zug("Railjet", 16, true);
    // Fehler
    assertEquals(15, railjet.getWagen());
}

// ohne Klimaanlage
// Zu gering
// 2 Wagen
// => Fehler
// wagen = 3
@Test
public void test_wagen_ohne_klima_zu_gering()
{
    Zug cityjet;

    cityjet = new Zug("Cityjet", 2, false);
    // Fehler
    assertEquals(3, cityjet.getWagen());
}

// ohne Klimaanlage
// OK
// 20 Wagen
@Test
public void test_wagen_ohne_klima_ok()
{
    Zug cityjet;

    cityjet = new Zug("Cityjet", 20, false);
    assertEquals(20, cityjet.getWagen());
}

// ohne Klimaanlage
// Zu hoch
// 31 Wagen
// => Fehler
// wagen = 30
@Test
public void test_wagen_ohne_klima_zuhoch()
{
    Zug cityjet;

    cityjet = new Zug("Cityjet", 31, false);
    // Fehler
    assertEquals(30, cityjet.getWagen());
}

@Test
public void test_wagen_klimatisiert_grenzwerte()
{
    Zug railjet;
    Zug ice;

    railjet = new Zug("Railjet", 1, true);
    ice = new Zug("ICE", 15, true);

    assertEquals(1, railjet.getWagen());
    assertEquals(15, ice.getWagen());
}

@Test
public void test_wagen_ohne_klima_grenzwerte()
{
    Zug cityjet;
    Zug regionalzug;

    cityjet = new Zug("Cityjet", 3, false);
    regionalzug = new Zug("Regionalzug", 30, false);

    assertEquals(3, cityjet.getWagen());
    assertEquals(30, regionalzug.getWagen());
}

@Test
public void test_printZug()
{
    Zug railjet;
    Zug cityjet;

    railjet = new Zug("Railjet", 10, true);
    cityjet = new Zug("Cityjet", 20, false);

    railjet.printZug();
    // Railjet Zug: 10 Wagen - mit Klimaanlage

    cityjet.printZug();
    // Cityjet Zug: 20 Wagen - ohne Klimaanlage
}
}