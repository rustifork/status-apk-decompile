package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class L0 implements Wh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N0 f5997a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ C4788ql c;
    public final /* synthetic */ String d;

    public L0(N0 n0, boolean z, C4788ql c4788ql, String str) {
        this.f5997a = n0;
        this.b = z;
        this.c = c4788ql;
        this.d = str;
    }

    @Override // com.inmobi.media.Wh
    public final void onError(Exception exc) {
        this.f5997a.a(exc, this.c);
    }

    @Override // com.inmobi.media.Wh
    public final void a(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f5997a.a("file saved - " + result + " , isReporting - " + this.b);
        this.f5997a.a(result, this.c, this.d, this.b);
    }
}
