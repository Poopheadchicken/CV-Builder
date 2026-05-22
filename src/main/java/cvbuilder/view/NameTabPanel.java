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
import cvbuilder.model.NameEntry;

public class NameTabPanel extends JPanel
{
    private UserDataManager manager;
    private ButtonGroup buttonGroup;
    private JPanel entriesPanel;
    private JTextField addTextField;  // adding new name
    private JButton addButton;
    
    public NameTabPanel()
    {
        manager = UserDataManager.getInstance();
        buttonGroup = new ButtonGroup();
        
        setLayout(new BorderLayout());
        setBorder(new TitledBorder("Name"));

        entriesPanel = new JPanel();
        entriesPanel.setLayout(new BoxLayout(entriesPanel, BoxLayout.Y_AXIS));
        refreshEntries();
        JScrollPane scrollPane = new JScrollPane(entriesPanel);
        add(scrollPane, BorderLayout.CENTER);
        
        // BOTTOM: Add new entry panel with text field and add button
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        addTextField = new JTextField(20);  // 20 columns wide
        addButton = new JButton("Add");
        
        addButton.addActionListener(e -> addNewName());
        
        // Allow pressing Enter in text field to add
        addTextField.addActionListener(e -> addNewName());
        
        addPanel.add(new JLabel("New Name:"));
        addPanel.add(addTextField);
        addPanel.add(addButton);
        
        add(addPanel, BorderLayout.SOUTH);
    }
    
    private void refreshEntries()
    {
        entriesPanel.removeAll();
        buttonGroup = new ButtonGroup();
        
        for (NameEntry name : manager.getNames())
        {
            EntryRowPanel row = new EntryRowPanel(name, false);

            for (Component comp : row.getComponents())
            {
                if (comp instanceof JRadioButton)
                {
                    JRadioButton rb = (JRadioButton) comp;
                    buttonGroup.add(rb);

                    if (name.isSelected())
                    {
                        rb.setSelected(true);
                    }

                    rb.addActionListener(e ->
                    {
                        for (NameEntry n : manager.getNames())
                        {
                            n.setSelected(false);
                        }
                        name.setSelected(true);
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

    private void addNewName()
    {
        String newName = addTextField.getText().trim();
        if (!newName.isEmpty())
        {
            manager.addName(new NameEntry(newName));
            refreshEntries();
            addTextField.setText("");  // Clear the text field
        }
    }

    public void refreshPanels()
    {
        refreshEntries();  // Calls the private method
    }
}