
package uri.uri;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class infopo {

    private static final int CONNECT_TIMEOUT_MS = 10_000;
    private static final int READ_TIMEOUT_MS = 10_000;

    public static void infor(URL url) throws URISyntaxException, IOException {
        printInfo(url);
    }

    public static void printInfo(URL url) throws URISyntaxException, IOException {
        if (url == null) {
            throw new IllegalArgumentException("URL must not be null");
        }

        URI uri = url.toURI();
        String scheme = uri.getScheme();
        if (scheme == null
                || (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https"))) {
            throw new IllegalArgumentException("Only HTTP and HTTPS URLs are supported");
        }

        HttpURLConnection connection = openConnection(url, "HEAD");

        try {
            int responseCode = connection.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_BAD_METHOD
                    || responseCode == HttpURLConnection.HTTP_NOT_IMPLEMENTED) {
                connection.disconnect();
                connection = openConnection(url, "GET");
                responseCode = connection.getResponseCode();
            }

            System.out.println("URL information");
            System.out.println("  Authority: " + value(uri.getAuthority()));
            System.out.println("  Fragment: " + value(uri.getFragment()));
            System.out.println("  Host: " + value(uri.getHost()));
            System.out.println("  Path: " + value(uri.getPath()));
            System.out.println("  Port: " + (uri.getPort() == -1 ? "default" : uri.getPort()));
            System.out.println("  Query: " + value(uri.getQuery()));
            System.out.println("  Scheme: " + value(scheme));
            System.out.println("  Scheme-specific part: " + value(uri.getSchemeSpecificPart()));
            System.out.println("  User info: " + value(uri.getUserInfo()));
            System.out.println("  Absolute: " + uri.isAbsolute());
            System.out.println("  Opaque: " + uri.isOpaque());

            System.out.println("\nHTTP response");
            System.out.println("  Request method: " + connection.getRequestMethod());
            System.out.println("  Final URL: " + connection.getURL());
            System.out.println("  Response code: " + responseCode);
            System.out.println("  Response message: " + value(connection.getResponseMessage()));
            printConnectionHeader(connection);

            System.out.println("\nResponse headers");
            printHeaders(connection.getHeaderFields());
        } finally {
            connection.disconnect();
        }
    }

    private static void printConnectionHeader(URLConnection connection) {
        System.out.println("  Content type: " + value(connection.getContentType()));
        System.out.println("  Content encoding: " + value(connection.getContentEncoding()));
        System.out.println("  Content length: " + formatLength(connection.getContentLength()));
        System.out.println("  Date: " + formatTime(connection.getDate()));
        System.out.println("  Last modified: " + formatTime(connection.getLastModified()));
        System.out.println("  Expiration: " + formatTime(connection.getExpiration()));
        System.out.println("  Connect timeout: " + (connection.getConnectTimeout() == 0
                ? "no timeout" : connection.getConnectTimeout() + " ms"));
        System.out.println("  Read timeout: " + (connection.getReadTimeout() == 0
                ? "no timeout" : connection.getReadTimeout() + " ms"));
    }

    private static void printHeaders(Map<String, List<String>> headers) {
        for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
            String name = entry.getKey();
            if (name != null) {
                System.out.println("  " + name + ": " + String.join(", ", entry.getValue()));
            }
        }
    }

    private static HttpURLConnection openConnection(URL url, String method) throws IOException {
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setConnectTimeout(CONNECT_TIMEOUT_MS);
        connection.setReadTimeout(READ_TIMEOUT_MS);
        connection.setInstanceFollowRedirects(true);
        connection.setRequestMethod(method);
        return connection;
    }

    private static String formatTime(long milliseconds) {
        if (milliseconds <= 0) {
            return "not available";
        }
        return DateTimeFormatter.RFC_1123_DATE_TIME
                .withLocale(Locale.ENGLISH)
                .withZone(ZoneOffset.UTC)
                .format(Instant.ofEpochMilli(milliseconds));
    }

    private static String formatLength(int length) {
        return length >= 0 ? length + " bytes" : "not available";
    }

    private static String value(String value) {
        return value == null || value.isEmpty() ? "not available" : value;
    }
}
