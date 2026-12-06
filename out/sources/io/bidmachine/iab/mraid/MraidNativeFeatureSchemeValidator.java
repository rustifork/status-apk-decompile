package io.bidmachine.iab.mraid;

/* JADX INFO: loaded from: classes4.dex */
public final class MraidNativeFeatureSchemeValidator {
    public static final String SCHEME_CALENDAR = "calendar";
    public static final String SCHEME_SMS = "sms";
    public static final String SCHEME_STORE_PICTURE = "storePicture";
    public static final String SCHEME_TEL = "tel";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MraidNativeFeatureManager f10616a;

    MraidNativeFeatureSchemeValidator(MraidNativeFeatureManager mraidNativeFeatureManager) {
        this.f10616a = mraidNativeFeatureManager;
    }

    boolean a(String str) {
        if (str == null) {
            return true;
        }
        if (str.startsWith("sms")) {
            return this.f10616a.isSmsFeatureAvailable();
        }
        if (str.startsWith("tel")) {
            return this.f10616a.isTelFeatureAvailable();
        }
        if (str.startsWith("calendar")) {
            return this.f10616a.isCalendarFeatureAvailable();
        }
        if (str.startsWith("storePicture")) {
            return this.f10616a.isStorePictureFeatureAvailable();
        }
        return true;
    }
}
