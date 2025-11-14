class FacadeDemo {
    public static void main(String[] args) {
        // The client only ever interacts with the TOP-LEVEL Facade.
        // It doesn't know about MediaFacade, TextFacade, or any
        // of the subsystem classes (Facebook, X, etc.)
        SocialMediaFacade socialMedia = new SocialMediaFacade();

        // --- Use Case 1: High-level batch posting ---
        String mediaPost = "Check out this cool video! #Java #Project";
        socialMedia.postMediaBased(mediaPost);

        String textPost = "Team update: Project Alpha is complete. #dev";
        socialMedia.postTextBased(textPost);


        // --- Use Case 2: Using the deprecated method ---
        System.out.println("\n===== Demonstrating Deprecated Method =====");
        String oldPost = "This is a tweet... I mean, a post on X.";

        // This line will generate a compile-time warning in an IDE.
        // It shows the @Deprecated annotation is working.
        socialMedia.postOnTwitter(oldPost);

        // This is the correct, new way:
        String newPost = "This is the correct way to post on X.";
        socialMedia.postOnX(newPost);
    }
}