package genericUtility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility {
public int randomNumber(int number) {
	Random r = new Random();
	r.nextInt();
	return number;
}
public String calender(String patern) {
	DateTimeFormatter format= DateTimeFormatter.ofPattern(patern);
	return LocalDateTime.now().format(format);
}
}
