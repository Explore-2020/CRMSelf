package ListenerUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerImplementationClass implements IRetryAnalyzer {

	int count = 0;
	int limitcount = 2; // setting the upper limit

	@Override
	public boolean retry(ITestResult result) {

		if (count < limitcount) {
			count++;
			return true;
			// achieving method recursion
		}

		return false;
	}

}
