package ru.iteco.fmhandroid.ui.utils;

import android.graphics.Bitmap;

import androidx.test.runner.screenshot.Screenshot;
import io.qameta.allure.kotlin.Attachment;

import java.io.ByteArrayOutputStream;

public class AllureScreenshot {

    @Attachment(value = "Screenshot on failure", type = "image/png")
    public static byte[] makeScreenshot() {
        try {
            Bitmap bitmap = Screenshot.capture().getBitmap();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
            return stream.toByteArray();
        } catch (Exception e) {
            return new byte[0];
        }
    }
}