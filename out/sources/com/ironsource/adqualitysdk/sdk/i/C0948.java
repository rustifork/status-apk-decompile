package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᖿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0948 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0947 f2613;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f2614;

    public C0948(C0947 c0947, JSONObject jSONObject) {
        this.f2613 = c0947;
        this.f2614 = jSONObject;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        String strM11107;
        JSONObject jSONObject;
        C1104 c1104 = this.f2613.f2610;
        JSONObject jSONObject2 = this.f2614;
        c1104.f3258.f2648.m10842(jSONObject2);
        C0962 c0962 = c1104.f3258;
        C1064 c1064 = c0962.f2658;
        C5045b c5045b = c0962.f2660;
        if (((C1095) AbstractC1094.m11178()).f3211) {
            strM11107 = c0962.m11138().m11107();
        } else {
            C0941 c0941M11138 = c0962.m11138();
            synchronized (c0941M11138) {
                jSONObject = c0941M11138.f2635;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(StringFog.decrypt("zBV1\n", "uWcZTwb+XMU=\n"));
            strM11107 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(StringFog.decrypt("Hg==\n", "bgrhu4yCo3g=\n"), c0941M11138.f2597) : c0941M11138.f2597;
        }
        String str = c5045b.f393;
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        StringBuilder sbAppend = sb.append(str).append(StringFog.decrypt("bg==\n", "QUnVLwVDoiU=\n"));
        if (strM11107 == null) {
            strM11107 = "";
        }
        String string = sbAppend.append(strM11107).toString();
        C0962 c09622 = c1104.f3258;
        C5052d0 c5052d0 = c09622.f2656.f1231;
        Context context = c09622.f2650;
        C1095 c1095 = (C1095) AbstractC1094.m11178();
        boolean z = c1095.m11203() && c1095.f3212 != c1095.m11205();
        C1105 c1105 = new C1105(c1104);
        c1064.getClass();
        if (TextUtils.isEmpty(string)) {
            String str2 = C1064.f3129;
            AbstractC0522.m10904(str2, str2, StringFog.decrypt("4/4A+gZlL6nZsBH3GXQvvsPjFfcHIH24x+UE6x4garTC+ATqSlVdkZb/E7gYZXyt2f4S/SJhYbna\n9RO4HWV9uJb+DuxKcH2ywPkF/Q4=\n", "tpBhmGoAD90=\n"), true);
            return;
        }
        C1107 c1107 = new C1107(jSONObject2, string, c5052d0, context, z);
        if (c1064.f3130) {
            AbstractC0522.m10901(C1064.f3129, StringFog.decrypt("xZdWBIP0+OniilIEiLrppraRVReD8fib84lOBJ/uvb7+nVVBov/pvvmKUCyN9Pyu84obFo3pvbr+\njU8Fg+3z\n", "lvg7Yeyanck=\n"));
            return;
        }
        C1065 c1065 = new C1065(c1064, c1105, c1107);
        String str3 = AbstractC0401.f905;
        try {
            Executors.newSingleThreadExecutor().execute(c1065);
        } catch (Throwable th) {
            AbstractC1303.m11318(AbstractC0401.f905, StringFog.decrypt("RBwP4uGkdPpkDQj5+up2omAdBOPwpGXjcgU=\n", "AW59jZOEEYI=\n"), th, false);
        }
    }
}
