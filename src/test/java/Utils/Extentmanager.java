package Utils;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Extentmanager {

    private static ExtentReports extent;

    public static ExtentReports getExtentReport() {

        if (extent == null) {

            String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss")
                    .format(new Date());

            String reportPath = System.getProperty("user.dir")
                    + "/test-output/Extentreports/ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setReportName("Cucumber Automation Report");
            spark.config().setDocumentTitle("Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Tester", "Sai");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Framework", "Cucumber + Selenium");
        }
        return extent;
    }
}
