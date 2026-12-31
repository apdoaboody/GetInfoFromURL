
package uri.uri;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Scanner;

public class url {

    public static void main(String[] args) {
        String input = args.length > 0 ? String.join(" ", args).trim() : null;

        if (input == null) {
            try (Scanner scanner = new Scanner(System.in)) {
                System.out.print("Enter an HTTP or HTTPS URL: ");
                if (scanner.hasNextLine()) {
                    input = scanner.nextLine().trim();
                }
            }
        }

        if (input == null || input.isEmpty()) {
            System.err.println("Error: no URL provided.");
            return;
        }

        try {
            URL url = URI.create(input).toURL();
            infopo.printInfo(url);
        } catch (MalformedURLException | IllegalArgumentException e) {
            System.err.println("Error: invalid URL. Use an HTTP or HTTPS URL.");
        } catch (URISyntaxException | IOException e) {
            System.err.println("Error: could not retrieve URL information: " + e.getMessage());
        }
    }
}
