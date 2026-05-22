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

import cvbuilder.manager.ContactDataManager;
import cvbuilder.model.PhoneEntry;

public class PhoneTabPanel extends JPanel
{
    private ContactDataManager manager;
    private ButtonGroup buttonGroup;
    private JPanel entriesPanel;
    private JTextField addTextField;  // adding new name
    private JButton addButton;
    
    public PhoneTabPanel()
    {
        manager = ContactDataManager.getInstance();
        buttonGroup = new ButtonGroup();
        
        setLayout(new BorderLayout());
        setBorder(new TitledBorder("Phone"));

        entriesPanel = new JPanel();
        entriesPanel.setLayout(new BoxLayout(entriesPanel, BoxLayout.Y_AXIS));

        refreshEntries();

        JScrollPane scrollPane = new JScrollPane(entriesPanel);
        add(scrollPane, BorderLayout.CENTER);
        
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        addTextField = new JTextField(20);  // 20 columns wide
        addButton = new JButton("Add");

        addButton.addActionListener(e -> addNewPhone());
        
        addTextField.addActionListener(e -> addNewPhone());
        
        addPanel.add(new JLabel("New Phone:"));
        addPanel.add(addTextField);
        addPanel.add(addButton);
        
        add(addPanel, BorderLayout.SOUTH);
    }
    
    private void refreshEntries()
    {
        entriesPanel.removeAll();
        buttonGroup = new ButtonGroup();
        
        for (PhoneEntry phone : manager.getPhones())
        {
            // this one will create a row with just radio button
            EntryRowPanel row = new EntryRowPanel(phone, false);

            for (Component comp : row.getComponents())
            {
                if (comp instanceof JRadioButton)
                {
                    JRadioButton rb = (JRadioButton) comp;
                    buttonGroup.add(rb);

                    if (phone.isSelected())
                    {
                        rb.setSelected(true);
                    }

                    rb.addActionListener(e ->
                    {

                        for (PhoneEntry p : manager.getPhones())
                        {
                            p.setSelected(false);
                        }

                        phone.setSelected(true);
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

    private void addNewPhone()
    {
        String newPhone = addTextField.getText().trim();
        if (!newPhone.isEmpty())
        {
            manager.addPhone(new PhoneEntry(newPhone));

            refreshEntries();
            addTextField.setText("");  // Clear the text field
        }
    }

    public void refreshPanels()
    {
        refreshEntries();  // Calls the private method
    }
}