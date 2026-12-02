public class Zug
{
private String bezeichnung = "UNKN";
private int wagen = 1;
private boolean klimatisiert = false;

public Zug(String neuBezeichnung, int neuWagen,
           boolean neuKlimatisiert)
{
    setBezeichnung(neuBezeichnung);
    setKlimatisiert(neuKlimatisiert);
    setWagen(neuWagen);
}

public String getBezeichnung()
{
    return bezeichnung;
}

public int getWagen()
{
    return wagen;
}

public boolean getKlimatisiert()
{
    return klimatisiert;
}

public void setBezeichnung(String bezeichnung)
{
    this.bezeichnung = bezeichnung;
}

// klimatisiert 1 .. 15
// ohne         3 .. 30
public void setWagen(int wagen)
{
    if (klimatisiert == true)
    {
        if ((wagen >= 1) && (wagen <= 15))
        {
            this.wagen = wagen;
        }
        else
        {
            if (wagen < 1)
            {
                System.out.println("Fehler: zu wenige Wagen!");
                this.wagen = 1;
            }
            else
            {
                System.out.println("Fehler: zu viele Wagen!");
                this.wagen = 15;
            }
        }
    }
    else
    {
        if ((wagen >= 3) && (wagen <= 30))
        {
            this.wagen = wagen;
        }
        else
        {
            if (wagen < 3)
            {
                System.out.println("Fehler: zu wenige Wagen!");
                this.wagen = 3;
            }
            else
            {
                System.out.println("Fehler: zu viele Wagen!");
                this.wagen = 30;
            }
        }
    }
}

public void setKlimatisiert(boolean klimatisiert)
{
    this.klimatisiert = klimatisiert;
}

public void printZug()
{
    System.out.println("Zug: " + bezeichnung
                       + " - " + wagen + " Wagen"
                       + " - " + klimatisiert);
}
}