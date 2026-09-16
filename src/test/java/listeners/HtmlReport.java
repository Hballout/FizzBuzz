package listeners;
import org.testng.*; import org.testng.xml.XmlSuite;
import java.io.FileWriter; import java.util.List;
public class HtmlReport implements IReporter {
    @Override
    public void generateReport(
            List<XmlSuite> xmlSuites,
            List<ISuite> suites,
            String outputDirectory) {

        try (FileWriter writer =
                     new FileWriter("test-output/TestReport.html")) {

            writer.write("""
                <html>
                <body>

                <h2>Shahid Automation Test Report</h2>

                <table border="1" cellpadding="8">

                <tr>
                    <th>Test Case</th>
                    <th>Description</th>
                    <th>Execution Time</th>
                    <th>Status</th>
                    <th>Error Details</th>
                </tr>
                """);

            for (ISuite suite : suites) {

                for (ISuiteResult suiteResult :
                        suite.getResults().values()) {

                    ITestContext context =
                            suiteResult.getTestContext();

                    writeResults(writer, context.getPassedTests(),
                            "PASS"
                    );

                    writeResults(writer, context.getFailedTests(),
                            "FAIL"
                    );
                }
            }

            writer.write(
                    "</table></body></html>"
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    private void writeResults(
            FileWriter writer,
            IResultMap results,
            String status
    ) throws Exception {

        for (ITestResult result : results.getAllResults()) {
            long time =
                    result.getEndMillis() - result.getStartMillis();

            String error = "-";

            if (result.getThrowable() != null) {
                error = result.getThrowable().toString();
            }

            writer.write(
                    "<tr>" +

                            "<td>" +
                            result.getMethod()
                                    .getMethodName() +
                            "</td>" +

                            "<td>" +
                            result.getMethod()
                                    .getDescription() +
                            "</td>" +

                            "<td>" +
                            time +
                            " ms</td>" +

                            "<td>" +
                            status +
                            "</td>" +

                            "<td>" +
                            error +
                            "</td>" +

                            "</tr>"
            );
        }
    }
}