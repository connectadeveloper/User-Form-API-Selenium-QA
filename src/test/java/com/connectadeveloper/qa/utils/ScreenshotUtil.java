package com.connectadeveloper.qa.utils;

import com.connectadeveloper.qa.constants.FrameworkConstants;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class ScreenshotUtil {
    private ScreenshotUtil() {}

    public static byte[] captureBytes(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    public static String saveScreenshot(WebDriver driver, String scenarioName) {
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String cleanName = scenarioName.replaceAll("[^a-zA-Z0-9-_]", "_");
        File destination = new File(FrameworkConstants.SCREENSHOT_PATH + cleanName + "_" + timestamp + ".png");
        destination.getParentFile().mkdirs();
        try {
            Files.copy(source.toPath(), destination.toPath());
            return destination.getAbsolutePath();
        } catch (IOException e) {
            throw new RuntimeException("Unable to save screenshot", e);
        }
    }
}
