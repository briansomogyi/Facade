/**
 * A facade for text-based social platforms.
 * This class is package-private and intended for use
 * by the main SocialMediaFacade.
 */
class TextFacade {
    private final X x;
    private final WhatsApp whatsApp;
    private final Slack slack;

    public TextFacade() {
        this.x = new X();
        this.whatsApp = new WhatsApp();
        this.slack = new Slack();
    }

    /**
     * Posts a message to X (formerly Twitter).
     * This is the new, preferred method.
     *
     * @param message The message to be posted.
     */
    public void postOnX(String message) {
        x.post(message);
    }

    /**
     * Posts a message to WhatsApp.
     *
     * @param message The message to be posted.
     */
    public void postOnWhatsApp(String message) {
        whatsApp.post(message);
    }

    /**
     * Posts a message to Slack.
     *
     * @param message The message to be posted.
     */
    public void postOnSlack(String message) {
        slack.post(message);
    }

    /**
     * @deprecated This method is deprecated as Twitter has been rebranded to X.
     * Please use {@link #postOnX(String)} instead.
     */
    @Deprecated
    public void postOnTwitter(String message) {
        System.out.println("--- WARNING: postOnTwitter() is deprecated. Redirecting to postOnX() ---");
        // The deprecated method now just calls the new one.
        postOnX(message);
    }

    /**
     * Posts the message to all text platforms.
     */
    public void postToAllText(String message) {
        System.out.println("--- TextFacade: Posting to all text platforms ---");
        postOnX(message);
        postOnWhatsApp(message);
        postOnSlack(message);
    }
}
