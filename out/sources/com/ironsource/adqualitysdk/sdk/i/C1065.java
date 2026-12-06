package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ṛ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1065 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1064 f3132;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1107 f3133;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC0607 f3134;

    public C1065(C1064 c1064, InterfaceC0607 interfaceC0607, C1107 c1107) {
        this.f3132 = c1064;
        this.f3134 = interfaceC0607;
        this.f3133 = c1107;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        boolean z;
        InterfaceC0607 interfaceC0607 = this.f3134;
        C1107 c1107 = this.f3133;
        C1007 c1007 = this.f3132.f3131;
        synchronized (c1007) {
            z = c1007.f2925;
        }
        if (!z) {
            m11170(interfaceC0607, c1107);
            return;
        }
        try {
            C0885 c0885M11210 = AbstractC1110.m11210(c1107.f3268, c1107.f3267, c1107.f3266, c1107.f3265, c1107.f3264);
            if (c0885M11210 == null) {
                AbstractC5073n.m10815(new C1090(c0885M11210, interfaceC0607));
                return;
            }
            AbstractC0522.m10902(StringFog.decrypt("xxf7fCfJe7XoHO5sLck=\n", "iXKPC0i7EPg=\n"), StringFog.decrypt("E2LqDOVWlsk3bvtf91aX2Sd98UL3E8XaJmLzDPcTl8oxf75b7QKNnDBs6k2+Vg==\n", "VA2eLIR25bw=\n") + c0885M11210.f2447);
            AbstractC5073n.m10815(new C1091(c0885M11210, interfaceC0607));
        } catch (Exception e) {
            interfaceC0607.mo10945(null, StringFog.decrypt("vUxG0ga4MC+HAlTVBLkwOJ1RU98H/WI+mVdCwx79\n", "6CInsGrdEFs=\n") + e.getLocalizedMessage());
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11170(InterfaceC0607 interfaceC0607, C1107 c1107) {
        C1007 c1007 = this.f3132.f3131;
        C1083 c1083 = new C1083(this, interfaceC0607, c1107);
        synchronized (c1007) {
            c1007.f2924.add(c1083);
        }
    }
}
