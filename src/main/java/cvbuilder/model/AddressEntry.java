package cvbuilder.model;

import java.util.ArrayList;
import java.util.List;

public class AddressEntry
{
    // this class represents a single address entry, which can be selected and included/excluded from the CV
    private String rawAddress;
    private List<String> lines;
    private boolean selected;
    private boolean include;
    private static boolean checkInclude = true;
    
    // constructor takes the raw address string and processes it into lines
    public AddressEntry(String rawAddress)
    {
        this.rawAddress = rawAddress;
        this.selected = false;
        this.include = true;
        
        this.lines = new ArrayList<>();

        // replaces the forward slashes with empty space
        String cleaned = rawAddress.replace("////", " ");

        // splits into different rows from the delimiter
        String[] parts = cleaned.split("%%%%");

        //loops, first trims, then checks if its empty, if not adds to the lines list
        for (String part : parts)
        {
            String trimmed = part.trim();
            if (!trimmed.isEmpty())
            {
                lines.add(trimmed);
            }
        }
    }
    
    // getters and setters
    public String getRawAddress() { return rawAddress; }
    public List<String> getLines() { return lines; }
    
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    
    public boolean isInclude() { return include; }
    public void setInclude(boolean include) { this.include = include; }

    public static boolean checkInclude() { return checkInclude; }
    public static void setCheckInclude(boolean include) { checkInclude = include; }
    
    // this method returns the formatted address as a single string with line breaks
    public String getFormattedAddress()
    {
        return String.join("\n", lines);
    }
    
    // this method shows how the address appears
    @Override
    public String toString()
    {
        if (lines.isEmpty()) return rawAddress;
        String firstLine = lines.get(0);
        firstLine = firstLine.replace("////", "").trim();
        return firstLine + "...";
    }

    // this method allows updating the address entry with a new raw string and reprocesses it into lines
    public void setAddress(String rawAddress)
    {
        this.rawAddress = rawAddress;
        this.lines.clear();
        
        String cleaned = rawAddress.replace("////", " ");
        String[] parts = cleaned.split("%%%%");
        for (String part : parts)
        {
            String trimmed = part.trim();
            if (!trimmed.isEmpty())
            {
                lines.add(trimmed);
            }
        }
    }
}