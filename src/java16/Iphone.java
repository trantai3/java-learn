package java16;

public abstract class Iphone {
    public Contacts[] contacts = new Contacts[0];

    public abstract void insertContact(String name, String phone);

    public abstract void removeContact(String name);

    public abstract void updateContact(String name, String newPhone);

    public abstract void searchContact(String name);
}
