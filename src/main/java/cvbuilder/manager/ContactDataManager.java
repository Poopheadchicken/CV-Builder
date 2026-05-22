package cvbuilder.manager;

import java.util.ArrayList;
import java.util.List;

import cvbuilder.model.AddressEntry;
import cvbuilder.model.PhoneEntry;

public class ContactDataManager
{
    // this manager holds both the phone and address data
    private List<PhoneEntry> phones;
    private List<AddressEntry> addresses;
    private static ContactDataManager instance;
    
    // private constructor for singleton pattern
    // singleton ensures that all parts of the app use the same data manager instance
    private ContactDataManager()
    {
        phones = new ArrayList<>();
        addresses = new ArrayList<>();
    }
    
    // public method to get the singleton instance
    public static ContactDataManager getInstance()
    {
        if (instance == null)
        {
            instance = new ContactDataManager();
        }
        return instance;
    }

    public void addPhone(PhoneEntry phone) { phones.add(phone); }
    public void removePhone(PhoneEntry phone) { phones.remove(phone); }
    public List<PhoneEntry> getPhones() { return phones; }

    //
    public PhoneEntry getSelectedPhone()
    {
        for (PhoneEntry phone : phones)
            {
            if (phone.isSelected()) return phone;
        }
        return null;
    }
    
    public void addAddress(AddressEntry address) { addresses.add(address); }
    public void removeAddress(AddressEntry address) { addresses.remove(address); }
    public List<AddressEntry> getAddresses() { return addresses; }

    public AddressEntry getSelectedAddress()
    {
        for (AddressEntry address : addresses)
            {
            if (address.isSelected()) return address;
        }
        return null;
    }
    
    public void clearAll()
    {
        phones.clear();
        addresses.clear();
    }
}