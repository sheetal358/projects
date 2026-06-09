import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class ReadFileOnline {

    public static void main(String[] args) {
        String urlA = "https://public.karat.io/content/referrals_4.txt";
        try {
            URL url = new URL(urlA);

            try (BufferedReader bis = new BufferedReader(new InputStreamReader(url.openStream()))) {
                String line;
                if ((line = bis.readLine()) != null) {
                    System.out.println("First Line: " + line);

                    // Extract the domain part from the URL in the first line
                    String domain = line.split("/")[2];
                    System.out.println("Domain: " + domain);

                    // Split the domain by dots to get subdomains
                    String[] subdomain = domain.split("\\.");
                    StringBuilder sb = new StringBuilder();

                    // Reconstruct the domain without the first part (e.g., skipping subdomains)
                    for (int i = 2; i < subdomain.length; i++) {
                        sb.append(subdomain[i]);
                        if (i < subdomain.length - 1) {
                            sb.append(".");
                        }
                    }

                    // Print the reconstructed domain without the first subdomain
                    System.out.println("Reconstructed Domain without first part: " + sb.toString());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
