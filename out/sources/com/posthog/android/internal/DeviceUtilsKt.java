package com.posthog.android.internal;

import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceUtils.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\b"}, d2 = {"getDeviceTypeFromResourceConfiguration", "", "context", "Landroid/content/Context;", "getDeviceTypeFromPhysicalSize", "displayMetrics", "Landroid/util/DisplayMetrics;", "getDeviceType", "posthog-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DeviceUtilsKt {
    private static final String getDeviceTypeFromResourceConfiguration(Context context) {
        int i = context.getResources().getConfiguration().smallestScreenWidthDp;
        if (i == 0) {
            return null;
        }
        if (i >= 600) {
            return "Tablet";
        }
        return "Mobile";
    }

    private static final String getDeviceTypeFromPhysicalSize(Context context, DisplayMetrics displayMetrics) {
        double dWidth;
        double dHeight;
        WindowManager windowManager = PostHogAndroidUtilsKt.windowManager(context);
        if (windowManager == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            double d = context.getResources().getConfiguration().densityDpi;
            dWidth = ((double) bounds.width()) / d;
            dHeight = ((double) bounds.height()) / d;
        } else {
            dWidth = ((double) displayMetrics.widthPixels) / ((double) displayMetrics.xdpi);
            dHeight = ((double) displayMetrics.heightPixels) / ((double) displayMetrics.ydpi);
        }
        double dSqrt = Math.sqrt(Math.pow(dWidth, 2.0d) + Math.pow(dHeight, 2.0d));
        if (3.0d <= dSqrt && dSqrt <= 6.9d) {
            return "Mobile";
        }
        if (dSqrt <= 6.9d || dSqrt > 18.0d) {
            return null;
        }
        return "Tablet";
    }

    public static final String getDeviceType(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = PostHogAndroidUtilsKt.displayMetrics(context);
        if (context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv")) {
            return "TV";
        }
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            return "TV";
        }
        String deviceTypeFromResourceConfiguration = getDeviceTypeFromResourceConfiguration(context);
        return deviceTypeFromResourceConfiguration == null ? getDeviceTypeFromPhysicalSize(context, displayMetrics) : deviceTypeFromResourceConfiguration;
    }
}
