package com.posthog.internal;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogMemoryPreferences.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0016\u0010\u000f\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\bH\u0016J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/posthog/internal/PostHogMemoryPreferences;", "Lcom/posthog/internal/PostHogPreferences;", "<init>", "()V", "lock", "", "preferences", "", "", "getValue", "key", "defaultValue", "setValue", "", "value", "clear", "except", "", "remove", "getAll", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogMemoryPreferences implements PostHogPreferences {
    private final Object lock = new Object();
    private final Map<String, Object> preferences = new LinkedHashMap();

    @Override // com.posthog.internal.PostHogPreferences
    public Object getValue(String key, Object defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            Object obj = this.preferences.get(key);
            if (obj != null) {
                defaultValue = obj;
            }
            Unit unit = Unit.INSTANCE;
        }
        return defaultValue;
    }

    @Override // com.posthog.internal.PostHogPreferences
    public void setValue(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.lock) {
            this.preferences.put(key, value);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.posthog.internal.PostHogPreferences
    public void clear(List<String> except) {
        Intrinsics.checkNotNullParameter(except, "except");
        synchronized (this.lock) {
            Iterator<Map.Entry<String, Object>> it = this.preferences.entrySet().iterator();
            while (it.hasNext()) {
                if (!except.contains(it.next().getKey())) {
                    it.remove();
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.posthog.internal.PostHogPreferences
    public void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            this.preferences.remove(key);
        }
    }

    @Override // com.posthog.internal.PostHogPreferences
    public Map<String, Object> getAll() {
        Map map;
        synchronized (this.lock) {
            map = MapsKt.toMap(this.preferences);
            Unit unit = Unit.INSTANCE;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!PostHogPreferences.INSTANCE.getALL_INTERNAL_KEYS().contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }
}
