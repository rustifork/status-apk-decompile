package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1272 extends AbstractC1259 {
    public C1272(String str, String str2, C0903 c0903) {
        super(str, str2);
        if (c0903 != null) {
            C1212 c1212 = c0903.f2474;
            String str3 = c1212 != null ? c1212.f3721.f2268.f2140 : null;
            String str4 = c1212 != null ? c1212.f3714.f3327.f2352 : null;
            ArrayList arrayList = new ArrayList();
            while (c0903 != null && c0903.f2475 != null) {
                arrayList.add(c0903);
                c0903 = c0903.f2476;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1143 c1143 = ((C0903) it.next()).f2475;
                C0787 c0787 = c1143.f3377;
                this.f3859.add(new C1255(c0787.f2139 + StringFog.decrypt("VQ==\n", "e1x+XxfGbBY=\n") + c0787.f2140, c1143.f3378, AbstractC1169.m11281("aJ4O2g==\n", "Ru18tlR0dxc=\n", new StringBuilder().append(StringFog.decrypt("8kNSGBtzOgk=\n", "ky02anQaXiQ=\n")).append(c0787.f2139).append(StringFog.decrypt("1w==\n", "+gdgygGipyE=\n")).append(c0787.f2140)), (r1.m11056() + r1.f2475.m11250()) - 1, (str3 == null || str4 == null || !str4.equals(c0787.f2139) || str3.equals(c0787.f2140)) ? null : str3));
            }
        } else {
            this.f3859.add(new C1255(str, str2, AbstractC1169.m11281("AlI+ZztN865AQ39jJkf+\n", "LzFRCVUokNo=\n", new StringBuilder().append(str)), 0, null));
        }
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        ArrayList<StackTraceElement> arrayList2 = new ArrayList();
        String name = C1143.class.getName();
        for (int length = stackTrace.length - 1; length >= 0; length--) {
            StackTraceElement stackTraceElement = stackTrace[length];
            if (stackTraceElement.getClassName().equals(name)) {
                break;
            }
            arrayList2.add(0, stackTraceElement);
        }
        for (StackTraceElement stackTraceElement2 : arrayList2) {
            this.f3859.add(new C1255(stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), stackTraceElement2.getFileName(), stackTraceElement2.getLineNumber(), null));
        }
    }
}
