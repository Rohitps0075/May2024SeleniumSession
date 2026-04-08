package SeleniumSessions;

public class LaunchBrowser_Using_utils {

	public static void main(String[] args) {
		
		
		BrowserUtil br=new BrowserUtil();
		// launch browser
		br.initilizeBrowser("opera");
		// enter the url
		br.luanchURL("https://www.google.com");
		
		// will give the title of the page
		String title=br.getPageTitle();
		if (title.contains("Google"))
		{
			System.out.println("title is pass");
		}
		else
		{
			System.out.println("title is fail");
		}
		System.out.println(title);
		
		//to get the page url
		System.out.println(br.getPageURL());
		
		br.quitBrowser();
	}

}
