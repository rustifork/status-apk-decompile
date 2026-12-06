package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.os.Build;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.system.NoProGuard;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.io.Serializable;

/* JADX INFO: loaded from: classes13.dex */
public class CampaignUnit extends b implements Serializable, NoProGuard {
    private static final String TAG = "CampaignUnit";

    @Override // com.mbridge.msdk.foundation.entity.b
    public String assembCParams() {
        String str;
        String strValueOf;
        StringBuffer stringBuffer = this.cParams;
        if (stringBuffer != null && stringBuffer.length() > 0) {
            return this.cParams.toString();
        }
        try {
            String strD = com.mbridge.msdk.foundation.tools.g.d();
            Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
            String strR = m0.r(contextD);
            String strQ = m0.q(contextD);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                strValueOf = String.valueOf(m0.s(contextD));
                str = m0.n(contextD) + VastAttributes.HORIZONTAL_POSITION + m0.m(contextD);
            } else {
                str = "";
                strValueOf = str;
            }
            this.cParams = this.cParams.append(getAdType()).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty("1")).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(Build.VERSION.RELEASE)).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(MBConfiguration.SDK_VERSION)).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(m0.o())).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(str)).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(Integer.valueOf(m0.G(com.mbridge.msdk.foundation.controller.c.n().d())))).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(m0.p(com.mbridge.msdk.foundation.controller.c.n().d()))).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(strValueOf)).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(strQ)).append(nullToEmpty(strR)).append(com.amazon.a.a.o.b.f.c).append(com.amazon.a.a.o.b.f.c).append(com.amazon.a.a.o.b.f.c).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(strD)).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty("")).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(m0.t())).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty("")).append(com.amazon.a.a.o.b.f.c).append("").append(com.amazon.a.a.o.b.f.c).append(nullToEmpty("")).append(com.amazon.a.a.o.b.f.c).append(nullToEmpty(com.mbridge.msdk.foundation.same.a.V + com.amazon.a.a.o.b.f.f4369a + com.mbridge.msdk.foundation.same.a.g)).append(com.amazon.a.a.o.b.f.c).append(m0.j()).append(com.amazon.a.a.o.b.f.c);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                q0.b(TAG, th.getMessage(), th);
            }
        }
        return this.cParams.toString();
    }
}
