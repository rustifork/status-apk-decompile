package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.s;
import com.moloco.sdk.publisher.AdFormatType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5111a implements s {
    public static final C1510a d = new C1510a(null);
    public static final int e = 8;
    public static final String f = "AdCreateLoadTimeoutManager";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdFormatType f8793a;
    public final long b;
    public long c;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.a$a, reason: collision with other inner class name */
    public static final class C1510a {
        public /* synthetic */ C1510a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1510a() {
        }
    }

    public /* synthetic */ C5111a(AdFormatType adFormatType, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(adFormatType, j);
    }

    @Override // com.moloco.sdk.internal.publisher.s
    public void a(long j, long j2) {
        s.a.a(this, j, j2);
    }

    @Override // com.moloco.sdk.internal.publisher.s
    /* JADX INFO: renamed from: getCreateAdObjectDuration-UwyO8pc */
    public long mo12807getCreateAdObjectDurationUwyO8pc() {
        return this.c;
    }

    @Override // com.moloco.sdk.internal.publisher.s
    /* JADX INFO: renamed from: setCreateAdObjectDuration-LRDsOJo */
    public void mo12808setCreateAdObjectDurationLRDsOJo(long j) {
        this.c = j;
    }

    public C5111a(AdFormatType adFormatType, long j) {
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        this.f8793a = adFormatType;
        this.b = j;
        this.c = Duration.INSTANCE.m16482getZEROUwyO8pc();
    }

    public final long a() {
        long jM16419minusLRDsOJo = Duration.m16419minusLRDsOJo(this.b, mo12807getCreateAdObjectDurationUwyO8pc());
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, f, this.f8793a + " timeout: " + ((Object) Duration.m16431toStringimpl(this.b)) + ", create ad duration: " + ((Object) Duration.m16431toStringimpl(mo12807getCreateAdObjectDurationUwyO8pc())) + ". Return value: " + ((Object) Duration.m16431toStringimpl(jM16419minusLRDsOJo)), false, 4, null);
        return jM16419minusLRDsOJo;
    }
}
