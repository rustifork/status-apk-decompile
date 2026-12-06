package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Ea {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Db f5843a;

    public static final Db a() {
        Db dbA;
        if (f5843a == null) {
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                dbA = Cb.a(context, "CrashSession-store");
            } else {
                dbA = null;
            }
            f5843a = dbA;
        }
        return f5843a;
    }
}
