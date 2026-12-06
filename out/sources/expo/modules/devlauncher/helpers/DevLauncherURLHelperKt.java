package expo.modules.devlauncher.helpers;

import android.net.Uri;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.share.internal.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevLauncherURLHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\b"}, d2 = {"replaceEXPScheme", "Landroid/net/Uri;", ShareConstants.MEDIA_URI, "scheme", "", "isDevLauncherUrl", "", "hasUrlQueryParam", "expo-dev-launcher_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DevLauncherURLHelperKt {
    public static final Uri replaceEXPScheme(Uri uri, String scheme) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        if (!Intrinsics.areEqual(uri.getScheme(), AuthenticationTokenClaims.JSON_KEY_EXP)) {
            return uri;
        }
        Uri uriBuild = uri.buildUpon().scheme(scheme).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final boolean isDevLauncherUrl(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return Intrinsics.areEqual(uri.getHost(), "expo-development-client");
    }

    public static final boolean hasUrlQueryParam(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return uri.getQueryParameter("url") != null;
    }
}
