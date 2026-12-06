package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ỉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1082 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final HashMap f3180 = new HashMap();

    public C1082(HashMap map) {
        for (String str : map.keySet()) {
            this.f3180.put(AbstractC0488.m10898(str), (AbstractC1103) map.get(str));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        HashMap map = this.f3180;
        HashMap map2 = ((C1082) obj).f3180;
        return map != null ? map.equals(map2) : map2 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        HashMap map = this.f3180;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }

    public final String toString() {
        if (this.f3180.isEmpty()) {
            return StringFog.decrypt("AxY=\n", "eGu95gFbcGM=\n");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("O5I=\n", "QLJQXU26R9U=\n"));
        boolean z = true;
        for (String str : this.f3180.keySet()) {
            if (!z) {
                sb.append(StringFog.decrypt("O2c=\n", "F0eniZ7tztI=\n"));
            }
            sb.append(StringFog.decrypt("sw==\n", "kQukCCoGnvU=\n"));
            sb.append(str);
            sb.append(StringFog.decrypt("6HUR\n", "yk8x9XLHOtc=\n"));
            sb.append(this.f3180.get(str));
            z = false;
        }
        sb.append(StringFog.decrypt("k/Y=\n", "s4upk2UZ8Wk=\n"));
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        JSONObject jSONObject = new JSONObject();
        for (String str : this.f3180.keySet()) {
            C1046 c1046M11208 = ((AbstractC1103) this.f3180.get(str)).m11208(c0903, c1212);
            try {
                jSONObject.put(str, c1046M11208.f3103);
            } catch (JSONException e) {
                throw new C1305(c1212, c0903, AbstractC0542.m10928("E2YYNjnSYPcT\n", "MwB3RBm5BY4=\n", new StringBuilder().append(StringFog.decrypt("IUs+R1WJJYMQTSVGQIk8lQtXbF5GxSODRA==\n", "ZDlMKCepVuY=\n")).append(c1046M11208.f3103), str), e);
            }
        }
        return new C1046(jSONObject);
    }
}
