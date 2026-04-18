package runner;

import com.intuit.karate.junit5.Karate;

public class TestRunnerDemo {

	
	
	@Karate.Test
	Karate karateRequest() {
		return Karate.run("classpath:KarateTestCase/KarateRequestTC.feature").relativeTo(getClass());

	}
}
