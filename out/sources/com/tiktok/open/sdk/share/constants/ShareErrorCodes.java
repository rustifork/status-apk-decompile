package com.tiktok.open.sdk.share.constants;

import com.revenuecat.purchases.hybridcommon.ui.HybridPurchaseLogicBridge;
import kotlin.Metadata;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/tiktok/open/sdk/share/constants/ShareErrorCodes;", "", "()V", "CONFIGURATION_ERR", "", "GALLERY_PERMISSION_ERR", "INVALID_PHOTO_ERR", "INVALID_VIDEO_TYPE_ERR", "NETWORK_ERR", "PARAMETER_PARSE_ERR", "PHOTO_RESOURCE_ERR", "SAVE_TO_DRAFT_ERR", "SCOPE_ERR", HybridPurchaseLogicBridge.RESULT_SUCCESS, "UNKNOWN", "tiktok-open-sdk-share_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShareErrorCodes {
    public static final int CONFIGURATION_ERR = 10011;
    public static final int GALLERY_PERMISSION_ERR = 20005;
    public static final ShareErrorCodes INSTANCE = new ShareErrorCodes();
    public static final int INVALID_PHOTO_ERR = 20008;
    public static final int INVALID_VIDEO_TYPE_ERR = 20012;
    public static final int NETWORK_ERR = 20006;
    public static final int PARAMETER_PARSE_ERR = 20002;
    public static final int PHOTO_RESOURCE_ERR = 20010;
    public static final int SAVE_TO_DRAFT_ERR = 20016;
    public static final int SCOPE_ERR = 10004;
    public static final int SUCCESS = 0;
    public static final int UNKNOWN = -1;

    private ShareErrorCodes() {
    }
}
