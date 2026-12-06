package expo.modules.devlauncher.launcher;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.google.gson.Gson;
import expo.modules.manifests.core.Manifest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DevLauncherRecentlyOpenedAppsRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u0014\u001a\u00020\tR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lexpo/modules/devlauncher/launcher/DevLauncherRecentlyOpenedAppsRegistry;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "appWasOpened", "", "url", "", "queryParams", "", "manifest", "Lexpo/modules/manifests/core/Manifest;", "getRecentlyOpenedApps", "", "Lexpo/modules/devlauncher/launcher/DevLauncherAppEntry;", "getMostRecentApp", "clearRegistry", "TimeHelper", "expo-dev-launcher_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevLauncherRecentlyOpenedAppsRegistry {
    public static final int $stable = 8;
    private final SharedPreferences sharedPreferences;

    public DevLauncherRecentlyOpenedAppsRegistry(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("expo.modules.devlauncher.recentyopenedapps", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
    }

    public final void appWasOpened(String url, Map<String, String> queryParams, Manifest manifest) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Uri uri = Uri.parse(url);
        if (this.sharedPreferences.contains(url)) {
            Map map = (Map) new Gson().fromJson(this.sharedPreferences.getString(url, null), Map.class);
            Intrinsics.checkNotNull(map);
            Map mutableMap = MapsKt.toMutableMap(map);
            Intrinsics.checkNotNull(mutableMap, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            linkedHashMap = TypeIntrinsics.asMutableMap(mutableMap);
        }
        long currentTime = TimeHelper.INSTANCE.getCurrentTime();
        boolean z = uri.getHost() == "u.expo.dev" || Intrinsics.areEqual(uri.getHost(), "staging-u.expo.dev");
        linkedHashMap.put("isEASUpdate", Boolean.valueOf(z));
        if (z && queryParams.get("updateMessage") != null) {
            String str = queryParams.get("updateMessage");
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put("updateMessage", str);
        }
        if (manifest != null) {
            String name = manifest.getName();
            Intrinsics.checkNotNull(name, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put("name", name);
            JSONObject rawJson = manifest.getRawJson();
            if (z) {
                Object obj = rawJson.getJSONObject("metadata").get("branchName");
                if (obj == null) {
                    obj = "";
                }
                linkedHashMap.put("branchName", obj);
            }
        }
        linkedHashMap.put("timestamp", Long.valueOf(currentTime));
        linkedHashMap.put("url", url);
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(url, new Gson().toJson(linkedHashMap));
        editorEdit.commit();
    }

    public final List<DevLauncherAppEntry> getRecentlyOpenedApps() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Gson gson = new Gson();
        Map<String, ?> all = this.sharedPreferences.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
            DevLauncherAppEntry devLauncherAppEntry = (DevLauncherAppEntry) gson.fromJson((String) value, DevLauncherAppEntry.class);
            if (TimeHelper.INSTANCE.getCurrentTime() - devLauncherAppEntry.getTimestamp() > 259200000) {
                Intrinsics.checkNotNull(key);
                arrayList2.add(key);
            } else {
                Intrinsics.checkNotNull(devLauncherAppEntry);
                arrayList.add(devLauncherAppEntry);
            }
        }
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.commit();
        return arrayList;
    }

    public final DevLauncherAppEntry getMostRecentApp() {
        List<DevLauncherAppEntry> recentlyOpenedApps = getRecentlyOpenedApps();
        Object next = null;
        if (recentlyOpenedApps.isEmpty()) {
            return null;
        }
        Iterator<T> it = recentlyOpenedApps.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long timestamp = ((DevLauncherAppEntry) next).getTimestamp();
                do {
                    Object next2 = it.next();
                    long timestamp2 = ((DevLauncherAppEntry) next2).getTimestamp();
                    if (timestamp < timestamp2) {
                        next = next2;
                        timestamp = timestamp2;
                    }
                } while (it.hasNext());
            }
        }
        return (DevLauncherAppEntry) next;
    }

    public final void clearRegistry() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.clear();
        editorEdit.commit();
    }

    /* JADX INFO: compiled from: DevLauncherRecentlyOpenedAppsRegistry.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/devlauncher/launcher/DevLauncherRecentlyOpenedAppsRegistry$TimeHelper;", "", "<init>", "()V", "getCurrentTime", "", "expo-dev-launcher_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TimeHelper {
        public static final int $stable = 0;
        public static final TimeHelper INSTANCE = new TimeHelper();

        private TimeHelper() {
        }

        public final long getCurrentTime() {
            return System.currentTimeMillis();
        }
    }
}
