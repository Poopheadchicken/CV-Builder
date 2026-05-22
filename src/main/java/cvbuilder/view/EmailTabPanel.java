package cvbuilder.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

import cvbuilder.manager.UserDataManager;
import cvbuilder.model.EmailEntry;

public class EmailTabPanel extends JPanel
{
    private UserDataManager manager;
    private ButtonGroup buttonGroup;
    private JPanel entriesPanel;
    private JTextField addTextField;  // adding new name
    private JButton addButton;
    
    public EmailTabPanel()
    {
        manager = UserDataManager.getInstance();
        buttonGroup = new ButtonGroup();
        
        setLayout(new BorderLayout());
        setBorder(new TitledBorder("Email"));
        
        entriesPanel = new JPanel();
        entriesPanel.setLayout(new BoxLayout(entriesPanel, BoxLayout.Y_AXIS));
        
        refreshEntries();
        
        JScrollPane scrollPane = new JScrollPane(entriesPanel);
        add(scrollPane, BorderLayout.CENTER);

        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        addTextField = new JTextField(20);  // 20 columns wide
        addButton = new JButton("Add");

        addButton.addActionListener(e -> addNewEmail());
        
        addTextField.addActionListener(e -> addNewEmail());
        
        addPanel.add(new JLabel("New Email:"));
        addPanel.add(addTextField);
        addPanel.add(addButton);
        add(addPanel, BorderLayout.SOUTH);
    }
    
    private void refreshEntries()
    {
        entriesPanel.removeAll();
        buttonGroup = new ButtonGroup();
        
        for (EmailEntry email : manager.getEmails())
        {
            // just like the name tab, we create a row with just a radio button for each email
            EntryRowPanel row = new EntryRowPanel(email, false);
            
            for (Component comp : row.getComponents())
            {
                if (comp instanceof JRadioButton)
                {
                    JRadioButton rb = (JRadioButton) comp;
                    buttonGroup.add(rb);
                    
                    if (email.isSelected())
                    {
                        rb.setSelected(true);
                    }
                    
                    rb.addActionListener(e ->
                    {
                        for (EmailEntry f : manager.getEmails())
                        {
                            f.setSelected(false);
                        }
                        email.setSelected(true);
                    });
                    
                    break;
                }
            }
            
            entriesPanel.add(row);
            entriesPanel.add(Box.createVerticalStrut(2));
        }
        
        entriesPanel.revalidate();
        entriesPanel.repaint();
    }
    
    private void addNewEmail()
    {
        String newEmail = addTextField.getText().trim();
        if (!newEmail.isEmpty())
        {
            manager.addEmail(new EmailEntry(newEmail));
            refreshEntries();
            addTextField.setText("");  // Clear the text field
        }
    }

    public void refreshPanels()
    {
        refreshEntries();  // Calls the private method
    }
}