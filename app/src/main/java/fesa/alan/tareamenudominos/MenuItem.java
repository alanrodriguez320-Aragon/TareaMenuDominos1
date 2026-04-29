package fesa.alan.tareamenudominos;

public class MenuItem {
    private final String title;
    private final String remoteImageUrl;
    private final int localImageResId;

    public MenuItem(String title, String remoteImageUrl, int localImageResId) {
        this.title = title;
        this.remoteImageUrl = remoteImageUrl;
        this.localImageResId = localImageResId;
    }

    public String getTitle() {
        return title;
    }

    public String getRemoteImageUrl() {
        return remoteImageUrl;
    }

    public int getLocalImageResId() {
        return localImageResId;
    }
}
