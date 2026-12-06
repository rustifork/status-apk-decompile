package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.inmobi.media.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4371c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f6362a;
    public final String b;
    public final boolean c;
    public final AtomicBoolean d;
    public final String e;
    public Z9 f;

    public C4371c0(WeakReference adUnitEventListener, String adtype, boolean z) {
        Intrinsics.checkNotNullParameter(adUnitEventListener, "adUnitEventListener");
        Intrinsics.checkNotNullParameter(adtype, "adtype");
        this.f6362a = adUnitEventListener;
        this.b = adtype;
        this.c = z;
        this.d = new AtomicBoolean(false);
        this.e = String.valueOf(Reflection.getOrCreateKotlinClass(C4371c0.class).getSimpleName());
    }

    public final void a(C4873tm c4873tm) {
        C4445ej c4445ej;
        C4902um c4902um;
        AtomicBoolean atomicBoolean;
        if (!this.d.getAndSet(true)) {
            C5036zk c5036zk = C5036zk.f6866a;
            String str = this.b;
            Boolean boolValueOf = Boolean.valueOf(this.c);
            c5036zk.getClass();
            C5036zk.a(str, boolValueOf);
            AbstractC4541i1 abstractC4541i1 = (AbstractC4541i1) this.f6362a.get();
            if (abstractC4541i1 != null) {
                abstractC4541i1.a(c4873tm);
            } else if (c4873tm != null) {
                c4873tm.b();
            }
            Z9 z9 = this.f;
            if (z9 != null) {
                z9.a(this.e, "==== CHECKPOINT REACHED - IMPRESSION FIRED ====");
            }
            Z9 z92 = this.f;
            if (z92 == null || (c4445ej = z92.f6308a) == null) {
                return;
            }
            c4445ej.a();
            return;
        }
        Z9 z93 = this.f;
        if (z93 != null) {
            z93.c(this.e, "skipping as Impression is already Called");
        }
        if (c4873tm != null) {
            C4852t1 c4852t1 = c4873tm.f6736a;
            if (c4852t1 == null || (c4902um = c4852t1.b) == null || (atomicBoolean = c4902um.f6755a) == null || !atomicBoolean.getAndSet(true)) {
                LinkedHashMap linkedHashMapA = c4873tm.a();
                linkedHashMapA.put("networkType", Y5.g());
                linkedHashMapA.put("errorCode", (short) 2179);
                String str2 = c4873tm.d;
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMapA.put("impressionId", str2);
                C4589jm c4589jm = C4589jm.f6516a;
                C4589jm.b("AdImpressionSuccessful", linkedHashMapA, EnumC4704nm.f6602a);
            }
        }
    }
}
