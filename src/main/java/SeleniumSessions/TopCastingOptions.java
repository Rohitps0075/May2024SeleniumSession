package SeleniumSessions;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TopCastingOptions {

	public static void main(String[] args) {

/*		Selenium Architecuture
 * we have 3 imp parts-- client/script, server, browser
 *when we send the request from the client to server the will be a http request and this will json wire protocol
 *from the server the request will be stent to the browser to perform certain operations
 *the browser will send back the http responace bak to server and server to client in the form of o/p
 *
 *upto selenium 2 the exe fiels are provided by the selenium team but they started the compatibility issue so then from selenium 3 on wards the 
 *exec files are started provided by the vendors itself.
 *
 *upto selenium 2 and 3 the selenium use the send the http request which follows json wire protocol, but these are not as per the standards.
 *so from selenium 4 onwards the selenium started to send the http request and responce which follows W3c webdriver protocol
 *W3C-->world wide web consortium
 *
 * and upto selenium4 to 4.5 we use ti use syste.setproperty to specify the driver location
 * but from selenium 4.6 onward the selenium manager started taking of these actions, no need to download the exe files selenium manage will take of these
 * 
 * downloaded driver will be saved in cache folder.
 * 
 * 
 * 
 * 
 * Top casting Option
 * 
 * 
 * 
 * 		       I	Search Context
 * 						^
 * 				I	WebDriver
 * 						^
 * 
 * 				C	Remote WebDriver
 * 						^
 * 				    /           \
 * 				   /             \
 * 				  /	              \
 * 		C- ChromiumDriver          C- Fire fox or Safari or Opera
 *  	   /    \
 * 	      /      \
 *       /	      \
 *    edge        Chrome
 */
		
		
		//1 valid but it is only for Chrome or any specifie browsers
		ChromeDriver driver=new ChromeDriver();
		
		
		//2 Valid and recommended --> for Local
		WebDriver driver2=new ChromeDriver();
		
		
		//3 valid and recommended only for remote machines i.e. cloud aws etc
	//	WebDriver driver3= new RemoteWebDriver(remoteAddress, Capabilites);
		
		//4 valid but not recommended because we can have only 2 browsers i.e. chrome and edge
		ChromiumDriver driver4= new ChromeDriver();
						driver4=new EdgeDriver();
		
		//5 valid and recommended
		RemoteWebDriver driver5=new ChromeDriver();
		
		
		//6 valid but we can access only 2 methods i.e. FE and FE's
		SearchContext driver6=new ChromeDriver();
		
		//7 valid but we can access only 2 methods i.e. FE and FE's
		//SearchContext driver7= new RemoteWebDriver(null, null)
		
		
		/*
		 * Note
		 * in the market only option 2 and 3 are popular
		 * 
		 * option 2 because the we usually prefer the interface top casting so there will be no harm
		 * and we can achive 100% abstraction
		 * option3 because it is used for remote machines like cloud AWS etc with help of seleium grid
		 */
		

	}

}
