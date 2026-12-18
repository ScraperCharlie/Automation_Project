import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(Listenerimp.class)
public class Test1 extends BaseClass {
@Test
public void login() {
	System.out.println("Homepage dispalyed");
}
}
