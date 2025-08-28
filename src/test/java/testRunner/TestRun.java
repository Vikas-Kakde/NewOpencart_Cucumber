package testRunner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;
import static org.junit.platform.launcher.LauncherConstants.DRY_RUN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")   // looks for /src/test/resources/features
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepDefinitions")
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:test-output/cucumber-report.html, json:test-output/cucumber.json"
      )
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "@sanity"
)
@ConfigurationParameter(
        key = DRY_RUN_PROPERTY_NAME,
        value = "true"   // ✅ Enable dry run
)
public class TestRun {
}
