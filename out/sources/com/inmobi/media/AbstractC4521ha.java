package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4521ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f6465a = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.ha$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractC4521ha.b();
        }
    });
    public static final String b = "ha";

    static {
        Intrinsics.checkNotNull("ha");
    }

    public static String a() {
        Db db = (Db) f6465a.getValue();
        String string = null;
        if (db != null) {
            Intrinsics.checkNotNullParameter("cip", "key");
            string = db.f5821a.getString("cip", null);
        }
        String TAG = b;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "Getting " + string;
        return string;
    }

    public static final Db b() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = Db.b;
        return Cb.a(context, "inmobi_store");
    }

    public static void a(String str) {
        Db db = (Db) f6465a.getValue();
        if (db != null) {
            ConcurrentHashMap concurrentHashMap = Db.b;
            db.a("cip", str, false);
            Unit unit = Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(b);
        String str2 = "Saving " + str;
    }
}
