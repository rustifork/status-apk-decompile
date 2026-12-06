package io.bidmachine.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.share.internal.ShareConstants;
import io.bidmachine.util.network.NetworkUtils;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IntentUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f\u001a\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f\u001a$\u0010\u000f\u001a\u00020\u0010*\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u001a\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f\u001a$\u0010\u0018\u001a\u00020\u0010*\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0000\u001a\u0012\u0010\u0019\u001a\u00020\u0014*\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b\u001a\u0014\u0010\u001c\u001a\u00020\u0014*\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001\u001a$\u0010\u001d\u001a\u00020\u0010*\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u001a\n\u0010\u001e\u001a\u00020\f*\u00020\f\u001a\n\u0010\u001e\u001a\u00020\f*\u00020\u001b\u001a\u0014\u0010\u001f\u001a\u00020\f*\u00020\u001b2\b\b\u0002\u0010 \u001a\u00020\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"CUSTOM_PARAM_RAW_URL", "", "CUSTOM_PARAM_REMOVE_CUSTOM_PARAMS", "KEY_CUSTOM_PARAMS", "extractBmCustomParams", "", "urlString", "removeBmCustomParams", "findAndSetIntentComponent", "", "Landroid/content/Context;", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "findComponentName", "Landroid/content/ComponentName;", "findEndpointAndOpenUrl", "", "url", "postMethod", "Lio/bidmachine/util/Executable;", "Lio/bidmachine/util/ProcessUrlResult;", "findResolveInfoList", "", "Landroid/content/pm/ResolveInfo;", "openRawUrl", "openUri", ShareConstants.MEDIA_URI, "Landroid/net/Uri;", "openUrl", "openUrlWithPostback", "toChooserIntent", "toIntent", "newTask", "bidmachine-android-sdk_bd_3_7_1"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class IntentUtilsKt {
    private static final String CUSTOM_PARAM_RAW_URL = "lraw";
    private static final String CUSTOM_PARAM_REMOVE_CUSTOM_PARAMS = "rcp";
    private static final String KEY_CUSTOM_PARAMS = "bmcp";

    public static final void findEndpointAndOpenUrl(Context context, String str, final Executable<ProcessUrlResult> executable) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            if (executable != null) {
                executable.execute(ProcessUrlResult.INSTANCE.getFAIL());
                return;
            }
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        final String validUrl = Utils.getValidUrl(str);
        String str3 = validUrl;
        if (str3 == null || str3.length() == 0) {
            if (executable != null) {
                executable.execute(ProcessUrlResult.INSTANCE.getFAIL());
                return;
            }
            return;
        }
        Set<String> setExtractBmCustomParams = extractBmCustomParams(validUrl);
        if (setExtractBmCustomParams.contains(CUSTOM_PARAM_RAW_URL)) {
            if (setExtractBmCustomParams.contains(CUSTOM_PARAM_REMOVE_CUSTOM_PARAMS)) {
                str = removeBmCustomParams(str);
            }
            openRawUrl(context, str, executable);
        } else if (Utils.isHttpUrl(validUrl)) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: io.bidmachine.util.IntentUtilsKt$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    IntentUtilsKt.findEndpointAndOpenUrl$lambda$0(applicationContext, validUrl, executable);
                }
            });
        } else {
            openUrlWithPostback(applicationContext, validUrl, executable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void findEndpointAndOpenUrl$lambda$0(Context applicationContext, String str, Executable executable) {
        Intrinsics.checkNotNullParameter(applicationContext, "$applicationContext");
        openUrlWithPostback(applicationContext, NetworkUtils.findEndpoint$default(str, 0, 2, null), executable);
    }

    public static final ProcessUrlResult openUri(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return openUrl(context, uri.toString());
    }

    public static final ProcessUrlResult openUrl(Context context, String str) {
        ProcessUrlResult success;
        Intrinsics.checkNotNullParameter(context, "<this>");
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return ProcessUrlResult.INSTANCE.getFAIL();
        }
        try {
            Intent intentUrlToIntent = IntentUtils.urlToIntent(str);
            if (!findAndSetIntentComponent(context, intentUrlToIntent)) {
                String strDecode = URLDecoder.decode(str, Charsets.UTF_8.name());
                Intrinsics.checkNotNullExpressionValue(strDecode, "decode(url, Charsets.UTF_8.name())");
                intentUrlToIntent = IntentUtils.urlToIntent(strDecode);
                findAndSetIntentComponent(context, intentUrlToIntent);
            }
            context.startActivity(intentUrlToIntent);
            success = ProcessUrlResult.INSTANCE.getSUCCESS();
        } catch (Throwable unused) {
            success = null;
        }
        return success == null ? ProcessUrlResult.INSTANCE.getFAIL() : success;
    }

    public static final void openUrlWithPostback(Context context, String str, Executable<ProcessUrlResult> executable) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        UiUtils.INSTANCE.onUiThreadWithArgSafely(openUrl(context, str), executable);
    }

    public static /* synthetic */ Intent toIntent$default(Uri uri, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return toIntent(uri, z);
    }

    public static final Intent toIntent(Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        if (z) {
            intent.setFlags(268435456);
        }
        return intent;
    }

    public static final Intent toChooserIntent(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        return toChooserIntent(toIntent$default(uri, false, 1, null));
    }

    public static final Intent toChooserIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intent flags = Intent.createChooser(intent, "").setFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(flags, "createChooser(this, \"\")\n…t.FLAG_ACTIVITY_NEW_TASK)");
        return flags;
    }

    public static final boolean findAndSetIntentComponent(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ComponentName componentNameFindComponentName = findComponentName(context, intent);
        if (componentNameFindComponentName == null) {
            return false;
        }
        intent.setComponent(componentNameFindComponentName);
        return true;
    }

    public static final ComponentName findComponentName(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        List<ResolveInfo> listFindResolveInfoList = findResolveInfoList(context, intent);
        if (listFindResolveInfoList.isEmpty()) {
            return null;
        }
        ComponentName componentNameFindStoreComponentName = IntentUtils.findStoreComponentName(listFindResolveInfoList);
        return componentNameFindStoreComponentName == null ? new ComponentName(listFindResolveInfoList.get(0).activityInfo.packageName, listFindResolveInfoList.get(0).activityInfo.name) : componentNameFindStoreComponentName;
    }

    public static final List<ResolveInfo> findResolveInfoList(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "packageManager.queryIntentActivities(intent, 0)");
        return listQueryIntentActivities;
    }

    public static final void openRawUrl(Context context, String urlString, Executable<ProcessUrlResult> executable) {
        Object objM15024constructorimpl;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Uri uriSafely = UrlUtilsKt.parseUriSafely(urlString);
        if (uriSafely == null) {
            if (executable != null) {
                executable.execute(ProcessUrlResult.INSTANCE.getFAIL());
                return;
            }
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Unit unit = null;
            context.startActivity(toIntent$default(uriSafely, false, 1, null));
            if (executable != null) {
                executable.execute(ProcessUrlResult.INSTANCE.getSUCCESS());
                unit = Unit.INSTANCE;
            }
            objM15024constructorimpl = Result.m15024constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m15027exceptionOrNullimpl(objM15024constructorimpl) == null || executable == null) {
            return;
        }
        executable.execute(ProcessUrlResult.INSTANCE.getFAIL());
    }

    public static final Set<String> extractBmCustomParams(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Uri uriSafely = UrlUtilsKt.parseUriSafely(urlString);
        if (uriSafely == null) {
            return SetsKt.emptySet();
        }
        String queryParameter = uriSafely.getQueryParameter(KEY_CUSTOM_PARAMS);
        if (queryParameter == null) {
            queryParameter = "";
        }
        List listSplit$default = StringsKt.split$default((CharSequence) queryParameter, new String[]{"_"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSet(arrayList);
    }

    public static final String removeBmCustomParams(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Uri uriSafely = UrlUtilsKt.parseUriSafely(urlString);
        if (uriSafely == null) {
            return urlString;
        }
        String string = UrlUtilsKt.removeQueryParameters(uriSafely, KEY_CUSTOM_PARAMS).toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.removeQueryParameter…CUSTOM_PARAMS).toString()");
        return string;
    }
}
