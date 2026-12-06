package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ˍ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0504 extends AbstractC0655 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final AbstractC1103 f1210;

    public C0504(AbstractC1103 abstractC1103, AbstractC1103 abstractC11032, AbstractC1103 abstractC11033) {
        super(abstractC1103, abstractC11032);
        this.f1210 = abstractC11033;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0655, com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC1103 abstractC1103 = this.f1210;
        AbstractC1103 abstractC11032 = ((C0504) obj).f1210;
        return abstractC1103 != null ? abstractC1103.equals(abstractC11032) : abstractC11032 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0655, com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        AbstractC1103 abstractC1103 = this.f1210;
        return iHashCode + (abstractC1103 != null ? abstractC1103.hashCode() : 0);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0655
    public final String toString() {
        return super.toString() + StringFog.decrypt("6mVT\n", "ylhzKh2Svuk=\n") + this.f1210.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        C1046 c1046M11208 = this.f1766.m11208(c0903, c1212);
        C1046 c1046M112082 = this.f1210.m11208(c0903, c1212);
        try {
            Object obj = this.f1767.m11208(c0903, c1212).f3103;
            if (obj instanceof JSONObject) {
                ((JSONObject) obj).put((String) c1046M11208.f3103, c1046M112082.f3103);
                return c1046M112082;
            }
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).put(c1046M11208.m11167().intValue(), c1046M112082.f3103);
                return c1046M112082;
            }
            if (obj instanceof Map) {
                ((Map) obj).put(c1046M11208.f3103, c1046M112082.f3103);
                return c1046M112082;
            }
            if (obj instanceof List) {
                ((List) obj).set(c1046M11208.m11167().intValue(), c1046M112082.f3103);
                return c1046M112082;
            }
            if (!obj.getClass().isArray()) {
                throw new C1305(c1212, c0903, StringFog.decrypt("0X+Ze/ncG8/1YZ51/5UQ3rR+nnb4nwzQ5HnLZP6IXtzsfZlx+I8X1votzA==\n", "lA3rFIv8frk=\n") + this + StringFog.decrypt("ZWAT5eQwFEklekf+tjwOQmIBbrH5J11GLHpG/+U8DVctKEf08mkSRSg/UOW2\n", "QlozkZZJfSc=\n") + obj, null);
            }
            ((Object[]) obj)[c1046M11208.m11167().intValue()] = c1046M112082.f3103;
            return c1046M112082;
        } catch (JSONException e) {
            throw new C1305(c1212, c0903, AbstractC1169.m11281("1A==\n", "8/+ku5aO/SA=\n", new StringBuilder().append(StringFog.decrypt("uXJ2k5yn8AOdbHGdmu77EtxzcZ6d5OccjHQkjJvztRCEcHaZnfT8GpIgIw==\n", "/AAE/O6HlXU=\n")).append(this)), e);
        }
    }
}
