package expo.modules.devlauncher.helpers;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevLauncherURLHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lexpo/modules/devlauncher/helpers/DevLauncherUrl;", "", "url", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUrl", "()Landroid/net/Uri;", "setUrl", "queryParams", "", "", "getQueryParams", "()Ljava/util/Map;", "expo-dev-launcher_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevLauncherUrl {
    public static final int $stable = 8;
    private final Map<String, String> queryParams;
    private Uri url;

    public DevLauncherUrl(Uri url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.queryParams = new LinkedHashMap();
        Set<String> queryParameterNames = this.url.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            Map<String, String> map = this.queryParams;
            String queryParameter = this.url.getQueryParameter(str);
            if (queryParameter == null) {
                queryParameter = "";
            }
            map.put(str, queryParameter);
        }
        if (DevLauncherURLHelperKt.isDevLauncherUrl(this.url)) {
            if (this.queryParams.get("url") != null) {
                Uri uri = Uri.parse(this.queryParams.get("url"));
                Intrinsics.checkNotNull(uri);
                this.url = DevLauncherURLHelperKt.replaceEXPScheme(uri, "http");
                return;
            }
            return;
        }
        this.url = DevLauncherURLHelperKt.replaceEXPScheme(this.url, "http");
    }

    public final Uri getUrl() {
        return this.url;
    }

    public final void setUrl(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<set-?>");
        this.url = uri;
    }

    public final Map<String, String> getQueryParams() {
        return this.queryParams;
    }
}
