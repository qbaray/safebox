package com.safebox.mbl.config;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class AppConfig {

    private static AppConfig instance;
    private static  final String PROP_LINE_SEPARATOR = "\"|\"";
    public static final String APP_URL_PROP = "app.url";
    private final static String FILE_URL =
            "https://api.bitbucket.org/2.0/repositories/qbaray/safebox/src/master/legacy/safebox/src/main/webapp/resources/config/app.properties";

    private AppConfig() {}

    public static AppConfig getInstance() {
        if(instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public Map<String, String> loadCloudProperties() throws IOException {
        final Map<String, String> props = new HashMap<>();
        final URL repositoryUrl = new URL(FILE_URL);
        final HttpURLConnection connection = (HttpURLConnection) repositoryUrl.openConnection();
        String encodedCredentials = "";
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            encodedCredentials = Base64.getEncoder().encodeToString(("qbaray:6yYjX5Qcuc63xkdqczQQ").getBytes("UTF-8"));
        }
        connection.addRequestProperty("Authorization", "Basic "+ encodedCredentials);
        connection.setRequestMethod("GET");
        connection.connect();
        System.out.println(connection.getResponseCode()+" "+connection.getResponseMessage());
        final InputStream connectionDataStream = connection.getInputStream();
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
            final String connectionStreamData = new BufferedReader(
                    new InputStreamReader(connectionDataStream, StandardCharsets.UTF_8))
                    .lines()
                    .collect(Collectors.joining(PROP_LINE_SEPARATOR));
            if(connectionStreamData != null && !connectionStreamData.isEmpty()) {
                final String[] aLines = connectionStreamData.split(PROP_LINE_SEPARATOR);
                for(String l: aLines) {
                    final int equalPos = l.indexOf("=");
                    if(equalPos > 0) {
                        final String key = l.substring(0, equalPos).trim();
                        final String value = l.substring(equalPos + 1).trim();
                        props.put(key, value);
                    }
                }
            }
        }
        return props;
    }
}
