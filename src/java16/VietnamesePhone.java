package java16;

import java.util.Arrays;

public class VietnamesePhone extends Iphone {
    @Override
    public void insertContact(String name, String phone) {
        if (name == null || phone == null) {
            System.out.println("Du lieu khong hop le");
            return;
        }
        
        Contacts contact = new Contacts(phone, name);
        contacts = Arrays.copyOf(contacts, contacts.length + 1);
        contacts[contacts.length - 1] = contact;
    }

    @Override
    public void removeContact(String name) {
        for (int i = 0; i < contacts.length; i++) {
            if (contacts[i].getName().equals(name)) {
                for (int j = i;  j < contacts.length - 1; j++) {
                    contacts[j] =  contacts[j + 1];
                }
                contacts = Arrays.copyOf(contacts, contacts.length - 1);
                return;
            }
        }
    }

    @Override
    public void updateContact(String name, String newPhone) {
        for (Contacts contact : contacts) {
            if (contact.getName().equals(name)) {
                contact.setPhone(newPhone);
                return;
            }
        }
    }

    @Override
    public void searchContact(String name) {
        for (Contacts contact : contacts) {
            if (contact.getName().equals(name)) {
                System.out.println("name: " + contact.getName());
                System.out.println("phone: " + contact.getPhone());
            }
        }
    }
}
