public class Zugdepot
{
private String name;
private Zug zug0;
private Zug zug1;
private Zug zug2;

public Zugdepot()
{
    setName("SuperZugdepot");
}

public Zugdepot(String name)
{
    setName(name);
}

public String getName()
{
    return name;
}

public void setName(String name)
{
    this.name = name;
}

public void hinzufugen(Zug neu)
{
    if (zug0 == null)
    {
        zug0 = neu;
    }
    else
    {
        if (zug1 == null)
        {
            zug1 = neu;
        }
        else
        {
            if (zug2 == null)
            {
                zug2 = neu;
            }
            else
            {
                System.out.println("Zugdepot ist voll!");
            }
        }
    }
}

public void printZugdepot()
{
    System.out.println(name);
    if (zug0 != null)
    {
        zug0.printZug();
    }
    if (zug1 != null)
    {
        zug1.printZug();
    }
    if (zug2 != null)
    {
        zug2.printZug();
    }
}

public int anzZug()
{
    int anz;

    anz = 0;
    if (zug0 != null)
    {
        anz++;
    }
    if (zug1 != null)
    {
        anz++;
    }
    if (zug2 != null)
    {
        anz++;
    }
    return anz;
}

public int anzKlimatisiert()
{
    int anz;

    anz = 0;
    if (zug0 != null)
    {
        if (zug0.getKlimatisiert() == true)
        {
            anz++;
        }
    }
    if (zug1 != null)
    {
        if (zug1.getKlimatisiert() == true)
        {
            anz++;
        }
    }
    if (zug2 != null)
    {
        if (zug2.getKlimatisiert() == true)
        {
            anz++;
        }
    }
    return anz;
}

public int minWagen()
{
    int min;
    min = 999999;
    if (zug0 != null)
    {
        if (zug0.getWagen() < min)
        {
            min = zug0.getWagen();
        }
    }
    if (zug1 != null)
    {
        if (zug1.getWagen() < min)
        {
            min = zug1.getWagen();
        }
    }
    if (zug2 != null)
    {
        if (zug2.getWagen() < min)
        {
            min = zug2.getWagen();
        }
    }
    return min;
}

public int maxWagen()
{
    int max;
    max = -9999;
    if (zug0 != null)
    {
        if (zug0.getWagen() > max)
        {
            max = zug0.getWagen();
        }
    }
    if (zug1 != null)
    {
        if (zug1.getWagen() > max)
        {
            max = zug1.getWagen();
        }
    }
    if (zug2 != null)
    {
        if (zug2.getWagen() > max)
        {
            max = zug2.getWagen();
        }
    }
    return max;
}

public String maxWagen2()
{
    String maxName;
    int max;
    
    max=-999;
    maxName = null;
    if(zug0 != null)
    {
        if(zug0.getWagen()> max)
        {
            max = zug0.getWagen();
            maxName = zug0.getBezeichnung();
        }
    }
    if(zug1 != null)
    {
        if(zug1.getWagen()> max )
        {
          max = zug1.getWagen();
          maxName = zug1.getBezeichnung();
        }
    }
    if(zug2 != null)
    {
        if(zug2.getWagen()> max )
        {
          max = zug2.getWagen();
          maxName = zug2.getBezeichnung();
        }
    }
    return maxName;
}

public int maxWagenOhneKlimaanlage()
{
    int max;
    max = -9999;
    if (zug0 != null)
    {
        if ((zug0.getKlimatisiert() == false) && (zug0.getWagen() > max))
        {
            max = zug0.getWagen();
        }
    }
    if (zug1 != null)
    {
        if ((zug1.getKlimatisiert() == false) && (zug1.getWagen() > max))
        {
            max = zug1.getWagen();
        }
    }
    if (zug2 != null)
    {
        if ((zug2.getKlimatisiert() == false) && (zug2.getWagen() > max))
        {
            max = zug2.getWagen();
        }
    }
    return max;
}
}