package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.ContextData;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* JADX INFO: renamed from: com.inmobi.media.e5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4431e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContextData f6407a;
    public final long b;
    public final String c = "e5";
    public final C4659m5 d = new C4659m5();
    public long e = -1;
    public final AtomicBoolean f = new AtomicBoolean();
    public final AtomicBoolean g = new AtomicBoolean();

    public C4431e5(ContextData contextData, long j) {
        this.f6407a = contextData;
        this.b = j;
    }

    public final void a() {
        String TAG = this.c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "initialize " + this;
        ContextData contextData = this.f6407a;
        if (contextData != null) {
            C4629l5.f6545a.a(contextData.getEnabled());
        }
        C4629l5 c4629l5 = C4629l5.f6545a;
        if (C4629l5.e() && !this.f.getAndSet(true)) {
            this.e = System.currentTimeMillis();
            c();
            d();
            i();
            e();
            a(this.e / ((long) 1000));
        }
    }

    public final void b() {
        C4629l5 c4629l5 = C4629l5.f6545a;
        if (!C4629l5.e()) {
            String TAG = this.c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            String str = "onDestroy Contextual Data is not enabled " + this;
            return;
        }
        if (!this.f.get()) {
            String TAG2 = this.c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            String str2 = "onDestroy Error, Contextual Data not initialised " + this;
            return;
        }
        a((int) (System.currentTimeMillis() - this.e));
        if (this.g.getAndSet(true)) {
            String TAG3 = this.c;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            String str3 = "onDestroy Finalized Already " + this;
        } else {
            String TAG4 = this.c;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            String str4 = "onDestroy " + this;
            Runnable runnable = new Runnable() { // from class: com.inmobi.media.e5$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C4431e5.a(this.f$0);
                }
            };
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            AbstractC4674mk.h.submit(runnable);
        }
    }

    public final void c() {
        ContextData contextData;
        String advertisedContent;
        if (this.g.get() || (contextData = this.f6407a) == null || (advertisedContent = contextData.getAdvertisedContent()) == null) {
            return;
        }
        C4659m5 c4659m5 = this.d;
        c4659m5.getClass();
        Intrinsics.checkNotNullParameter(advertisedContent, "<set-?>");
        c4659m5.f6568a = advertisedContent;
        String TAG = this.c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "advertisedContent " + this;
    }

    public final void d() {
        ContextData contextData;
        Long bidderId;
        if (this.g.get() || (contextData = this.f6407a) == null || (bidderId = contextData.getBidderId()) == null) {
            return;
        }
        this.d.b = bidderId.longValue();
        String TAG = this.c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "setBidderId " + this;
    }

    public final void e() {
        ContextData contextData;
        if (this.g.get() || (contextData = this.f6407a) == null) {
            return;
        }
        this.d.f = contextData.getCasAdTypeId();
        String TAG = this.c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "setCASAdTypeId " + this;
    }

    public final void f() {
        if (this.g.get()) {
            return;
        }
        this.d.g = 1;
        String TAG = this.c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "setHasClicked " + this;
    }

    public final void g() {
        if (this.g.get()) {
            return;
        }
        this.d.i = 1;
        String TAG = this.c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "setHasCompletedVideo " + this;
    }

    public final void h() {
        if (this.g.get()) {
            return;
        }
        this.d.h = 1;
        String TAG = this.c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "setHasSkippedVideo " + this;
    }

    public final void i() {
        if (this.g.get()) {
            return;
        }
        this.d.e = this.b;
        String TAG = this.c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "setPlacementId " + this;
    }

    public final void a(long j) {
        if (this.g.get()) {
            return;
        }
        this.d.c = j;
        String TAG = this.c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "setImpressionTimeStamp " + this;
    }

    public final void a(int i) {
        if (this.g.get()) {
            return;
        }
        this.d.d = i;
        String TAG = this.c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str = "setViewTimeInMillis " + this;
    }

    public static final void a(C4431e5 c4431e5) {
        C4629l5 c4629l5 = C4629l5.f6545a;
        C4659m5 contextualDataModel = c4431e5.d;
        Intrinsics.checkNotNullParameter(contextualDataModel, "contextualDataModel");
        synchronized (c4629l5) {
            Intrinsics.checkNotNullExpressionValue("l5", "TAG");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long expiryTime = jCurrentTimeMillis - ((long) (C4629l5.c().getContextualData().getExpiryTime() * 1000));
            C4629l5.a(expiryTime, C4629l5.c().getContextualData().getMaxAdRecords() - 1);
            String string = AbstractC4687n5.a(contextualDataModel, C4629l5.c().getContextualData().getSkipFields()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C4967x6 c4967x6 = new C4967x6(AbstractC4994y6.b(string, C4629l5.e), jCurrentTimeMillis);
            C4629l5.c.add(c4967x6);
            Object objClone = C4629l5.c.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
            C4629l5.d = (LinkedList) objClone;
            BuildersKt__BuildersKt.runBlocking$default(null, new C4572j5(c4967x6, expiryTime, null), 1, null);
            Unit unit = Unit.INSTANCE;
        }
    }
}
