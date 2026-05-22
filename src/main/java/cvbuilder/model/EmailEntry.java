package cvbuilder.model;

//it represents a single email entry in the CV.

public class EmailEntry
{
    private String email;
    private boolean selected;
    
    public EmailEntry(String email)
    {
        this.email = email;
        this.selected = false;
    }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    
    @Override
    public String toString() { return email; }
}