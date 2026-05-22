package cvbuilder.manager;

import java.util.ArrayList;
import java.util.List;

import cvbuilder.model.EmailEntry;
import cvbuilder.model.NameEntry;
import cvbuilder.model.TitleEntry;

public class UserDataManager
{
    // this manager holds the name, title and email data
    private List<NameEntry> names;
    private List<TitleEntry> titles;
    private List<EmailEntry> emails;
    private static UserDataManager instance;
    
    // private constructor for singleton pattern
    private UserDataManager()
    {
        names = new ArrayList<>();
        titles = new ArrayList<>();
        emails = new ArrayList<>();
    }
    
    // public method to get the singleton instance
    public static UserDataManager getInstance()
    {
        if (instance == null)
        {
            instance = new UserDataManager();
        }
        return instance;
    }

    // this allows other parts of the app to add/remove/get names, titles and emails
    public void addName(NameEntry name) { names.add(name); }
    public void removeName(NameEntry name) { names.remove(name); }
    public List<NameEntry> getNames() { return names; }
    
    // this method returns the currently selected name
    public NameEntry getSelectedName()
    {
        
        for (NameEntry name : names)
        {
            if (name.isSelected()) return name;
        }
        return null;
    }
    
    public void addTitle(TitleEntry title) { titles.add(title); }
    public void removeTitle(TitleEntry title) { titles.remove(title); }
    public List<TitleEntry> getTitles() { return titles; }

    public TitleEntry getSelectedTitle()
    {
        for (TitleEntry title : titles)
        {
            if (title.isSelected()) return title;
        }
        return null;
    }
    
    public void addEmail(EmailEntry email) { emails.add(email); }
    public void removeEmail(EmailEntry email) { emails.remove(email); }
    public List<EmailEntry> getEmails() { return emails; }
    
    public EmailEntry getSelectedEmail()
    {
        for (EmailEntry email : emails)
        {
            if (email.isSelected()) return email;
        }
        return null;
    }
    
    public void clearAll()
    {
        names.clear();
        titles.clear();
        emails.clear();
    }
}
