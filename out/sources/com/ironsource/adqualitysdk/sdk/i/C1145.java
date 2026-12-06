package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ⅽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1145 extends AbstractC1111 implements InterfaceC0661 {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public JSONObject f3399;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public String f3401;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public boolean f3402;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public String f3405;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f3398 = StringFog.decrypt("a364XqcfQmlIX71Dpw==\n", "JhvcN8ZrKwY=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static final String f3397 = StringFog.decrypt("ZHu+RS7n1h50aqV0D+jVHg==\n", "Fx7KBkGJuHs=\n");

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static final String f3396 = StringFog.decrypt("SWbRCjLXc4ZNd8o7E9hwhg==\n", "LgOlSV25HeM=\n");

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static final String f3395 = StringFog.decrypt("pzA072xhzzqgMCTsbHHRNKY+DsNkYA==\n", "1FVAogkFpls=\n");

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static final String f3394 = StringFog.decrypt("BjVqatcOC5sVNXpp1x4VlRM7UEbfDw==\n", "YVAeJ7JqYvo=\n");

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static final String f3393 = StringFog.decrypt("+hE4uJx8HrvsGjmc\n", "iXRM+fgue80=\n");

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static final String f3392 = StringFog.decrypt("UpW8WRNF+aBQnr19\n", "NfDIGHcXnNY=\n");

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f3391 = StringFog.decrypt("hshkCvth54OZ3nMx7UL8rpE=\n", "9a0QQ4gnku8=\n");

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static final String f3390 = StringFog.decrypt("LXzZgn0KBTMmas65aykeHi4=\n", "Shmtyw5McF8=\n");

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f3389 = StringFog.decrypt("Z+V1LgORAdR55W8KJpQ=\n", "FIABfm/wYrE=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f3388 = StringFog.decrypt("cAX8zLElq2V6BebolCA=\n", "F2CInN1EyAA=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f3387 = StringFog.decrypt("gr30ca+e/ECFt+0=\n", "8diAONzdiTM=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f3386 = StringFog.decrypt("U62ZkRzEulZAp4A=\n", "NMjt2G+HzyU=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f3385 = StringFog.decrypt("VHm6Hlu2oNdKWK8pTw==\n", "JxzOXS7F1Lg=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f3384 = StringFog.decrypt("dwfv84wg6gR9JvrEmA==\n", "EGKbsPlTnms=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f3383 = StringFog.decrypt("uYlABSXZM9u9jUczEsA30aqiVSoy\n", "3uw0R1e2Ur8=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f3382 = StringFog.decrypt("hMPNOIkN\n", "8KyHS+ZjwSE=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public String f3404 = "";

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public double f3403 = -1.0d;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public boolean f3400 = false;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final JSONObject m11253() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(AbstractC1232.f3805, this.f3405);
            double d = this.f3403;
            if (d > -1.0d) {
                jSONObject2.put(AbstractC1232.f3755, d);
            }
            jSONObject2.put(AbstractC1232.f3754, this.f3401);
            JSONObject jSONObject3 = this.f3399;
            if (jSONObject3 != null) {
                jSONObject2.put(AbstractC1232.f3752, jSONObject3);
            }
        } catch (JSONException unused) {
        }
        try {
            if (jSONObject2.length() > 0) {
                if (this.f3400) {
                    jSONObject2.put(AbstractC1232.f3753, true);
                }
                jSONObject.put(AbstractC1232.f3756, jSONObject2);
            }
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m11254() {
        return AbstractC0542.m10928("Kg==\n", "BNBYUm22tos=\n", new StringBuilder().append(StringFog.decrypt("S/4sAwvvIv1ItQ==\n", "JptIamqbS5I=\n")).append(this.f3404), this.f3402 ? StringFog.decrypt("8PO7muS8pGHz6A==\n", "lobX9pff1gQ=\n") : StringFog.decrypt("ms6q8eKz\n", "+K/En4fBHxM=\n"));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0661
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10757(C1212 c1212, String str, ArrayList arrayList, C0765 c0765, C0903 c0903) {
        byte b;
        try {
            switch (str.hashCode()) {
                case -2010356102:
                    b = !str.equals(f3383) ? (byte) -1 : Ascii.SO;
                    break;
                case -1879931215:
                    if (str.equals(f3384)) {
                        b = Ascii.CR;
                        break;
                    }
                    break;
                case -1679773410:
                    if (str.equals(f3389)) {
                        b = 8;
                        break;
                    }
                    break;
                case -1457409854:
                    if (str.equals(f3396)) {
                        b = 1;
                        break;
                    }
                    break;
                case -1105800003:
                    if (str.equals(f3385)) {
                        b = Ascii.FF;
                        break;
                    }
                    break;
                case -1033133001:
                    if (str.equals(f3393)) {
                        b = 4;
                        break;
                    }
                    break;
                case -869156349:
                    if (str.equals(f3382)) {
                        b = Ascii.SI;
                        break;
                    }
                    break;
                case -303276684:
                    if (str.equals(f3394)) {
                        b = 3;
                        break;
                    }
                    break;
                case 91962794:
                    if (str.equals(f3388)) {
                        b = 9;
                        break;
                    }
                    break;
                case 701278346:
                    if (str.equals(f3391)) {
                        b = 6;
                        break;
                    }
                    break;
                case 1006114614:
                    if (str.equals(f3397)) {
                        b = 0;
                        break;
                    }
                    break;
                case 1009851624:
                    if (str.equals(f3395)) {
                        b = 2;
                        break;
                    }
                    break;
                case 1314266045:
                    if (str.equals(f3387)) {
                        b = 10;
                        break;
                    }
                    break;
                case 1402845873:
                    if (str.equals(f3386)) {
                        b = Ascii.VT;
                        break;
                    }
                    break;
                case 1641431166:
                    if (str.equals(f3390)) {
                        b = 7;
                        break;
                    }
                    break;
                case 1712841667:
                    if (str.equals(f3392)) {
                        b = 5;
                        break;
                    }
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            AbstractC0927.m11093(c1212.m11290(), AbstractC1169.m11281("7w==\n", "yPmafOUb/nU=\n", AbstractC0701.m10990("+p7nilJZIhHWgPDFRQEwGsqY/ItHWRgc24X0kUkWOz3emPTFThghEMmJtYhFDT0W28yy\n", "v+yV5SB5VXk=\n", new StringBuilder(), str)), e, null);
        }
        switch (b) {
            case 0:
                this.f3405 = (String) AbstractC1111.m11219(arrayList, 0, String.class);
                return null;
            case 1:
                return this.f3405;
            case 2:
                this.f3404 = (String) AbstractC1111.m11219(arrayList, 0, String.class);
                return null;
            case 3:
                return this.f3404;
            case 4:
                this.f3403 = ((Double) AbstractC1111.m11219(arrayList, 0, Double.class)).doubleValue();
                return null;
            case 5:
                return Double.valueOf(this.f3403);
            case 6:
                this.f3402 = ((Boolean) AbstractC1111.m11219(arrayList, 0, Boolean.class)).booleanValue();
                return null;
            case 7:
                return Boolean.valueOf(this.f3402);
            case 8:
                this.f3401 = (String) AbstractC1111.m11219(arrayList, 0, String.class);
                return null;
            case 9:
                return this.f3401;
            case 10:
                this.f3400 = ((Boolean) AbstractC1111.m11219(arrayList, 0, Boolean.class)).booleanValue();
                return null;
            case 11:
                return Boolean.valueOf(this.f3400);
            case 12:
                this.f3399 = (JSONObject) AbstractC1111.m11219(arrayList, 0, JSONObject.class);
                return null;
            case 13:
                return this.f3399;
            case 14:
                return m11254();
            case 15:
                return m11253();
            default:
                new C5049c0(c1212, c0903, f3398, str).m11027(c1212.m11290());
                return null;
        }
    }
}
