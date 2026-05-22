package cvbuilder.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

import cvbuilder.manager.UserDataManager;
import cvbuilder.model.TitleEntry;

public class TitleTabPanel extends JPanel
{
    private UserDataManager manager;
    private ButtonGroup buttonGroup;
    private JPanel entriesPanel;
    private JCheckBox checkBox;  // ONE checkbox for the whole section
    private JTextField addTextField;  // adding new name
    private JButton addButton;
    
    public TitleTabPanel()
    {
        manager = UserDataManager.getInstance();
        buttonGroup = new ButtonGroup();
        
        setLayout(new BorderLayout());
        setBorder(new TitledBorder("Title"));
        
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        checkBox = new JCheckBox("Include Title in CV");
        checkBox.setSelected(TitleEntry.isGlobalInclude());
        
        checkBox.addActionListener(e ->
        {
            TitleEntry.setGlobalInclude(checkBox.isSelected());
            System.out.println("Title section include: " + checkBox.isSelected());
        });

        topPanel.add(checkBox);
        add(topPanel, BorderLayout.NORTH);

        // =====================================
        // add functionality to add new title
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        addTextField = new JTextField(20);  // 20 columns wide
        addButton = new JButton("Add");

        addButton.addActionListener(e -> addNewTitle());
        
        addTextField.addActionListener(e -> addNewTitle());
        
        addPanel.add(new JLabel("New Title:"));
        addPanel.add(addTextField);
        addPanel.add(addButton);
        
        add(addPanel, BorderLayout.SOUTH);

        entriesPanel = new JPanel();
        entriesPanel.setLayout(new BoxLayout(entriesPanel, BoxLayout.Y_AXIS));
        
        refreshEntries();
        
        JScrollPane scrollPane = new JScrollPane(entriesPanel);
        add(scrollPane, BorderLayout.CENTER);
    }

    public boolean isIncludeSelected()
    {
        return checkBox.isSelected();
    }
    
    private void refreshEntries()
    {
        entriesPanel.removeAll();
        buttonGroup = new ButtonGroup();
        
        for (TitleEntry title : manager.getTitles())
        {
            // just like the name tab, we create a row with just a radio button for each title
            EntryRowPanel row = new EntryRowPanel(title, false);
            
            for (Component comp : row.getComponents())
            {
                if (comp instanceof JRadioButton)
                {
                    JRadioButton rb = (JRadioButton) comp;
                    buttonGroup.add(rb);
                    
                    if (title.isSelected())
                    {
                        rb.setSelected(true);
                    }
                    
                    rb.addActionListener(e ->
                    {
                        for (TitleEntry t : manager.getTitles())
                        {
                            t.setSelected(false);
                        }
                        title.setSelected(true);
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
    
    private void addNewTitle()
    {
        String newTitle = addTextField.getText().trim();
        if (!newTitle.isEmpty())
        {
            manager.addTitle(new TitleEntry(newTitle));
            refreshEntries();
            addTextField.setText("");  // Clear the text field
        }
    }

    public void refreshPanels()
    {
        refreshEntries();  // Calls the private method
    }
}