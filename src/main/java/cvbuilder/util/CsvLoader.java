package cvbuilder.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import cvbuilder.manager.ContactDataManager;
import cvbuilder.manager.UserDataManager;
import cvbuilder.model.AddressEntry;
import cvbuilder.model.EmailEntry;
import cvbuilder.model.NameEntry;
import cvbuilder.model.PhoneEntry;
import cvbuilder.model.TitleEntry;

public class CsvLoader
{
    
    public static void loadFromFile(String filepath)
    {
        UserDataManager userManager = UserDataManager.getInstance();
        ContactDataManager contactManager = ContactDataManager.getInstance();
        
        // clears previous data before loading new data
        userManager.clearAll();
        contactManager.clearAll();
        
        // this method reads the CSV file line by line, splits it into parts and adds the data to the its managers
        try (BufferedReader br = new BufferedReader(new FileReader(filepath)))
        {
            String line;
            br.readLine(); // skip header
            
            int lineCount = 0;

            // reads each line
            while ((line = br.readLine()) != null)
            {
                lineCount++;
                String[] parts = line.split(",");
                if (parts.length < 3) continue;
                
                String section = parts[0].trim();
                String subSection = parts[1].trim();
                
                // this loop starts from the 2nd line of the data which contains the values we need
                for (int i = 2; i < parts.length; i++)
                {
                    String value = parts[i].trim();
                    if (value.isEmpty()) continue;
                    
                    if ("User".equals(section))
                    {
                        // as it starts from the 2nd coploum it reads if its name it adds the name values
                        // which is in the same row into thte addname method and so on for the other values
                        // and so on with the other ones
                        switch (subSection)
                        {
                            case "Name":
                                userManager.addName(new NameEntry(value));
                                System.out.println("Added Name: " + value);
                                break;
                            case "Title":
                                userManager.addTitle(new TitleEntry(value));
                                System.out.println("Added Title: " + value);
                                break;
                            case "Email":
                                userManager.addEmail(new EmailEntry(value));
                                System.out.println("Added Email: " + value);
                                break;
                        }
                    }
                    else if ("Contact Information".equals(section))
                    {
                        switch (subSection)
                        {
                            case "Phone":
                                contactManager.addPhone(new PhoneEntry(value));
                                System.out.println("Added Phone: " + value);
                                break;
                            case "Address":
                                contactManager.addAddress(new AddressEntry(value));
                                System.out.println("Added Address: " + value);
                                break;
                        }
                    }
                }
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}