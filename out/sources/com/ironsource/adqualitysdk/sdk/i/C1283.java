package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺣ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1283 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1271 f3914;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1072 f3915;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1340 f3916;

    public C1283(C1271 c1271, C1340 c1340, C1072 c1072) {
        this.f3914 = c1271;
        this.f3916 = c1340;
        this.f3915 = c1072;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        int iM10918;
        try {
            C1271 c1271 = this.f3914;
            C0982 c0982 = c1271.f3898;
            String str = c1271.f3899 + StringFog.decrypt("Ug==\n", "eAkTZM5TMU8=\n");
            C0584 c0584 = c0982.f2683;
            c0584.getClass();
            try {
                iM10918 = c0584.f1492.m10918(str);
            } catch (Throwable unused) {
                iM10918 = 0;
            }
            this.f3914.getClass();
            if (iM10918 <= 10000) {
                C1271 c12712 = this.f3914;
                C1340 c1340 = this.f3916;
                c12712.getClass();
                String str2 = c12712.f3899 + c1340.f4035;
                if (TextUtils.isEmpty(str2)) {
                    AbstractC0522.m10910(C1271.m11311(this.f3914), StringFog.decrypt("5CWsUu5adWvVJahf\n", "p0TPOosJAQQ=\n"), StringFog.decrypt("Owq4sVox3cgNA7XjWhvPhkgW8aUfLI6bGw2jox09joMKG/GkFSqOhw0ItKEO\n", "b2LRwnpYrug=\n"), null, null, true);
                    C1072 c1072 = this.f3915;
                    if (c1072 != null) {
                        AbstractC5073n.m10816(c1072);
                        return;
                    }
                    return;
                }
                try {
                    String string = this.f3916.m11358().toString();
                    AbstractC0522.m10909(C1271.m11311(this.f3914), StringFog.decrypt("TrowscyuJyJ/ujS8\n", "DdtT2an9U00=\n"), StringFog.decrypt("rGpTZTCsec6AaVpoOrYk\n", "7wswDVnCHu4=\n"), string, true);
                    this.f3914.f3898.m11155(str2, string);
                } catch (JSONException unused2) {
                    C1072 c10722 = this.f3915;
                    if (c10722 != null) {
                        AbstractC5073n.m10816(c10722);
                        return;
                    }
                    return;
                }
            }
        } finally {
            C1072 c10723 = this.f3915;
            if (c10723 != null) {
                AbstractC5073n.m10816(c10723);
            }
        }
    }
}
