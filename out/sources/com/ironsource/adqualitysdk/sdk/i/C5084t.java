package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5084t extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C5088v f551;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ EnumC5086u f552;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f553;

    public C5084t(C5088v c5088v, String str, EnumC5086u enumC5086u) {
        this.f551 = c5088v;
        this.f553 = str;
        this.f552 = enumC5086u;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        synchronized (this.f551) {
            this.f551.f565.put(this.f553, this.f552);
        }
    }
}
