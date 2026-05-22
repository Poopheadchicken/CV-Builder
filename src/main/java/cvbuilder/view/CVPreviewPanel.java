package cvbuilder.view;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.TitledBorder;

import cvbuilder.manager.ContactDataManager;
import cvbuilder.manager.UserDataManager;
import cvbuilder.model.AddressEntry;
import cvbuilder.model.TitleEntry;

public class CVPreviewPanel extends JPanel
{
    private JTextArea previewArea;
    private JButton generateButton;
    
    public CVPreviewPanel()
    {
        setLayout(new BorderLayout());
        setBorder(new TitledBorder("Custom CV Preview"));

        previewArea = new JTextArea();
        previewArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(previewArea);
        add(scrollPane, BorderLayout.CENTER);

        generateButton = new JButton("Generate CV Preview");
        generateButton.addActionListener(e -> generatePreview());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(generateButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void generatePreview()
    {
        UserDataManager userManager = UserDataManager.getInstance();
        ContactDataManager contactManager = ContactDataManager.getInstance();
        
        StringBuilder cv = new StringBuilder();

        cv.append("=== CV PREVIEW ===\n\n");

        cv.append("PERSONAL INFORMATION\n");
        cv.append("--------------------\n");
        
        if (TitleEntry.isGlobalInclude() && userManager.getSelectedTitle() != null)
        {
            cv.append(userManager.getSelectedTitle().getTitle()).append(" ");
        }
        
        // name
        if (userManager.getSelectedName() != null)
        {
            cv.append(userManager.getSelectedName().getName()).append("\n");
        }
        
        // email
        if (userManager.getSelectedEmail() != null)
        {
            cv.append(userManager.getSelectedEmail().getEmail()).append("\n");
        }


        //-------------------------------------------------------------------------
        //-------------------------------------------------------------------------
        //-------------------------------------------------------------------------
        //-------------------------------------------------------------------------
        //-------------------------------------------------------------------------


        cv.append("\nCONTACT INFORMATION\n");
        cv.append("---------------------\n");
        
        if (contactManager.getSelectedPhone() != null)
        {
            cv.append("Phone: ").append(contactManager.getSelectedPhone().getNumber()).append("\n");
        }
        
        if (AddressEntry.checkInclude() && contactManager.getSelectedAddress() != null)
        {
            cv.append("Address:\n");
            for (String line : contactManager.getSelectedAddress().getLines())
            {
                cv.append("  ").append(line).append("\n");
            }
        }

        previewArea.setText(cv.toString());
        System.out.println("Title include: " + TitleEntry.isGlobalInclude());
        System.out.println("Address include: " + AddressEntry.checkInclude());
        //checking if check is working via false and true values in the console
    }
}