package com.posthog.android.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.posthog.android.PostHogAndroidConfig;
import fr.greweb.reactnativeviewshot.ViewShot;
import java.io.ByteArrayOutputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PostHogAndroidUtils.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0001H\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\u0003H\u0000\u001a\u000e\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u0003H\u0000\u001a\u0014\u0010\f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u0003H\u0000\u001a\f\u0010\u0012\u001a\u00020\u0003*\u00020\u0003H\u0000\u001a\u0014\u0010\u0013\u001a\u00020\u0014*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u0000\u001a\f\u0010\u0017\u001a\u00020\u0014*\u00020\u0003H\u0001\u001a\u000e\u0010\u0018\u001a\u0004\u0018\u00010\u0019*\u00020\u0003H\u0000\u001a\u000e\u0010\u001a\u001a\u0004\u0018\u00010\u001b*\u00020\u0003H\u0000\u001a\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u0016*\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001f*\u00020 2\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0016\u0010!\u001a\u0004\u0018\u00010\"*\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0010\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%H\u0000\u001a\u0010\u0010&\u001a\u00020'2\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\f\u0010(\u001a\u00020\u0014*\u00020)H\u0007\u001a\b\u0010*\u001a\u00020+H\u0002\u001a\b\u0010,\u001a\u00020+H\u0002\u001a\u0018\u0010-\u001a\u0004\u0018\u00010\u0016*\u00020)2\b\b\u0002\u0010.\u001a\u00020\rH\u0007\u001a\"\u0010/\u001a\u0004\u0018\u00010\u0016*\u00020)2\b\b\u0002\u00100\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020\rH\u0007¨\u00061"}, d2 = {"getPackageInfo", "Landroid/content/pm/PackageInfo;", "context", "Landroid/content/Context;", "config", "Lcom/posthog/android/PostHogAndroidConfig;", "versionCodeCompat", "", "displayMetrics", "Landroid/util/DisplayMetrics;", "windowManager", "Landroid/view/WindowManager;", "densityValue", "", "density", "", "screenSize", "Lcom/posthog/android/internal/PostHogScreenSizeInfo;", "appContext", "hasPermission", "", "permission", "", "isConnected", "connectivityManager", "Landroid/net/ConnectivityManager;", "telephonyManager", "Landroid/telephony/TelephonyManager;", "activityLabelOrName", "Landroid/app/Activity;", "getReferrerInfo", "", "Landroid/content/Intent;", "tryParse", "Landroid/net/Uri;", "isMainThread", "mainHandler", "Lcom/posthog/android/internal/MainHandler;", "getApplicationInfo", "Landroid/content/pm/ApplicationInfo;", "isValid", "Landroid/graphics/Bitmap;", "webpLossyFormat", "Landroid/graphics/Bitmap$CompressFormat;", "webpLosslessFormat", "webpBase64", "quality", ViewShot.Results.BASE_64, "format", "posthog-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PostHogAndroidUtilsKt {

    /* JADX INFO: compiled from: PostHogAndroidUtils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Bitmap.CompressFormat.values().length];
            try {
                iArr[Bitmap.CompressFormat.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.CompressFormat.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bitmap.CompressFormat.WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int densityValue(int i, float f) {
        return (int) (i / f);
    }

    public static final PackageInfo getPackageInfo(Context context, PostHogAndroidConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
            }
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Throwable th) {
            config.getLogger().log("Error getting package info: " + th + '.');
            return null;
        }
    }

    public static final long versionCodeCompat(PackageInfo packageInfo) {
        Intrinsics.checkNotNullParameter(packageInfo, "<this>");
        if (Build.VERSION.SDK_INT >= 28) {
            return packageInfo.getLongVersionCode();
        }
        return packageInfo.versionCode;
    }

    public static final DisplayMetrics displayMetrics(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        return displayMetrics;
    }

    public static final WindowManager windowManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object systemService = context.getSystemService("window");
        if (systemService instanceof WindowManager) {
            return (WindowManager) systemService;
        }
        return null;
    }

    public static final PostHogScreenSizeInfo screenSize(Context context) {
        float f;
        int iDensityValue;
        int iDensityValue2;
        Intrinsics.checkNotNullParameter(context, "<this>");
        WindowManager windowManager = windowManager(context);
        if (windowManager == null) {
            return null;
        }
        DisplayMetrics displayMetrics = displayMetrics(context);
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
            Rect bounds = currentWindowMetrics.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            f = displayMetrics.density;
            iDensityValue = densityValue(bounds.bottom - bounds.top, f);
            iDensityValue2 = densityValue(bounds.right - bounds.left, f);
        } else {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            int iDensityValue3 = densityValue(point.y, displayMetrics.density);
            int iDensityValue4 = densityValue(point.x, displayMetrics.density);
            f = displayMetrics.density;
            iDensityValue = iDensityValue3;
            iDensityValue2 = iDensityValue4;
        }
        return new PostHogScreenSizeInfo(iDensityValue2, iDensityValue, f);
    }

    public static final Context appContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    public static final boolean hasPermission(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return context.checkPermission(permission, Process.myPid(), Process.myUid()) == 0;
    }

    public static final boolean isConnected(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        ConnectivityManager connectivityManager = connectivityManager(context);
        if (connectivityManager == null || !hasPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }

    public static final ConnectivityManager connectivityManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object systemService = context.getSystemService("connectivity");
        if (systemService instanceof ConnectivityManager) {
            return (ConnectivityManager) systemService;
        }
        return null;
    }

    public static final TelephonyManager telephonyManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object systemService = context.getSystemService("phone");
        if (systemService instanceof TelephonyManager) {
            return (TelephonyManager) systemService;
        }
        return null;
    }

    public static final String activityLabelOrName(Activity activity, PostHogAndroidConfig config) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 128);
            Intrinsics.checkNotNullExpressionValue(activityInfo, "getActivityInfo(...)");
            String string = activityInfo.loadLabel(activity.getPackageManager()).toString();
            String string2 = activity.getApplicationInfo().loadLabel(activity.getPackageManager()).toString();
            if (string.length() > 0 && !Intrinsics.areEqual(string, string2)) {
                return Intrinsics.areEqual(string, activityInfo.name) ? StringsKt.substringAfterLast$default(string, '.', (String) null, 2, (Object) null) : string;
            }
            String name = activityInfo.name;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            return StringsKt.substringAfterLast$default(name, '.', (String) null, 2, (Object) null);
        } catch (Throwable th) {
            config.getLogger().log("Error getting the Activity's label or name: " + th + '.');
            return null;
        }
    }

    public static final Map<String, String> getReferrerInfo(Intent intent, PostHogAndroidConfig config) {
        String host;
        Unit unit;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.REFERRER");
            String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
            if (uri != null) {
                linkedHashMap.put("$referrer", uri.toString());
                String host2 = uri.getHost();
                if (host2 != null) {
                    linkedHashMap.put("$referring_domain", host2);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return linkedHashMap;
                }
            }
            if (stringExtra != null) {
                linkedHashMap.put("$referrer", stringExtra);
                Uri uriTryParse = tryParse(stringExtra, config);
                if (uriTryParse != null && (host = uriTryParse.getHost()) != null) {
                    linkedHashMap.put("$referring_domain", host);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            config.getLogger().log("Error reading referrer info from Intent extras: " + th + '.');
            return linkedHashMap;
        }
    }

    public static final Uri tryParse(String str, PostHogAndroidConfig config) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            return Uri.parse(str);
        } catch (Throwable th) {
            config.getLogger().log("Error parsing string: " + str + ". Exception: " + th + '.');
            return null;
        }
    }

    public static final boolean isMainThread(MainHandler mainHandler) {
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        return Thread.currentThread().getId() == mainHandler.getMainLooper().getThread().getId();
    }

    public static final ApplicationInfo getApplicationInfo(Context context) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 33) {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L));
            Intrinsics.checkNotNull(applicationInfo);
            return applicationInfo;
        }
        ApplicationInfo applicationInfo2 = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        Intrinsics.checkNotNull(applicationInfo2);
        return applicationInfo2;
    }

    public static final boolean isValid(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        return !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0;
    }

    private static final Bitmap.CompressFormat webpLossyFormat() {
        if (Build.VERSION.SDK_INT >= 30) {
            return Bitmap.CompressFormat.WEBP_LOSSY;
        }
        return Bitmap.CompressFormat.WEBP;
    }

    private static final Bitmap.CompressFormat webpLosslessFormat() {
        if (Build.VERSION.SDK_INT >= 30) {
            return Bitmap.CompressFormat.WEBP_LOSSLESS;
        }
        return Bitmap.CompressFormat.WEBP;
    }

    public static /* synthetic */ String webpBase64$default(Bitmap bitmap, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 30;
        }
        return webpBase64(bitmap, i);
    }

    public static final String webpBase64(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (isValid(bitmap)) {
            return base64(bitmap, webpLossyFormat(), i);
        }
        return null;
    }

    public static /* synthetic */ String base64$default(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        if ((i2 & 2) != 0) {
            i = 30;
        }
        return base64(bitmap, compressFormat, i);
    }

    public static final String base64(Bitmap bitmap, Bitmap.CompressFormat format, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        if (!isValid(bitmap)) {
            return null;
        }
        Bitmap.CompressFormat compressFormatWebpLossyFormat = webpLossyFormat();
        Bitmap.CompressFormat compressFormatWebpLosslessFormat = webpLosslessFormat();
        int i2 = WhenMappings.$EnumSwitchMapping$0[format.ordinal()];
        String str = "jpeg";
        if (i2 != 1) {
            if (i2 == 2) {
                str = "png";
            } else if (i2 == 3 || format == compressFormatWebpLossyFormat || format == compressFormatWebpLosslessFormat) {
                str = "webp";
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bitmap.getAllocationByteCount());
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
            bitmap.compress(format, i, byteArrayOutputStream2);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 0);
            if (strEncodeToString == null) {
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                return null;
            }
            String str2 = "data:image/" + str + ";base64," + strEncodeToString;
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            return str2;
        } finally {
        }
    }
}
