package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Db {
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f5821a;

    public Db(Context context, String str) {
        this.f5821a = context.getSharedPreferences(str, 0);
    }

    public static void a(Db db, String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = db.f5821a.edit();
        editorEdit.putBoolean(key, z);
        editorEdit.apply();
    }

    public final void b(Set set) {
        Intrinsics.checkNotNullParameter("reported_events", "key");
        SharedPreferences.Editor editorEdit = this.f5821a.edit();
        editorEdit.putStringSet("reported_events", set);
        editorEdit.apply();
    }

    public final boolean a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f5821a.contains(key)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = this.f5821a.edit();
        editorEdit.remove(key);
        editorEdit.apply();
        return true;
    }

    public final void a(String key, String str, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.f5821a.edit();
        editorEdit.putString(key, str);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public final Set a(Set set) {
        Intrinsics.checkNotNullParameter("reported_events", "key");
        return this.f5821a.getStringSet("reported_events", set);
    }

    public final void a(String key, int i, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.f5821a.edit();
        editorEdit.putInt(key, i);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public final void a(String key, long j, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.f5821a.edit();
        editorEdit.putLong(key, j);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }
}
