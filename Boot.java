
/**
 * Write a description of class Boot here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Boot
{
    private String name; 
    private int plaetze;
    private boolean motorisiert;
    // Attributes defined 
    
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
}