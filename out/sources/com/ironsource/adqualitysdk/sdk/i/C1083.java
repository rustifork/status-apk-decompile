package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ỉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1083 implements InterfaceC0623 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1065 f3181;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1107 f3182;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC0607 f3183;

    public C1083(C1065 c1065, InterfaceC0607 interfaceC0607, C1107 c1107) {
        this.f3181 = c1065;
        this.f3183 = interfaceC0607;
        this.f3182 = c1107;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0623
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10969() {
        C1007 c1007 = this.f3181.f3132.f3131;
        synchronized (c1007) {
            c1007.f2924.remove(this);
        }
        C1064 c1064 = this.f3181.f3132;
        InterfaceC0607 interfaceC0607 = this.f3183;
        C1107 c1107 = this.f3182;
        if (c1064.f3130) {
            AbstractC0522.m10901(C1064.f3129, StringFog.decrypt("xZdWBIP0+OniilIEiLrppraRVReD8fib84lOBJ/uvb7+nVVBov/pvvmKUCyN9Pyu84obFo3pvbr+\njU8Fg+3z\n", "lvg7Yeyanck=\n"));
            return;
        }
        C1065 c1065 = new C1065(c1064, interfaceC0607, c1107);
        String str = AbstractC0401.f905;
        try {
            Executors.newSingleThreadExecutor().execute(c1065);
        } catch (Throwable th) {
            AbstractC1303.m11318(AbstractC0401.f905, StringFog.decrypt("RBwP4uGkdPpkDQj5+up2omAdBOPwpGXjcgU=\n", "AW59jZOEEYI=\n"), th, false);
        }
    }
}
