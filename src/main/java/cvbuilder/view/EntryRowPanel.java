package cvbuilder.view;

import java.awt.FlowLayout;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import cvbuilder.manager.ContactDataManager;
import cvbuilder.manager.UserDataManager;
import cvbuilder.model.AddressEntry;
import cvbuilder.model.EmailEntry;
import cvbuilder.model.NameEntry;
import cvbuilder.model.PhoneEntry;
import cvbuilder.model.TitleEntry;

public class EntryRowPanel extends JPanel implements ActionListener
{
    private JRadioButton radioButton;
    private Object entry;
    private JButton editButton;
    private JButton deleteButton;
    
    public EntryRowPanel(Object entry, boolean hasInclude)
    {
        this.entry = entry;
        
        setLayout(new FlowLayout(FlowLayout.CENTER, 2, 2));
        
        String displayText = getDisplayText(entry);
        radioButton = new JRadioButton(displayText);

        setSelectedState();

        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        editButton.addActionListener(this);
        deleteButton.addActionListener(this);

        add(radioButton);
        add(editButton);
        add(deleteButton);
    }

    private void setSelectedState()
    {
        if (entry instanceof NameEntry) {radioButton.setSelected(((NameEntry) entry).isSelected());}
        else if (entry instanceof TitleEntry) {radioButton.setSelected(((TitleEntry) entry).isSelected());}
        else if (entry instanceof EmailEntry) {radioButton.setSelected(((EmailEntry) entry).isSelected());}
        else if (entry instanceof PhoneEntry) {radioButton.setSelected(((PhoneEntry) entry).isSelected());}
        else if (entry instanceof AddressEntry) {radioButton.setSelected(((AddressEntry) entry).isSelected());}
    }
    
    private String getDisplayText(Object entry)
    {
        if (entry instanceof NameEntry) return ((NameEntry) entry).getName();
        if (entry instanceof TitleEntry) return ((TitleEntry) entry).getTitle();
        if (entry instanceof EmailEntry) return ((EmailEntry) entry).getEmail();
        if (entry instanceof PhoneEntry) return ((PhoneEntry) entry).getNumber();
        if (entry instanceof AddressEntry) return ((AddressEntry) entry).toString();
        return entry.toString();
    }
    
    public JRadioButton getRadioButton()
    {
        return radioButton;
    }

    @Override

    public void actionPerformed(java.awt.event.ActionEvent e)
    {
        if (e.getSource() == editButton)
        {
            handleEdit();
        }
        else if (e.getSource() == deleteButton)
        {
            handleDelete();
        }
    }

    private void handleEdit()
    {
        String currentValue = getDisplayText(entry);
        String newValue = JOptionPane.showInputDialog(this, "Enter new text: ", currentValue);

        if (newValue != null && !newValue.trim().isEmpty())
        {
            if (entry instanceof NameEntry) ((NameEntry) entry).setName(newValue);
            else if (entry instanceof TitleEntry) ((TitleEntry) entry).setTitle(newValue);
            else if (entry instanceof EmailEntry) ((EmailEntry) entry).setEmail(newValue);
            else if (entry instanceof PhoneEntry) ((PhoneEntry) entry).setNumber(newValue);
            else if (entry instanceof AddressEntry) ((AddressEntry) entry).setAddress(newValue);

            radioButton.setText(newValue);
        }
    }

    private void handleDelete()
    {
        int result = JOptionPane.showConfirmDialog(this, "Delete entry?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION)
        {
            if (entry instanceof NameEntry) UserDataManager.getInstance().removeName((NameEntry) entry);
            else if (entry instanceof TitleEntry) UserDataManager.getInstance().removeTitle((TitleEntry) entry);
            else if (entry instanceof EmailEntry) UserDataManager.getInstance().removeEmail((EmailEntry) entry);
            else if (entry instanceof PhoneEntry) ContactDataManager.getInstance().removePhone((PhoneEntry) entry);
            else if (entry instanceof AddressEntry) ContactDataManager.getInstance().removeAddress((AddressEntry) entry);

            JPanel parent = (JPanel) this.getParent();
            parent.remove(this);
            parent.revalidate();
            parent.repaint();
        }
    }
}