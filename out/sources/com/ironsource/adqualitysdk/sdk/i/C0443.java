package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ɛ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0443 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0424 f975;

    public C0443(C0424 c0424) {
        this.f975 = c0424;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0409 c0409 = this.f975.f935;
        if (c0409.f920) {
            C0617 c0617 = c0409.f919;
            String strDecrypt = StringFog.decrypt("/VNkxanK6/f+GGPArd/s2+VFdMOl7Ofu\n", "kDYArMi+gpg=\n");
            c0617.getClass();
            c0617.m10963(strDecrypt, new ArrayList());
            this.f975.f935.f920 = false;
        }
    }
}
