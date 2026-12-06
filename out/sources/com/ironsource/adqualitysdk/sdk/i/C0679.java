package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ڒ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0679 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0672 f1805;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f1806;

    public C0679(C0672 c0672, String str) {
        this.f1805 = c0672;
        this.f1806 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        if (this.f1805.f1786.f1578.get()) {
            return;
        }
        AbstractC0522.m10908(StringFog.decrypt("q/+HKDNmWIqa3YgoN2JJlw==\n", "6JDpRlYFLOU=\n"), StringFog.decrypt("O7NwvDWVXCsItHevfJdfLBy4erwzhhA=\n", "ct0ZyFz0MEI=\n") + this.f1806);
        try {
            C0672 c0672 = this.f1805;
            c0672.f1786.m10961(c0672.f1789, c0672.f1790, this.f1806, c0672.f1788, c0672.f1787);
        } catch (Throwable th) {
            C0530 c0530 = this.f1805.f1786.f1569;
            if (c0530 != null) {
                AbstractC5073n.m10815(new C0593(c0530, this.f1806, EnumC0604.f1547));
            }
            HashMap mapM10950 = C0617.m10950(this.f1805.f1786);
            String str = this.f1805.f1790;
            Throwable cause = th;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            mapM10950.put(str, cause.toString());
            AbstractC1303.m11319(StringFog.decrypt("C7WHlmO4TAA6l4iWZ7xdHQ==\n", "SNrp+AbbOG8=\n"), StringFog.decrypt("DenrvoxDdPIt+u24kAQ34yf197SdF3jyaA==\n", "SJuZ0f5jF4A=\n") + this.f1806, th, true, true, true);
        }
    }
}
