package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.בּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1192 implements InterfaceC0607 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1095 f3575;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C5052d0 f3576;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ Context f3577;

    public C1192(C1095 c1095, Context context, C5052d0 c5052d0) {
        this.f3575 = c1095;
        this.f3577 = context;
        this.f3576 = c5052d0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0607
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10945(C0885 c0885, String str) {
        JSONObject jSONObject;
        int i = c0885 != null ? c0885.f2446.f2451 : -1;
        AbstractC0522.m10903(StringFog.decrypt("9BgFDU0CBRnIGwEF\n", "pn1oYjlnRnY=\n"), StringFog.decrypt("KgVBl0oAAb8bA1qWXwAFtQERWp8YRhS1AldAnUpWA6hVVw==\n", "b3cz+DggZto=\n") + i);
        if (i != 403) {
            C1095 c1095 = this.f3575;
            int i2 = c1095.f3212;
            c1095.f3212 = i2 + 1;
            if (i2 < c1095.m11205()) {
                C1095 c10952 = this.f3575;
                synchronized (c10952) {
                    jSONObject = c10952.f2635;
                }
                m11282(jSONObject.optInt(StringFog.decrypt("pVeA\n", "xiX0ozLp6pA=\n"), c10952.f3230));
            }
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0607
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10944(C0885 c0885) {
        JSONObject jSONObject;
        int i;
        String str;
        JSONObject jSONObject2;
        try {
            C0888 c0888 = c0885.f2446;
            i = c0888.f2451;
            str = c0888.f2450;
        } catch (Exception e) {
            try {
                AbstractC1303.m11319(StringFog.decrypt("UKkcnS08PW9sqhiV\n", "Asxx8llZfgA=\n"), StringFog.decrypt("PRJkf5Iki6MKE39+hySJpxUPYnXAZ5SsHglxMIp3lKw=\n", "eGAWEOAE+8I=\n"), e, false, true, false);
            } catch (Throwable unused) {
            }
        }
        if (i >= 200 && i <= 299) {
            if (!TextUtils.isEmpty(c0885.f2447)) {
                jSONObject2 = new JSONObject(c0885.f2447);
            } else {
                jSONObject2 = new JSONObject();
            }
            if (jSONObject2.optBoolean(StringFog.decrypt("8saR\n", "gaL9xD2oRsY=\n"))) {
                C1341.m11361().m11368();
            }
            String strDecrypt = StringFog.decrypt("sp+wgbcEXV2OnLSJ\n", "4Prd7sNhHjI=\n");
            AbstractC0522.m10909(strDecrypt, strDecrypt, StringFog.decrypt("up7R5Dkwx/ich97+fDHR/YyCxOI4Y9fxh43b4GY=\n", "6euyh1xDtJ4=\n"), jSONObject2, true);
            JSONObject jSONObjectM11246 = AbstractC1138.m11246(jSONObject2, false);
            C1095 c1095 = this.f3575;
            long jOptLong = jSONObjectM11246.optLong(StringFog.decrypt("HFwelw==\n", "cD9q5LJ0PiE=\n"), 0L);
            if (!c1095.f3208) {
                C0982 c0982 = c1095.f3224;
                c0982.getClass();
                C0982.m11152().post(new C1003(c0982, C1095.f3201, "" + jOptLong));
                c1095.f3208 = true;
            }
            jSONObjectM11246.remove(StringFog.decrypt("jg/q\n", "/XuZGuCsQ+E=\n"));
            C0982 c09822 = this.f3575.f3224;
            String strDecrypt2 = StringFog.decrypt("ijWVjH/wuoKbN5mKfA==\n", "+Fb64hmZ3aw=\n");
            String string = jSONObjectM11246.toString();
            c09822.getClass();
            C0982.m11152().post(new C0992(c09822, strDecrypt2, string));
            String strDecrypt3 = StringFog.decrypt("c3E=\n", "BwL11gFzo5U=\n");
            String str2 = AbstractC0401.f905;
            jSONObject2.put(strDecrypt3, Calendar.getInstance().getTimeInMillis());
            jSONObject2.put(StringFog.decrypt("n7Y=\n", "6sIphp33TKc=\n"), SystemClock.elapsedRealtime());
            jSONObject2.put(StringFog.decrypt("na+90g==\n", "8MLcpBPALZU=\n"), AbstractC1347.m11382(this.f3577));
            C1095 c10952 = this.f3575;
            long j = c0885.f2445;
            c10952.getClass();
            if (jSONObject2.has(StringFog.decrypt("MeLX\n", "Qpak8Tr8iMg=\n"))) {
                try {
                    jSONObject2.put(StringFog.decrypt("iLLX\n", "+8akL8xtess=\n"), jSONObject2.optLong(StringFog.decrypt("ETOM\n", "Ykf/72mKgBw=\n")) + (j / 2));
                } catch (JSONException unused2) {
                }
            }
            this.f3575.mo11119(jSONObject2);
            this.f3575.m11206();
            this.f3575.m11202();
            C1095 c10953 = this.f3575;
            synchronized (c10953) {
                jSONObject = c10953.f2635;
            }
            m11282(jSONObject.optInt(StringFog.decrypt("jYz+\n", "7u2K94pTqJg=\n"), c10953.f3229));
            if (this.f3575.m11203()) {
                C1095 c10954 = this.f3575;
                if (c10954.f3212 == c10954.m11205()) {
                    AbstractC1303.m11318(StringFog.decrypt("A/sppsgrvww/+C2u\n", "UZ5EybxO/GM=\n"), StringFog.decrypt("j+/sETlg4v294/ICODK29Pzv8AQua7Lv8+77BC5rsu/wqvcJNWar+rDj5AI4MrXyqOK+FzBzq/X8\n4/AOKDKw/q3/+xQo\n", "3IqeZ1wSwps=\n"), (Throwable) null, true);
                    return;
                }
                return;
            }
            return;
        }
        mo10945(c0885, str);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11282(int i) {
        synchronized (this.f3575) {
            if (this.f3575.f3222 != null) {
                AbstractC5073n.m10820(new C1225(this), i);
            }
        }
    }
}
