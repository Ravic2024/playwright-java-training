package com.company.training.utils;

import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class AllureUtils {
    private AllureUtils() {}

    public static void attachPng(String name, byte[] bytes) {
        Allure.addAttachment(name, "image/png", new ByteArrayInputStream(bytes), ".png");
    }

    public static void attachFile(String name, Path path, String mimeType, String extension) {
        if (path == null || !Files.exists(path)) return;
        try {
            Allure.addAttachment(name, mimeType, Files.newInputStream(path), extension);
        } catch (IOException e) {
            System.err.println("Unable to attach " + path + ": " + e.getMessage());
        }
    }
}
