package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ἷ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1105 implements InterfaceC0607 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1104 f3262;

    public C1105(C1104 c1104) {
        this.f3262 = c1104;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0607
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10944(C0885 c0885) {
        C0888 c0888 = c0885.f2446;
        int i = c0888.f2451;
        String str = c0888.f2450;
        if (i < 200 || i > 299) {
            if (i == 403) {
                synchronized (this.f3262.f3258) {
                    Iterator it = this.f3262.f3258.f2651.iterator();
                    while (it.hasNext()) {
                        AbstractC5073n.m10815(new C1147((C0577) it.next()));
                    }
                }
            } else {
                AbstractC0522.m10908(StringFog.decrypt("C8Zn8y6yvNQ5\n", "SqgGn1fG1bc=\n"), StringFog.decrypt("oVKDFHmhTBuVHZkUY70FAoBSgBYtvkwBmh2dFGOtYAOXU5pfLY5KAdJPiwJ9pksGlwfO\n", "8j3ucQ3JJXU=\n") + i + ServerSentEventKt.SPACE + str);
            }
            AbstractC5073n.m10815(new C1136(this, c0885, i, str));
            return;
        }
        String strDecrypt = StringFog.decrypt("CBE8zoki5rA6\n", "SX9dovBWj9M=\n");
        AbstractC0522.m10909(strDecrypt, strDecrypt, StringFog.decrypt("hZBTsmo9tBahnELheD21BrGPSPx4eOcFrY0H4W5zoya0mknmKg==\n", "wv8nkgsdx2M=\n"), this.f3262.f3261, true);
        for (C0959 c0959 : this.f3262.f3260) {
            C1271 c1271 = this.f3262.f3258.f2657;
            C1340 c1340 = c0959.f2636;
            c1271.getClass();
            C0982.m11152().post(new C1275(c1271, c1340));
        }
        AbstractC5073n.m10815(new C1141(this, c0885));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0607
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10945(C0885 c0885, String str) {
        AbstractC5073n.m10815(new C1133(this, c0885, str));
    }
}
