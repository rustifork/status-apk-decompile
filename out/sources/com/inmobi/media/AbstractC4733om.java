package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4733om {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Db f6623a;
    public static int b;
    public static Integer c;

    static {
        Db dbA;
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Db.b;
            dbA = Cb.a(context, "imtelemetrydboverflow");
        } else {
            dbA = null;
        }
        f6623a = dbA;
        b = -1;
    }

    public static int a() {
        if (b == -1) {
            Db db = f6623a;
            int i = 0;
            if (db != null) {
                Intrinsics.checkNotNullParameter("count", "key");
                i = db.f5821a.getInt("count", 0);
            }
            b = i;
        }
        return b;
    }
}
