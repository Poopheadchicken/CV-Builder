package cvbuilder.model;

//it represents a single phone entry in the CV.

public class PhoneEntry
{
    private String number;
    private boolean selected;
    
    public PhoneEntry(String number)
    {
        this.number = number;
        this.selected = false;
    }
    
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    
    @Override
    public String toString() { return number; }
}