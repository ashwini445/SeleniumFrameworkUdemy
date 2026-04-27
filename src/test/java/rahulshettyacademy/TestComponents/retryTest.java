package rahulshettyacademy.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class retryTest implements IRetryAnalyzer {
	//automatically runs again after a failure Test fails due to slow loading → retried → passes That’s a retry handling a flaky test
	int count=0;
	int maxTry=2;
	
	@Override
	public boolean retry(ITestResult result) {
		
		if(count<maxTry)
		{
			count++;
			return true;
		}
		return false;
	}

	
}
