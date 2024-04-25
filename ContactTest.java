package Contact;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ContactTest {
	
	@Test
	public void testContact() {
		 
		//10 characters in ID, First Name, Last Name, and phone number 
		//30 characters of address
		Contact contact = new Contact("ID_0000000", "Penelope", "Garcia", "9119119110", "The Pentagon Because She Rules");
		assertTrue(contact.getContactID().equals("ID_0000000"));
		assertTrue(contact.getFirstName().equals("Penelope"));
		assertTrue(contact.getLastName().equals("Garcia"));
		assertTrue(contact.getphoneNumber().equals("9119119110"));
		assertTrue(contact.getAddress().equals("The Pentagon Because She Rules"));
		 
	}
	 
	@Test
	public void testContactWhenIDNullORTooLong()  {

		//ID has 11 characters
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Contact("ID_00000000", "Penelope", "Garcia", "9119119110", "The Pentagon Because She Rules");
        });
        
        // ID is null
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null , "Penelope", "Garcia", "9119119110", "The Pentagon Because She Rules");
        });
	}
	
	@Test
	public void testContactWhenFirstNameNullandTooLong()  {
		
		//First Name has 11 characters
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Contact("ID_0000000", "Penelopeeee", "Garcia", "9119119110", "The Pentagon Because She Rules");
        });
        
        // First Name is null
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	 new Contact("ID_0000000", null , "Garcia", "9119119110", "The Pentagon Because She Rules");
        });
	}
	
	@Test
	public void testContact_WhenLastNameNullandTooLong()  {
		
		//Last Name has 11 characters
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Contact("ID_0000000", "Penelope", "Garciaaaaaa", "9119119110", "The Pentagon Because She Rules");
        });
        
        // Last Name is null
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("ID_0000000", "Penelope", null , "9119119110", "The Pentagon Because She Rules");
        });
	}
	
	@Test
	public void testContact_WhenPhoneNumNullandTooLong()  {
		
		//Phone Number in 11 digits
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Contact("ID_0000000", "Penelope", "Garcia", "91191191100", "The Pentagon Because She Rules");
        });
        
        // Phone Number  is null
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("ID_0000000", "Penelope", "Garcia" , null, "The Pentagon Because She Rules");
        });
	}

	@Test
	public void testContact_WhenAddressNullandTooLong()  {
		
		//Address has 31 digits
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Contact("ID_0000000", "Penelope", "Garcia", "9119119110", "The Pentagon Because She Rules!");
        });
        
        // Address Number is null
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("ID_0000000", "Penelope", "Garcia", "9119119110", null);
        });
	}
	
	@Test
	public void testSetters_WhenNullParameters() {
		Contact contact = new Contact();
		
		//test set first name to be null 
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact.setFirstName(null);	});
	
		// test set last name to be null
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact.setLastName(null);});	
		
		// test set phone number to be null
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact.setphoneNumber(null);});
		
		// test set address to be null
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			contact.setAddress(null);});
	}
	
	@Test
	public void testSetters_WhenParametersTooLong() {
		Contact contact = new Contact();
		
				//test set first name too long (11 characters)
				Assertions.assertThrows(IllegalArgumentException.class, () -> {
					contact.setFirstName("Penelopeeee");	});
			
				// test set last name too long (11 characters)
				Assertions.assertThrows(IllegalArgumentException.class, () -> {
					contact.setLastName("Garciaaaaaa");});	
				
				// test set phone number too long(11 characters)
				Assertions.assertThrows(IllegalArgumentException.class, () -> {
					contact.setphoneNumber("91191191100");});
			
				// test set address too long (31 characters)
				
				Assertions.assertThrows(IllegalArgumentException.class, () -> {
					contact.setAddress("The Pentagon Because She Rules!");});
		
	}

	@Test
	public void testSetters_WhenGoodParameters() {
		
		Contact contact = new Contact("ID_0000000", "Penelope", "Garcia", "9119119110", "The Pentagon Because She Rules");
		
		contact.setFirstName("Penelope");
		contact.setLastName("Garcia");
		contact.setphoneNumber("9119119110");
		contact.setAddress("The Pentagon Because She Rules");
	
		assertAll(
				()-> assertTrue(contact.getFirstName().equals("Penelope")), 
				()-> assertTrue(contact.getLastName().equals("Garcia")), 
				()-> assertTrue(contact.getphoneNumber().equals("9119119110")), 
				()-> assertTrue(contact.getAddress().equals("The Pentagon Because She Rules"))
		);
		
	}


}

