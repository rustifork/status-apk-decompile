package com.inmobi.media;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Eg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Dg f5848a;

    public static void a(String eventKey, Function0 action) {
        String str = U1.b;
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(action, "action");
        Dg dgA = f5848a;
        if (dgA == null) {
            dgA = a(str);
        }
        if (dgA.b.contains(eventKey)) {
            return;
        }
        action.invoke();
        dgA.b.add(eventKey);
        f5848a = dgA;
        Db dbA = a();
        if (dbA != null) {
            String str2 = dgA.f5825a;
            ConcurrentHashMap concurrentHashMap = Db.b;
            dbA.a("app_version", str2, false);
        }
        Db dbA2 = a();
        if (dbA2 != null) {
            dbA2.b(dgA.b);
        }
    }

    public static Db a() {
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = Db.b;
        return Cb.a(context, "telemetry_once_per_app_version_store");
    }

    public static Dg a(String str) {
        Set linkedHashSet;
        Set setA;
        if (str == null) {
            str = "";
        }
        Dg dg = f5848a;
        if (dg == null) {
            Db dbA = a();
            String string = null;
            if (dbA != null) {
                Intrinsics.checkNotNullParameter("app_version", "key");
                string = dbA.f5821a.getString("app_version", null);
            }
            Db dbA2 = a();
            if (dbA2 == null || (setA = dbA2.a(SetsKt.emptySet())) == null || (linkedHashSet = CollectionsKt.toMutableSet(setA)) == null) {
                linkedHashSet = new LinkedHashSet();
            }
            if (Intrinsics.areEqual(string, str)) {
                Dg dg2 = new Dg(str, linkedHashSet);
                f5848a = dg2;
                dg = dg2;
            } else {
                Db dbA3 = a();
                if (dbA3 != null) {
                    dbA3.a("app_version");
                }
                Db dbA4 = a();
                if (dbA4 != null) {
                    dbA4.a("reported_events");
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                dg = new Dg(str, linkedHashSet2);
                f5848a = dg;
                Db dbA5 = a();
                if (dbA5 != null) {
                    ConcurrentHashMap concurrentHashMap = Db.b;
                    dbA5.a("app_version", str, false);
                }
                Db dbA6 = a();
                if (dbA6 != null) {
                    dbA6.b(linkedHashSet2);
                }
            }
        }
        if (Intrinsics.areEqual(dg.f5825a, str)) {
            return dg;
        }
        Db dbA7 = a();
        if (dbA7 != null) {
            dbA7.a("app_version");
        }
        Db dbA8 = a();
        if (dbA8 != null) {
            dbA8.a("reported_events");
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        Dg dg3 = new Dg(str, linkedHashSet3);
        f5848a = dg3;
        Db dbA9 = a();
        if (dbA9 != null) {
            ConcurrentHashMap concurrentHashMap2 = Db.b;
            dbA9.a("app_version", str, false);
        }
        Db dbA10 = a();
        if (dbA10 != null) {
            dbA10.b(linkedHashSet3);
        }
        return dg3;
    }
}
