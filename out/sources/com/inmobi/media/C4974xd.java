package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.xd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4974xd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f6815a = new ConcurrentHashMap();
    public final ExecutorService b;

    public C4974xd() {
        Intrinsics.checkNotNullParameter("MultiEventBus", "name");
        this.b = Executors.newSingleThreadExecutor(new ThreadFactoryC4692na("MultiEventBus", false));
    }

    public static final void a(C4458f3 c4458f3, C4974xd c4974xd) {
        String str = "publish " + c4458f3.f6425a;
        c4974xd.a(c4458f3);
    }

    public final void b(final C4458f3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            this.b.execute(new Runnable() { // from class: com.inmobi.media.xd$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C4974xd.a(event, this);
                }
            });
        } catch (InternalError unused) {
            String str = "publish " + event.f6425a;
            a(event);
        }
    }

    public static final boolean a(int[] iArr, C4458f3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return ArraysKt.contains(iArr, event.f6425a);
    }

    public final void a(final int[] eventIds, Function1 subscriber) {
        Intrinsics.checkNotNullParameter(eventIds, "eventIds");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.f6815a.put(new Function1() { // from class: com.inmobi.media.xd$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C4974xd.a(eventIds, (C4458f3) obj));
            }
        }, new WeakReference(subscriber));
    }

    public final void a(Function1 subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Iterator it = this.f6815a.entrySet().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((WeakReference) ((Map.Entry) it.next()).getValue()).get(), subscriber)) {
                it.remove();
            }
        }
    }

    public final void a(C4458f3 c4458f3) {
        Function1 function1;
        Set<Map.Entry> setEntrySet = this.f6815a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            if (((WeakReference) entry.getValue()).get() == null) {
                this.f6815a.remove(entry.getKey());
            }
        }
        Set<Map.Entry> setEntrySet2 = this.f6815a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
        for (Map.Entry entry2 : setEntrySet2) {
            Intrinsics.checkNotNull(entry2);
            Object key = entry2.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Function1 function12 = (Function1) key;
            Object value = entry2.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            WeakReference weakReference = (WeakReference) value;
            try {
                if (((Boolean) function12.invoke(c4458f3)).booleanValue() && (function1 = (Function1) weakReference.get()) != null) {
                    function1.invoke(c4458f3);
                }
            } catch (Exception e) {
                Lazy lazy = Ba.f5784a;
                U9.a(e);
            }
        }
    }
}
