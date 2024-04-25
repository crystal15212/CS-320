package Contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ContactServiceTest {
	
	@ParameterizedTest
	@CsvSource(value ="ID 00")
	void ReturnTrueWhenNewContactIDEntered(String contactID) {
		
		Boolean expected = true;
		
		Boolean actual = ContactService.contactIDisUnique(contactID);
		
		assertEquals(expected, actual);
		
	}
	
	@ParameterizedTest
	@CsvSource(value ="ID 01")
	void LocateContactLocatedWhenCorrectContactIDEntered(String contactID) {
		
		
		Contact expected = ContactService.contact1;
	
		Contact actual = ContactService.locateContact(contactID);
		
		assertEquals(expected, actual);
		
	}
	
	@Test
	void AddContactWhenNewContactIDEntered() {
		
		Contact contactTest = new Contact("ID 04", "John", "Smith", "777777777", "Wallaby Way Sydney Australia");
		int expected = 1;
		
		int actual = ContactService.addContact(contactTest);
		
		assertEquals(expected, actual);
	}
	
	
	@ParameterizedTest
	@CsvSource(value ="ID 03")
	void DeleteContactWhenCorrectContactIDEntered(String contactID){
		
		int expected = 1;
		
		int actual = ContactService.deleteContact(contactID);
		
		assertEquals(expected, actual);
		
	}



	@ParameterizedTest
	@CsvSource(value ="ID 02")
	void UpdateContactWhenCorrectContactIDEntered(String contactID) {
		
		int expected = 1;
		
		int actual = ContactService.updateContact("ID 02", "Keanu", "Reeves", "999999999", "WOAH Radical Ave");
	
		assertEquals(expected, actual);
		
	}
}
