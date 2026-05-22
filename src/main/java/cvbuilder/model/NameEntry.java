package cvbuilder.model;

//it represents a single name entry in the CV.

public class NameEntry
{
    private String name;
    private boolean selected;
    
    public NameEntry(String name)
    {
        this.name = name;
        this.selected = false;
    }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    

    @Override
    public String toString() { return name; }
}