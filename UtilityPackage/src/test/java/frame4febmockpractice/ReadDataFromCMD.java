package frame4febmockpractice;

import org.testng.annotations.Test;

public class ReadDataFromCMD {
//	public static void main(String[] args) {
//		System.out.println(args.length);
//		
//	}
	
	@Test
	public void run()
	{
		String browser = System.getProperty("browser");
		System.out.println(browser);
	}

}
