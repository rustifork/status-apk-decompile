package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ډ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0670 implements InterfaceC1278 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0523 f1784;

    public C0670(C0523 c0523) {
        this.f1784 = c0523;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1278
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10832() {
        String strM11091;
        C1163 c1163 = this.f1784.f1233.f4042;
        long jM11108 = ((C1095) AbstractC1094.m11178()).f3220.m11108();
        synchronized (c1163) {
            if (c1163.f3428 <= 0 && jM11108 > 0) {
                c1163.f3428 = jM11108;
            }
        }
        AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
        C0918 c0918 = this.f1784.f1233.f4043;
        C1140 c1140 = ((C1095) abstractC1094M11178).f2634;
        c1140.getClass();
        String strDecrypt = StringFog.decrypt("7TVlMuTTJ7fy\n", "mUcEUYGxRtQ=\n");
        String strDecrypt2 = StringFog.decrypt("6J96\n", "37FKuFbfgnw=\n");
        C1173 c1173 = new C1173(c1140);
        c0918.getClass();
        C0872 c0872 = new C0872(strDecrypt, strDecrypt2);
        if (((C1095) AbstractC1094.m11178()).f3219.m10942()) {
            String strM10943 = ((C1095) AbstractC1094.m11178()).f3219.m10943(strDecrypt);
            if (TextUtils.isEmpty(strM10943)) {
                strM11091 = null;
            } else {
                c0872 = new C0871(strDecrypt, strDecrypt2, strM10943);
                strM11091 = c0918.m11091(c0872, c1173);
            }
        } else {
            strM11091 = c0918.m11091(c0872, c1173);
        }
        if (TextUtils.isEmpty(strM11091)) {
            return;
        }
        try {
            c1140.f3362 = new JSONObject(strM11091);
        } catch (JSONException unused) {
        }
    }
}
