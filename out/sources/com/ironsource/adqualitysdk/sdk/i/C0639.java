package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.צ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0639 implements InterfaceC1278 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0626 f1623;

    public C0639(C0626 c0626) {
        this.f1623 = c0626;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1278
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10832() {
        HashMap map;
        C5082s.f537 = AbstractC1094.m11178().mo11187();
        AbstractC0836.f2273 = AbstractC1094.m11178().mo11188();
        this.f1623.f1590.f1570 = AbstractC1094.m11178().mo11194();
        AbstractC0522.m10908(StringFog.decrypt("u9rgJykiilqK+O8nLSabRw==\n", "+LWOSUxB/jU=\n"), StringFog.decrypt("iLxA6aMjA1qr9VrmqDsDVaC8Se2lbwlbortW67UgGEc=\n", "zNUziMFPajQ=\n"));
        C0617 c0617 = this.f1623.f1590;
        c0617.getClass();
        ArrayList<C1128> arrayList = new ArrayList();
        for (C1128 c1128 : c0617.f1576 != null ? new ArrayList(c0617.f1576) : new ArrayList()) {
            if (c0617.m10965(c1128.f3327.f2352)) {
                arrayList.add(c1128);
            }
        }
        for (C1128 c11282 : arrayList) {
            String str = C0617.f1564;
            AbstractC0522.m10911(str, str, AbstractC1169.m11281("0+MJx+NWvmCc8g==\n", "84BmqY0z3RQ=\n", new StringBuilder().append(StringFog.decrypt("kcvlFG1D0g+ygg==\n", "1aKWdQ8vu2E=\n")).append(c11282.f3327.f2351)), true);
            String str2 = c11282.f3327.f2352;
            synchronized (c0617) {
                map = c0617.f1574;
            }
            c0617.m10964(str2, (JSONObject) map.get(str2));
            AbstractC5073n.m10819(new C0733(c11282));
            ((ArrayList) c0617.m10956()).remove(c11282);
        }
    }
}
