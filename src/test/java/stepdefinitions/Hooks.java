package stepdefinitions;

import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	@Before
	public void open() {
		DriverSetup.setup();
	}
	
	@After
	public void closing() {
		DriverSetup.closedown();
	}
	
}
