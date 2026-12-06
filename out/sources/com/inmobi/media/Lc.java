package com.inmobi.media;

import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Lc {
    public static ArrayList a() {
        CopyOnWriteArrayList copyOnWriteArrayList = Mc.f6028a;
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = Mc.f6028a.iterator();
            while (it.hasNext()) {
                C4445ej c4445ej = (C4445ej) ((WeakReference) it.next()).get();
                if (c4445ej != null) {
                    arrayList.add(c4445ej);
                }
            }
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = Mc.f6028a;
        String str = "getRunningSessions " + arrayList;
        return arrayList;
    }

    public static void b(C4445ej logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        CopyOnWriteArrayList copyOnWriteArrayList = Mc.f6028a;
        String str = "newLoggingSessionStarted " + logger;
        Mc.f6028a.add(new WeakReference(logger));
    }

    public static boolean a(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        CopyOnWriteArrayList copyOnWriteArrayList = Mc.f6028a;
        String str = "isCurrentlyModifyingFile " + fileName + ServerSentEventKt.SPACE;
        try {
            Iterator it = Mc.f6028a.iterator();
            while (it.hasNext()) {
                C4445ej c4445ej = (C4445ej) ((WeakReference) it.next()).get();
                if (Intrinsics.areEqual(c4445ej != null ? c4445ej.j : null, fileName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            U9.a(e);
            return false;
        }
    }

    public static void a(C4445ej c4445ej) {
        CopyOnWriteArrayList copyOnWriteArrayList = Mc.f6028a;
        String str = "loggingSessionStopped " + c4445ej;
        if (c4445ej == null) {
            return;
        }
        try {
            Iterator it = Mc.f6028a.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() == null || Intrinsics.areEqual(weakReference.get(), c4445ej)) {
                    Mc.f6028a.remove(weakReference);
                }
            }
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
    }
}
