package frame4febmockpractice;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadFromXML {
	@Test
	public void readdata(XmlTest test)
	{
		String brow = test.getParameter("browser");
		String url = test.getParameter("url");
		System.out.println(brow);
		System.out.println(url);
	}

}
