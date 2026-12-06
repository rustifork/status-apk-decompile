package com.posthog.android.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.posthog.android.PostHogAndroidConfig;
import com.posthog.internal.PostHogPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogSharedPreferences.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016J*\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0016\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0002J \u0010\u001e\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0014\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\"H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/posthog/android/internal/PostHogSharedPreferences;", "Lcom/posthog/internal/PostHogPreferences;", "context", "Landroid/content/Context;", "config", "Lcom/posthog/android/PostHogAndroidConfig;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/Context;Lcom/posthog/android/PostHogAndroidConfig;Landroid/content/SharedPreferences;)V", "lock", "", "getValue", "key", "", "defaultValue", "convertValue", "value", "keys", "", "setValue", "", "clear", "except", "", "addToStringifiedKeys", "editor", "Landroid/content/SharedPreferences$Editor;", "removeFromStringifiedKeys", "getStringifiedKeys", "serializeObject", "deserializeObject", "remove", "getAll", "", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogSharedPreferences implements PostHogPreferences {
    private static final Companion Companion = new Companion(null);
    private static final List<String> SPECIAL_KEYS = CollectionsKt.listOf("groups");
    private final PostHogAndroidConfig config;
    private final Context context;
    private final Object lock;
    private final SharedPreferences sharedPreferences;

    public PostHogSharedPreferences(Context context, PostHogAndroidConfig config, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.context = context;
        this.config = config;
        this.sharedPreferences = sharedPreferences;
        this.lock = new Object();
    }

    public /* synthetic */ PostHogSharedPreferences(Context context, PostHogAndroidConfig postHogAndroidConfig, SharedPreferences sharedPreferences, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, postHogAndroidConfig, (i & 4) != 0 ? context.getSharedPreferences("posthog-android-" + postHogAndroidConfig.getApiKey(), 0) : sharedPreferences);
    }

    @Override // com.posthog.internal.PostHogPreferences
    public Object getValue(String key, Object defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            Object obj = this.sharedPreferences.getAll().get(key);
            if (obj != null) {
                defaultValue = obj;
            }
            Unit unit = Unit.INSTANCE;
        }
        return convertValue(key, defaultValue, getStringifiedKeys());
    }

    private final Object convertValue(String key, Object value, Set<String> keys) {
        return ((value instanceof String) && (SPECIAL_KEYS.contains(key) || keys.contains(key))) ? deserializeObject((String) value) : value;
    }

    @Override // com.posthog.internal.PostHogPreferences
    public void setValue(String key, Object value) {
        Set<String> set;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        synchronized (this.lock) {
            if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Float) {
                editorEdit.putFloat(key, ((Number) value).floatValue());
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Number) value).longValue());
            } else if (value instanceof Integer) {
                editorEdit.putInt(key, ((Number) value).intValue());
            } else {
                if (value instanceof Collection) {
                    Set<String> set2 = CollectionsKt.toSet((Iterable) value);
                    set = set2 instanceof Set ? set2 : null;
                    if (set == null || editorEdit.putStringSet(key, set) == null) {
                        PostHogSharedPreferences postHogSharedPreferences = this;
                        Intrinsics.checkNotNull(editorEdit);
                        serializeObject(key, value, editorEdit);
                        Unit unit = Unit.INSTANCE;
                    }
                } else if (value instanceof Object[]) {
                    Set<String> set3 = ArraysKt.toSet((Object[]) value);
                    set = set3 instanceof Set ? set3 : null;
                    if (set == null || editorEdit.putStringSet(key, set) == null) {
                        PostHogSharedPreferences postHogSharedPreferences2 = this;
                        Intrinsics.checkNotNull(editorEdit);
                        serializeObject(key, value, editorEdit);
                        Unit unit2 = Unit.INSTANCE;
                    }
                } else {
                    Intrinsics.checkNotNull(editorEdit);
                    serializeObject(key, value, editorEdit);
                    Unit unit3 = Unit.INSTANCE;
                }
            }
            editorEdit.apply();
            Unit unit4 = Unit.INSTANCE;
        }
    }

    @Override // com.posthog.internal.PostHogPreferences
    public void clear(List<String> except) {
        Intrinsics.checkNotNullParameter(except, "except");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        synchronized (this.lock) {
            Set<String> stringifiedKeys = getStringifiedKeys();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Object obj : stringifiedKeys) {
                if (except.contains((String) obj)) {
                    linkedHashSet.add(obj);
                }
            }
            LinkedHashSet linkedHashSet2 = linkedHashSet;
            Set<String> setKeySet = this.sharedPreferences.getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : setKeySet) {
                String str = (String) obj2;
                if (!Intrinsics.areEqual(str, "stringifiedKeys") && !except.contains(str)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
            if (linkedHashSet2.isEmpty()) {
                editorEdit.remove("stringifiedKeys");
            } else {
                editorEdit.putStringSet("stringifiedKeys", linkedHashSet2);
            }
            editorEdit.apply();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void addToStringifiedKeys(String key, SharedPreferences.Editor editor) {
        editor.putStringSet("stringifiedKeys", SetsKt.plus(getStringifiedKeys(), key));
    }

    private final void removeFromStringifiedKeys(String key, SharedPreferences.Editor editor) {
        Set<String> mutableSet = CollectionsKt.toMutableSet(getStringifiedKeys());
        if (mutableSet.contains(key)) {
            mutableSet.remove(key);
            editor.putStringSet("stringifiedKeys", mutableSet);
        }
    }

    private final Set<String> getStringifiedKeys() {
        Set<String> stringSet = this.sharedPreferences.getStringSet("stringifiedKeys", SetsKt.emptySet());
        return stringSet == null ? SetsKt.emptySet() : stringSet;
    }

    private final void serializeObject(String key, Object value, SharedPreferences.Editor editor) {
        try {
            String strSerializeObject = this.config.getSerializer().serializeObject(value);
            if (strSerializeObject != null) {
                editor.putString(key, strSerializeObject);
                addToStringifiedKeys(key, editor);
            } else {
                PostHogSharedPreferences postHogSharedPreferences = this;
                this.config.getLogger().log("Value type: " + value.getClass().getName() + " and value: " + value + " isn't valid.");
            }
        } catch (Throwable unused) {
            this.config.getLogger().log("Value type: " + value.getClass().getName() + " and value: " + value + " isn't valid.");
        }
    }

    private final Object deserializeObject(String value) {
        Object objDeserializeString;
        try {
            objDeserializeString = this.config.getSerializer().deserializeString(value);
        } catch (Throwable unused) {
        }
        return objDeserializeString != null ? objDeserializeString : value;
    }

    @Override // com.posthog.internal.PostHogPreferences
    public void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        synchronized (this.lock) {
            editorEdit.remove(key);
            Intrinsics.checkNotNull(editorEdit);
            removeFromStringifiedKeys(key, editorEdit);
            editorEdit.apply();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.posthog.internal.PostHogPreferences
    public Map<String, Object> getAll() {
        Map map;
        synchronized (this.lock) {
            Map<String, ?> all = this.sharedPreferences.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            map = MapsKt.toMap(all);
            if (!(map instanceof Map)) {
                map = null;
            }
            if (map == null) {
                map = MapsKt.emptyMap();
            }
            Unit unit = Unit.INSTANCE;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!PostHogPreferences.INSTANCE.getALL_INTERNAL_KEYS().contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Set<String> stringifiedKeys = getStringifiedKeys();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            Object objConvertValue = convertValue(str, entry2.getValue(), stringifiedKeys);
            if (objConvertValue != null) {
                linkedHashMap2.put(str, objConvertValue);
            }
        }
        return linkedHashMap2;
    }

    /* JADX INFO: compiled from: PostHogSharedPreferences.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/posthog/android/internal/PostHogSharedPreferences$Companion;", "", "<init>", "()V", "SPECIAL_KEYS", "", "", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
