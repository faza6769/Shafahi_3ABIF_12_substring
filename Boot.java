
/**
 * Write a description of class Boot here.
 *
 * @author fahim shafahi
 * @version 0.0.0
 */
public class Boot
{
    private String name; 
    private int plaetze;
    private boolean motorisiert;
    // Attributes defined 
    
    
    public Boot(String neuName, int neuPlaetze, boolean neuMotorisiert){
        setName(neuName);
        setPlaetze(neuPlaetze);
        setMotorisiert(neuMotorisiert);
        getHafen();
        getBootname();
    
    }
    
    public void setName(String neuName){
        name = neuName;
    }
    
    public void setPlaetze (int neuPlaetze){
        plaetze = neuPlaetze;
    }
    
    public void setMotorisiert (boolean neuMotorisiert){
        motorisiert = neuMotorisiert;
    }
    
    // jetzt erstellen wir getter methoden
    
    public String getName(){
        return name;
    }
    public int getPlaetze(){
        return plaetze;
    }
    public boolean getMotorisiert(){
        return motorisiert;
    }
    public int getHafen(){
        // first we get the indexnumber of that space. 
        int position = name.indexOf(" ");
        // der obere Teil findet die letzte position von dem ersten Teil der Eigenschlaft. 
        String name2 = name.substring(0, position);
        // hiermit wird der Name in einer Variabel hinzugefüt. 
        System.out.println("getHafen Methode: " +name2);
        // der Name wird ausgegeben. 
        return position;
    }
    
    // jetzt erstelle ich die getBootname
    public void getBootname()
    {
        String name2;
        name2 = name.substring(getHafen()+1, name.length());
        // from the first space +1, that we cut the space, we count the beginn and we take as the
        // the last position we take the length of our string. 
        System.out.println("getBoot Method: "+name2);

    }
}