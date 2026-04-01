package GUI;

import java.util.ArrayList;

public class PhonebookDirectory {
    private ArrayList <Contact> contactsInfo = new ArrayList<>();

    // sort by last name
    public void addContact(Contact c){
        contactsInfo.add(c);

        for (int i = 0; i < contactsInfo.size() - 1; i++) {
            for (int j = 0; j < contactsInfo.size() - 1 - i; j++) {
                if (contactsInfo.get(j).getLastName().compareToIgnoreCase(contactsInfo.get(j + 1).getLastName()) > 0) {
                    Contact temp = contactsInfo.get(j);
                    contactsInfo.set(j, contactsInfo.get(j + 1));
                    contactsInfo.set(j + 1, temp);
                }
            }
        }
    }

    public void deleteContact(int index){
        contactsInfo.remove(index);
    }

    public ArrayList<Contact> getAllContacts(){
        return contactsInfo;
    }
}
