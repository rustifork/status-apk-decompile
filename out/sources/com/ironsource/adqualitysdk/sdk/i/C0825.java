package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒌ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0825 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f2254;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C0843 f2255;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ List f2256;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ String f2257;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Context f2258;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f2259;

    public C0825(C0617 c0617, String str, Context context, String str2, List list, C0843 c0843) {
        this.f2254 = c0617;
        this.f2259 = str;
        this.f2258 = context;
        this.f2257 = str2;
        this.f2256 = list;
        this.f2255 = c0843;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        AbstractC0522.m10908(StringFog.decrypt("oDOr7ebA+6WREaTt4sTquA==\n", "41zFg4Ojj8o=\n"), StringFog.decrypt("OMqZMt+vh5QLzZ4hlq2Ekx/BkzLZvMs=\n", "caTwRrbO6/0=\n") + this.f2259);
        try {
            C0617 c0617 = this.f2254;
            Context context = this.f2258;
            String str = this.f2257;
            String str2 = this.f2259;
            List list = this.f2256;
            C0843 c0843 = this.f2255;
            c0617.getClass();
            C0812 c0812 = new C0812(new AtomicBoolean(false), c0843);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c0617.m10961(context, str, str2, (AbstractC0464) it.next(), c0812);
            }
        } catch (Throwable th) {
            C0530 c0530 = this.f2254.f1569;
            if (c0530 != null) {
                AbstractC5073n.m10815(new C0593(c0530, this.f2259, EnumC0604.f1547));
            }
            HashMap mapM10950 = C0617.m10950(this.f2254);
            String str3 = this.f2257;
            Throwable cause = th;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            mapM10950.put(str3, cause.toString());
            AbstractC1303.m11319(StringFog.decrypt("JBGMElYeAO4VM4MSUhoR8w==\n", "Z37ifDN9dIE=\n"), StringFog.decrypt("YnY850Q0P31CZTrhWHN8bEhqIO1VYDN9Bw==\n", "JwROiDYUXA8=\n") + this.f2259, th, true, true, false);
        }
    }
}
