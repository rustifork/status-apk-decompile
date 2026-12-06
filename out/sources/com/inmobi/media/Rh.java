package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Rh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Db f6142a;

    public Rh(Context context, String sharePrefFile) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePrefFile, "sharePrefFile");
        ConcurrentHashMap concurrentHashMap = Db.b;
        this.f6142a = Cb.a(context, sharePrefFile);
    }

    public final String a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Db db = this.f6142a;
        db.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        return db.f5821a.getString(key, null);
    }
}
