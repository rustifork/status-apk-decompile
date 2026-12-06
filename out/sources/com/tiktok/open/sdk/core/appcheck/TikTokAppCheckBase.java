package com.tiktok.open.sdk.core.appcheck;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.text.TextUtils;
import com.tiktok.open.sdk.core.constants.Constants;
import com.tiktok.open.sdk.core.utils.AppUtils;
import com.tiktok.open.sdk.core.utils.SignatureUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TikTokAppCheckBase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b \u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tiktok/open/sdk/core/appcheck/TikTokAppCheckBase;", "Lcom/tiktok/open/sdk/core/appcheck/ITikTokAppCheck;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "isAppInstalled", "", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class TikTokAppCheckBase implements ITikTokAppCheck {
    private final Context context;

    public TikTokAppCheckBase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public Context getContext() {
        return this.context;
    }

    @Override // com.tiktok.open.sdk.core.appcheck.ITikTokAppCheck
    public boolean isAppInstalled() {
        if (TextUtils.isEmpty(getAppPackageName())) {
            return false;
        }
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(getAppPackageName(), AppUtils.INSTANCE.concatPackageAndClassPath(getAppPackageName(), Constants.TIKTOK.AUTH_ACTIVITY_NAME)));
            ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(getContext().getPackageManager(), 65536);
            if (activityInfoResolveActivityInfo != null && activityInfoResolveActivityInfo.exported) {
                if (SignatureUtils.INSTANCE.validateSign(getContext(), getAppPackageName(), getSignature())) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
