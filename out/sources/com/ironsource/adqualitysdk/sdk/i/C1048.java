package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵩ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1048 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1039 f3105;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f3106;

    public C1048(C1039 c1039, String str) {
        this.f3105 = c1039;
        this.f3106 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0461 c0461 = this.f3105.f3092;
        boolean zIsEmpty = TextUtils.isEmpty(this.f3106);
        if (zIsEmpty) {
            C0982 c0982 = c0461.f995.f992.f798.f790.f4044;
            String strDecrypt = StringFog.decrypt("J4JZNS3YTJUymms3ZtA=\n", "Qe44UgO+Jec=\n");
            String strDecrypt2 = StringFog.decrypt("Qdq6Vd8=\n", "J7vWJrrqlQY=\n");
            c0982.getClass();
            C0982.m11152().post(new C1003(c0982, strDecrypt, strDecrypt2));
        }
        AbstractC5073n.m10816(new C0467(c0461, zIsEmpty));
    }
}
