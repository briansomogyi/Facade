/**
 * Provides a simplified interface (a facade) for interacting
 * with all social media platforms. It delegates tasks to specialized
 * sub-facades for media and text.
 */
public class SocialMediaFacade {

    // The main facade holds references to the sub-facades.
    private final MediaFacade mediaFacade;
    private final TextFacade textFacade;

    /**
     * Constructs a new SocialMediaFacade, initializing
     * the underlying sub-facade components.
     */
    public SocialMediaFacade() {
        this.mediaFacade = new MediaFacade();
        this.textFacade = new TextFacade();
    }

    // --- High-Level Batch Methods ---

    /**
     * Posts a message to all media-based platforms (FB, Insta, TikTok).
     *
     * @param message The message to be posted.
     */
    public void postMediaBased(String message) {
        System.out.println("===== SocialMediaFacade: Initiating Media-Based Posts =====");
        mediaFacade.postToAllMedia(message);
    }

    /**
     * Posts a message to all text-based platforms (X, WhatsApp, Slack).
     *
     * @param message The message to be posted.
     */
    public void postTextBased(String message) {
        System.out.println("===== SocialMediaFacade: Initiating Text-Based Posts =====");
        textFacade.postToAllText(message);
    }

    // --- Granular Methods (for individual control) ---
    // The main facade exposes the individual methods by
    // delegating to the sub-facades.

    public void postOnFacebook(String message) {
        mediaFacade.postOnFacebook(message);
    }

    public void postOnInstagram(String message) {
        mediaFacade.postOnInstagram(message);
    }

    public void postOnTikTok(String message) {
        mediaFacade.postOnTikTok(message);
    }

    public void postOnX(String message) {
        textFacade.postOnX(message);
    }

    public void postOnWhatsApp(String message) {
        textFacade.postOnWhatsApp(message);
    }

    public void postOnSlack(String message) {
        textFacade.postOnSlack(message);
    }

    /**
     * @deprecated This method is deprecated as Twitter has been rebranded to X.
     * Please use {@link #postOnX(String)} instead.
     */
    @Deprecated
    public void postOnTwitter(String message) {
        // This public method delegates to the sub-facade's deprecated method.
        textFacade.postOnTwitter(message);
    }
}
