package dev.donhempsmyer.hempsmyerdon35.helpers;


public final class AppContract {
    private AppContract(){}

    public static final String PKG = "dev.donhempsmyer.hempsmyerdon35";

    public static final String API_URL = "https://www.reddit.com/r/worldnews/hot.json";

    public static final class Actions {
        public static final String SAVE_FROM_NOTIF = PKG + ".action.SAVE_FROM_NOTIF";
    }
    public static final class UiActions {
        public static final String SAVE_COMPLETED = PKG + ".ui.SAVE_COMPLETED";
    }

    public static final class Channel {
        public static final String MAIN = "main";
    }

    public static final class NotifId {
        public static final int DOWNLOAD = 100;
    }
    public static final class ReqCode {
        public static final int OPEN_VIEW = 1001;
        public static final int SAVE      = 1002;
    }

    public static final class Files {
        public static final String ARTICLES_JSON = "articles.json";
    }

    // WorkManager contracts
    public static final class WorkNames {
        public static final String DOWNLOAD_PERIODIC = PKG + ".work.DOWNLOAD_PERIODIC";
        public static final String DOWNLOAD_NOW      = PKG + ".work.DOWNLOAD_NOW";
    }
    public static final class WorkTags  {
        public static final String DOWNLOAD = "download";
        public static final String SAVE     = "save";
    }
    public static final class WorkKeys  {
        public static final String TITLE= "title";
        public static final String URL  = "url";
        public static final String THUMB= "thumbUrl";
    }
}