package com.tiktok.open.sdk.share;

import android.os.Bundle;
import com.tiktok.open.sdk.core.constants.Keys;
import com.tiktok.open.sdk.share.constants.Keys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShareResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toShareResponse", "Lcom/tiktok/open/sdk/share/ShareResponse;", "Landroid/os/Bundle;", "tiktok-open-sdk-share_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ShareResponseKt {
    public static final ShareResponse toShareResponse(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        String string = bundle.getString(Keys.Share.STATE);
        int i = bundle.getInt(Keys.Share.SHARE_SUB_ERROR_CODE);
        return new ShareResponse(string, bundle.getInt(Keys.Share.ERROR_CODE), Integer.valueOf(i), bundle.getString(Keys.Share.ERROR_MSG), bundle.getBundle(Keys.Base.EXTRA));
    }
}
