  import org.testng.annotations.Test;

public class TestNg {
@Test(priority = 1)
public void logout() {
	System.out.println("Logout");
}
@Test(priority = 0,dependsOnMethods = "logout")
public void homePage() {
	
	System.out.println("Homepage");
} 
}
