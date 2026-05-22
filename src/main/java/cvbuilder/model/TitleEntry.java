package cvbuilder.model;

//it represents a single title entry in the CV.

public class TitleEntry
{
    private String title;
    private boolean selected;
    private boolean include;
    private static boolean checkInclude = true;
    
    public TitleEntry(String title)
    {
        this.title = title;
        this.selected = false;
        this.include = true;
    }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    
    public boolean isInclude() { return include; }
    public void setInclude(boolean include) { this.include = include; }

    public static boolean isGlobalInclude() { return checkInclude; }
    public static void setGlobalInclude(boolean include) { checkInclude = include; }
    
    @Override
    public String toString() { return title; }
}