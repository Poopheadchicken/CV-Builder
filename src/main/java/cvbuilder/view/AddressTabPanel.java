package cvbuilder.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;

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

import cvbuilder.manager.ContactDataManager;
import cvbuilder.model.AddressEntry;

public class AddressTabPanel extends JPanel
{
    private ContactDataManager manager;
    private ButtonGroup buttonGroup;
    private JPanel entriesPanel;
    private JCheckBox checkBox;
    private JTextField addTextField;  // adding new name
    private JButton addButton;
    
    public AddressTabPanel()
    {
        manager = ContactDataManager.getInstance();
        buttonGroup = new ButtonGroup();
        
        setLayout(new BorderLayout());
        setBorder(new TitledBorder("Address"));

        // check box of include for cv
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        checkBox = new JCheckBox("Include Address in CV");
        checkBox.setSelected(AddressEntry.checkInclude());
        
        //
        checkBox.addActionListener(e ->
        {
            AddressEntry.setCheckInclude(checkBox.isSelected());
            System.out.println("Address section include: " + checkBox.isSelected());
        });
        
        topPanel.add(checkBox);
        add(topPanel, BorderLayout.NORTH);
        // =====================================

        entriesPanel = new JPanel();
        entriesPanel.setLayout(new BoxLayout(entriesPanel, BoxLayout.Y_AXIS));

        refreshEntries();

        JScrollPane scrollPane = new JScrollPane(entriesPanel);
        add(scrollPane, BorderLayout.CENTER);
        
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        addTextField = new JTextField(20);
        addButton = new JButton("Add");

        
        addButton.addActionListener(e -> addNewAddress());
        addTextField.addActionListener(e -> addNewAddress());
        
        addPanel.add(new JLabel("New Address:"));
        addPanel.add(addTextField);
        addPanel.add(addButton);
        add(addPanel, BorderLayout.SOUTH);
    }
    
    private void refreshEntries()
    {
        entriesPanel.removeAll();
        buttonGroup = new ButtonGroup();
        
        // takes the addresses and loops through them whilst creating a new row with buttons
        for (AddressEntry address : manager.getAddresses())
        {
            // this one will create a row with just radio button
            EntryRowPanel row = new EntryRowPanel(address, false);

            for (Component comp : row.getComponents())
            {
                if (comp instanceof JRadioButton)
                {
                    JRadioButton rb = (JRadioButton) comp;
                    buttonGroup.add(rb);

                    if (address.isSelected())
                    {
                        rb.setSelected(true);
                    }

                    rb.addActionListener(e ->
                    {
                        for (AddressEntry a : manager.getAddresses())
                        {
                            a.setSelected(false);
                        }
                        address.setSelected(true);
                    });
                    
                    break;
                }
            }
            
            entriesPanel.add(row);
        }
        
        entriesPanel.revalidate();
        entriesPanel.repaint();
    }

    private void addNewAddress()
    {
        String newAddress = addTextField.getText().trim();
        if (!newAddress.isEmpty())
        {
            manager.addAddress(new AddressEntry(newAddress));
            refreshEntries();
            addTextField.setText("");  // Clear the text field
        }
    }

    public void refreshPanels()
    {
        refreshEntries();  // Calls the private method
    }
}