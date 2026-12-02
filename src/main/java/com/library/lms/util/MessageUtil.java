package com.library.lms.util;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class MessageUtil {

    private static final String DEFAULT_LOCALE = "en";
    private static final Map<String, Properties> ERROR_PROPS = new HashMap<>();
    private static final Map<String, Properties> SUCCESS_PROPS = new HashMap<>();

    static {
        loadLocale("en", "error_en.properties", "success_en.properties");
        loadLocale("ne", "error_ne.properties", "success_ne.properties");
    }

    private static void loadLocale(String lang, String errorFile, String successFile) {
        Properties errorProps = new Properties();
        Properties successProps = new Properties();
        try (InputStream errorStream = MessageUtil.class.getClassLoader().getResourceAsStream(errorFile);
             InputStream successStream = MessageUtil.class.getClassLoader().getResourceAsStream(successFile)) {
            if (errorStream != null) {
                errorProps.load(new InputStreamReader(errorStream, StandardCharsets.UTF_8));
            }
            if (successStream != null) {
                successProps.load(new InputStreamReader(successStream, StandardCharsets.UTF_8));
            }
        } catch (Exception ex) {
            throw new RuntimeException("Failed to load message bundles for locale: " + lang, ex);
        }
        ERROR_PROPS.put(lang, errorProps);
        SUCCESS_PROPS.put(lang, successProps);
    }

    private MessageUtil() {
    }

    private static Properties currentErrorProps() {
        String lang = LocaleContextHolder.getLocale().getLanguage();
        return ERROR_PROPS.getOrDefault(lang, ERROR_PROPS.get(DEFAULT_LOCALE));
    }

    private static Properties currentSuccessProps() {
        String lang = LocaleContextHolder.getLocale().getLanguage();
        return SUCCESS_PROPS.getOrDefault(lang, SUCCESS_PROPS.get(DEFAULT_LOCALE));
    }

    public static String getSuccessMessage(String code) {
        return currentSuccessProps().getProperty(code, code);
    }

    public static String getErrorMessage(String code, Object... args) {
        String raw = currentErrorProps().getProperty(code, "500:Unresolvable error code: " + code);
        String template = raw.substring(raw.indexOf(':') + 1);
        for (int i = 0; i < args.length; i++) {
            template = template.replace("{" + i + "}", String.valueOf(args[i]));
        }
        return template;
    }

    public static HttpStatus getErrorStatus(String code) {
        String raw = currentErrorProps().getProperty(code, "500:Unresolvable error code: " + code);
        int statusCode = Integer.parseInt(raw.substring(0, raw.indexOf(':')));
        return HttpStatus.valueOf(statusCode);
    }
}