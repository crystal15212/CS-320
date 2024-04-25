package Contact;

import java.util.ArrayList;
import java.util.Arrays;


public class ContactService {

	static Contact contact1 = new Contact("ID 01", "Crystal", "Sears", "3302574647", "190 Briarcliff Ave");
	static Contact contact2 = new Contact("ID 02", "Keanu", "Reeves", "999999999", "WOAH Radical Ave");
	static Contact contact3 = new Contact("ID 03", "Jake", "Gyllanhall", "888888888", "Best Actor Ave");
	static ArrayList <Contact> contacts = new ArrayList<>(Arrays.asList(contact1, contact2, contact3));
	
	 
	 
	 //check if the contact is unique or not
	 public static boolean contactIDisUnique (String contactID){
	        //loop over the contact list, if one of the contact object has the ID, return false; else, return true.
	        for (Contact eachContact:contacts) {
	        	if(eachContact.getContactID().equals(contactID)) {
	        		return false;
	        	}
	        }
			return true; 
	    }
	 public static Contact locateContact (String contactID) {
		 for (Contact eachContact:contacts) {
	        	if(eachContact.getContactID().equals(contactID)) {
	        		return eachContact;
	        	}
		 }
		return null;
	 }

	 public static int addContact(Contact contact){
		if (contactIDisUnique(contact.getContactID())) {
			contacts.add(contact);
			System.out.println("This contact has been added!");
			return 1;
		} else {
			
			return 0;
		}
	 }
	 
	 public static int deleteContact(String contactID) {
		 if (!contactIDisUnique(contactID)) {
			 Contact contactToDelete = locateContact(contactID);
			 contacts.remove(contactToDelete);
			 System.out.println("This contact has been deleted!");
			 return 1;
		 }else {
			 return 0;
		 }
	 }
	 
	 
	 public static int updateContact(String contactID, String firstName, String lastName, String phoneNumber, String address) {
		 if (!contactIDisUnique(contactID)) {
			 Contact contactToUpdate = locateContact(contactID);
			 contactToUpdate.setFirstName(firstName);
			 contactToUpdate.setLastName(lastName);
			 contactToUpdate.setphoneNumber(phoneNumber);
			 contactToUpdate.setAddress(address);
			 System.out.println("This contact has been updated!");
			 return 1;
		 }
		 return 0;
	 }
	 







}
