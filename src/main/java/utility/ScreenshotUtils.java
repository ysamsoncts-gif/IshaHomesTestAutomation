package utility;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {
    public static String takeScreenshot(WebDriver driver, String fileNamePrefix) {
        try {
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String folder = "screenshots";
            Files.createDirectories(Path.of(folder));

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String filePath = folder + File.separator + fileNamePrefix + "_" + time + ".png";
            Files.copy(src.toPath(), Path.of(filePath));
            return filePath;
        } catch (Exception e) {
            return null;
        }
    }
}