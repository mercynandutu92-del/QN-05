public final class GatewayConfig {

    // The single instance — starts null, created only when first needed (lazy)
    private static GatewayConfig instance;

    // Example configuration fields
    private String smsApiKey;
    private String emailSmtpHost;

    // Private constructor prevents external instantiation
    private GatewayConfig() {
        // load settings from file/env/db here
        this.smsApiKey = "loaded-key";
        this.emailSmtpHost = "smtp.pesalink.co.ug";
    }

    // Public, synchronized access point — lazy instantiation
    public static synchronized GatewayConfig getInstance() {
        if (instance == null) {
            instance = new GatewayConfig();
        }
        return instance;
    }

    public String getSmsApiKey() {
        return smsApiKey;
    }

    public String getEmailSmtpHost() {
        return emailSmtpHost;
    }
}
