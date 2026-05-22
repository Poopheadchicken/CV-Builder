package cvbuilder.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import cvbuilder.manager.ContactDataManager;
import cvbuilder.manager.UserDataManager;
import cvbuilder.model.AddressEntry;
import cvbuilder.model.EmailEntry;
import cvbuilder.model.NameEntry;
import cvbuilder.model.PhoneEntry;
import cvbuilder.model.TitleEntry;

public class MainViewer extends JPanel
{
    private static MainViewer instance;
    private JTabbedPane mainTabbedPane;
    private JTabbedPane userSubTabs;
    private JTabbedPane contactSubTabs;
    private JButton prevButton;
    private JButton nextButton;
    
    private MainViewer()
    {
        setLayout(new BorderLayout());
        
        mainTabbedPane = new JTabbedPane();

        userSubTabs = new JTabbedPane();
        userSubTabs.addTab("Name", new NameTabPanel());
        userSubTabs.addTab("Title", new TitleTabPanel());
        userSubTabs.addTab("Email", new EmailTabPanel());
    
        contactSubTabs = new JTabbedPane();
        contactSubTabs.addTab("Phone", new PhoneTabPanel());
        contactSubTabs.addTab("Address", new AddressTabPanel());

        mainTabbedPane.addTab("User", userSubTabs);
        mainTabbedPane.addTab("Contact Info", contactSubTabs);
        mainTabbedPane.addTab("Preview", new CVPreviewPanel());
        
        add(mainTabbedPane, BorderLayout.CENTER);
        
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        prevButton = new JButton("<< Prev Section");
        nextButton = new JButton("Next Section >>");
        
        prevButton.addActionListener(e -> navigatePrev());
        nextButton.addActionListener(e -> navigateNext());
        
        navPanel.add(prevButton);
        navPanel.add(nextButton);
        
        add(navPanel, BorderLayout.SOUTH);
    }
    
    private void navigatePrev()
    {
        int currentIndex = mainTabbedPane.getSelectedIndex();
        int prevIndex = currentIndex - 1;
        
        if (prevIndex >= 0)
        {
            mainTabbedPane.setSelectedIndex(prevIndex);
            System.out.println("Navigated to: " + mainTabbedPane.getTitleAt(prevIndex));
        }
        else
        {
            mainTabbedPane.setSelectedIndex(mainTabbedPane.getTabCount() - 1);
            System.out.println("Already at first section");
        }
    }

    private void navigateNext()
    {
        int currentIndex = mainTabbedPane.getSelectedIndex();
        int nextIndex = currentIndex + 1;
        int tabCount = mainTabbedPane.getTabCount();
        
        if (nextIndex < tabCount)
        {
            mainTabbedPane.setSelectedIndex(nextIndex);
            System.out.println("Navigated to: " + mainTabbedPane.getTitleAt(nextIndex));
        } else
        {
            mainTabbedPane.setSelectedIndex(0);
            System.out.println("Already at last section");
        }
    }
    
    public static MainViewer getInstance()
    {
        if (instance == null){instance = new MainViewer();}
        return instance;
    }

    public void saveToFile(String filepath) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filepath)))
        {
            writer.println(" Exported Cv Data ");
            
            UserDataManager userManager = UserDataManager.getInstance();
            ContactDataManager contactManager = ContactDataManager.getInstance();
            // ======================================================================================================================
            // Save Names
            List<NameEntry> names = userManager.getNames();
            if (!names.isEmpty())
            {
                StringBuilder line = new StringBuilder("User,Name");
                for (NameEntry name : names)
                {
                    line.append(",").append(name.getName());
                }
                writer.println(line.toString());
            }
            // ======================================================================================================================
            // Save Titles
            List<TitleEntry> titles = userManager.getTitles();
            if (!titles.isEmpty())
            {
                StringBuilder line = new StringBuilder("User,Title");
                for (TitleEntry title : titles)
                {
                    line.append(",").append(title.getTitle());
                }
                writer.println(line.toString());
            }
            // ======================================================================================================================
            // Save Emails
            List<EmailEntry> emails = userManager.getEmails();
            if (!emails.isEmpty())
            {
                StringBuilder line = new StringBuilder("User,Email");
                for (EmailEntry email : emails)
                {
                    line.append(",").append(email.getEmail());
                }
                writer.println(line.toString());
            }
            // ======================================================================================================================
            // Save Phones
            List<PhoneEntry> phones = contactManager.getPhones();
            if (!phones.isEmpty())
            {
                StringBuilder line = new StringBuilder("Contact Information,Phone");
                for (PhoneEntry phone : phones)
                {
                    line.append(",").append(phone.getNumber());
                }
                writer.println(line.toString());
            }
            // ======================================================================================================================
            // Save Addresses
            List<AddressEntry> addresses = contactManager.getAddresses();
            if (!addresses.isEmpty())
            {
                StringBuilder line = new StringBuilder("Contact Information,Address");
                for (AddressEntry address : addresses)
                {
                    line.append(",").append(address.getRawAddress());
                }
                writer.println(line.toString());
            }
        }
    }


    public void refreshAllTabs()
    {
        for (int i = 0; i < userSubTabs.getTabCount(); i++)
        {
            JPanel tab = (JPanel) userSubTabs.getComponentAt(i);
            if (tab instanceof NameTabPanel){((NameTabPanel) tab).refreshPanels();}
            else if (tab instanceof TitleTabPanel) {((TitleTabPanel) tab).refreshPanels();}
            else if (tab instanceof EmailTabPanel) {((EmailTabPanel) tab).refreshPanels();}
        }
        
        for (int i = 0; i < contactSubTabs.getTabCount(); i++)
        {
            JPanel tab = (JPanel) contactSubTabs.getComponentAt(i);
            if (tab instanceof PhoneTabPanel) {((PhoneTabPanel) tab).refreshPanels();}
            else if (tab instanceof AddressTabPanel) {((AddressTabPanel) tab).refreshPanels();}
        }
        
        System.out.println("Tabs refreshed");
    }
}