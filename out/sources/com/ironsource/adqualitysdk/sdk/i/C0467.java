package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.SystemClock;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʌ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0467 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0461 f1009;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ boolean f1010;

    public C0467(C0461 c0461, boolean z) {
        this.f1009 = c0461;
        this.f1010 = z;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        String strDecrypt;
        HashMap map;
        C0962 c0962 = this.f1009.f995.f992.f798.f790.f4045;
        String strDecrypt2 = StringFog.decrypt("Ep9Z0KZa1g==\n", "Zu8Gucgzoqw=\n");
        C0378 c0378 = this.f1009.f995.f992.f798;
        if (c0378.f793) {
            strDecrypt = c0378.f792;
            if (strDecrypt == null) {
                strDecrypt = StringFog.decrypt("EZ8+kQ==\n", "f+pS/SwjO/A=\n");
            }
        } else {
            strDecrypt = null;
        }
        C0617 c0617 = this.f1009.f995.f992.f798.f790.f4048;
        new C1213(this.f1009.f995.f992.f798.f790.f4050);
        C1341 c1341 = this.f1009.f995.f992.f798.f790;
        Context context = c1341.f4050;
        boolean z = this.f1010;
        C5052d0 c5052d0M11360 = C1341.m11360(c1341);
        String str = AbstractC0517.f1222;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            try {
                jSONObject.put(StringFog.decrypt("z2M=\n", "qRCN9BktdA4=\n"), true);
            } catch (JSONException e) {
                String str2 = AbstractC0517.f1222;
                AbstractC0522.m10910(str2, str2, StringFog.decrypt("GsAwuZYt2VM60za/imqaVTreJ6aLf84BNtwrosRH6W4R\n", "X7JC1uQNuiE=\n"), e, null, false);
            }
        }
        if (c5052d0M11360.f401) {
            jSONObject.put(StringFog.decrypt("avcQUiY=\n", "C4JkO0LPdOM=\n"), true);
        }
        jSONObject.put(StringFog.decrypt("JiCgng==\n", "VlXJ+s9wYxo=\n"), strDecrypt);
        long j = ((C1095) AbstractC1094.m11178()).f3207;
        if (j > 0) {
            String strDecrypt3 = StringFog.decrypt("x2Xh\n", "rheF3NbW+vY=\n");
            String str3 = AbstractC0401.f905;
            jSONObject.put(strDecrypt3, SystemClock.elapsedRealtime() - j);
        }
        AbstractC1138.m11248(jSONObject, c0617.m10957(), false);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            synchronized (c0617) {
                map = c0617.f1573;
            }
            for (String str4 : new HashSet(map.keySet())) {
                jSONObject3.put(str4, (String) c0617.m10958().get(str4));
            }
            jSONObject2.put(StringFog.decrypt("CNdWTw==\n", "baUkPBJJM/c=\n"), jSONObject3);
        } catch (JSONException e2) {
            String str5 = C0617.f1564;
            AbstractC0522.m10910(str5, str5, StringFog.decrypt("bCPFiaMoml1NONmB8WuUV0c01JK+ettcWyPYlKI=\n", "KVG35tEI+zk=\n"), e2, null, false);
        }
        AbstractC1138.m11248(jSONObject, jSONObject2, false);
        c0962.m11141(strDecrypt2, jSONObject);
        C0378 c03782 = this.f1009.f995.f992.f798;
        if (c03782.f791) {
            C0962 c09622 = c03782.f790.f4045;
            c09622.getClass();
            AbstractC5073n.m10816(new C1078(c09622));
        }
    }
}
