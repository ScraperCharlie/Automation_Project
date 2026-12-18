

	
	
	
	


import genericUtility.FileUtility;

	public class Fetchingdatafrompropertyfile {

	public static void main(String[] args) throws Exception {
	// FileInputStream fis=new FileInputStream("D:\\Selenium.properties");  //connect
	// Properties p=new Properties();  //create an empty object.  it follows map-like structure, therefore it takes key:value pair
	// p.load(fis);  //load the data
	// System.out.println(p);
	// String URL=p.getProperty("Url"); //read or fetch  //getProperty() → get a value using a key
	// System.out.println(URL);
	// WebDriver driver=new ChromeDriver();
	// driver.get(URL);



	//Reading the data from properties file


	FileUtility putil=new FileUtility();
	String URL=putil.getDataFromProperties("url");
	String EMAIL=putil.getDataFromProperties("userName");
	String PWD=putil.getDataFromProperties("passWord");

	System.out.println(URL);
	System.out.println(EMAIL);
	System.out.println(PWD);


	//Writing data to properties file



	}

	}

