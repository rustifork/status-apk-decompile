package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0972 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final ArrayList f2670;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String f2671;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Class f2672;

    public C0972(Object obj, String str, ArrayList arrayList) {
        if (obj instanceof Class) {
            this.f2672 = (Class) obj;
        } else {
            this.f2672 = obj.getClass();
        }
        this.f2671 = str;
        this.f2670 = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0972.class != obj.getClass()) {
            return false;
        }
        C0972 c0972 = (C0972) obj;
        if (this.f2672.equals(c0972.f2672) && this.f2671.equals(c0972.f2671)) {
            return this.f2670.equals(c0972.f2670);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2670.hashCode() + ((this.f2671.hashCode() + (this.f2672.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(StringFog.decrypt("3xRS8n0PPUP0GEjzZgIWSOk=\n", "knEmmhJreSY=\n"));
        sb.append(StringFog.decrypt("Jq1avqcOgdsng0un/w==\n", "S+I41MJt9Zg=\n")).append(this.f2672);
        sb.append(StringFog.decrypt("1Tx8nUcbhpWdUnC9R1LJ\n", "+RwR0CJv7vo=\n")).append(this.f2671).append('\'');
        sb.append(StringFog.decrypt("fjUfDd5n9FYzZgEp3z0=\n", "UhVyTKwAtzo=\n")).append(this.f2670);
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
