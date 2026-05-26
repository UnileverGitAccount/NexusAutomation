package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{
	
	private int retryCount = 0;
    private static final int maxRetryCount = 2;

    

	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		if (retryCount < maxRetryCount) {
            retryCount++;
            
            System.out.println(
                    "Retrying test: " + result.getName() +
                    " | Retry attempt: " + retryCount +
                    " | Reason: " + result.getThrowable()
                );
            return true;
        }
		return false;
	}

}
