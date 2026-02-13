package ListnerUtitlity;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryImpClass  implements IRetryAnalyzer{

	int count=0;
	int retrycount=5;
	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		if(count<retrycount)
		{
			count++;
			System.out.println(count);
			return true;
		}
		return false;
	}

}
