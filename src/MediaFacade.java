/**
 * A facade for media-based social platforms.
 * This class is package-private and intended for use
 * by the main SocialMediaFacade.
 */
class MediaFacade {
    private final Facebook facebook;
    private final Instagram instagram;
    private final TikTok tikTok;

    public MediaFacade() {
        this.facebook = new Facebook();
        this.instagram = new Instagram();
        this.tikTok = new TikTok();
    }

    public void postOnFacebook(String message) {
        facebook.post(message);
    }

    public void postOnInstagram(String message) {
        instagram.post(message);
    }

    public void postOnTikTok(String message) {
        tikTok.post(message);
    }

    /**
     * Posts the message to all media platforms.
     */
    public void postToAllMedia(String message) {
        System.out.println("--- MediaFacade: Posting to all media ---");
        postOnFacebook(message);
        postOnInstagram(message);
        postOnTikTok(message);
    }
}
