package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ˑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0508 extends AbstractC0655 {
    public C0508(AbstractC1103 abstractC1103, AbstractC1103 abstractC11032) {
        super(abstractC1103, abstractC11032);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        C1046 c1046M11208 = this.f1766.m11208(c0903, c1212);
        Object obj = this.f1767.m11208(c0903, c1212).f3103;
        if (obj instanceof JSONObject) {
            return new C1046(((JSONObject) obj).opt((String) c1046M11208.f3103));
        }
        if (obj instanceof JSONArray) {
            return new C1046(((JSONArray) obj).opt(c1046M11208.m11167().intValue()));
        }
        if (obj instanceof Map) {
            return new C1046(((Map) obj).get(c1046M11208.f3103));
        }
        if (obj instanceof List) {
            return new C1046(((List) obj).get(c1046M11208.m11167().intValue()));
        }
        if (obj.getClass().isArray()) {
            return new C1046(((Object[]) obj)[c1046M11208.m11167().intValue()]);
        }
        throw new C1305(c1212, c0903, StringFog.decrypt("LKJv8jU/nL4IvGj8M3aXr0mjaP80fIuhGaQ9+iJr2a0RoG/4NGyQpwfwOg==\n", "adAdnUcf+cg=\n") + this + StringFog.decrypt("UqBrYpzGJXYSuj95zso/fVXBFjaB0Wx5G7o+eJ3KPGga6D9zip8jeh//KGLO\n", "dZpLFu6/TBg=\n") + obj, null);
    }
}
