package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Κ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public class C0521 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f1229 = StringFog.decrypt("Bd5QEb4pMOA96GQVqiAq4APfbwGtJC37Ng==\n", "RLoBZN9FWZQ=\n");

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final long f1230;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C5052d0 f1231;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Context f1232;

    public C0521(Context context, C5052d0 c5052d0, long j) {
        this.f1232 = context;
        this.f1231 = c5052d0;
        this.f1230 = j;
        new C1213(context);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject m10900(boolean z) {
        JSONObject jSONObjectMo10899 = mo10899(new JSONObject(), z, true, false);
        try {
            String string = this.f1232.getSharedPreferences(AbstractC5046b0.f396, 0).getString(AbstractC5046b0.f395, null);
            if (!TextUtils.isEmpty(string)) {
                jSONObjectMo10899.put(StringFog.decrypt("+gg3QA==\n", "k2xRKURNxig=\n"), string);
            }
            return jSONObjectMo10899;
        } catch (Throwable th) {
            String str = AbstractC5046b0.f397;
            AbstractC0522.m10910(str, str, StringFog.decrypt("bGrlPIASr9IPZPQ0xCnmz1t8sBGAD6jPS2P5cJATqMxcav4=\n", "LwWQUOR8iKY=\n"), th, null, false);
            return jSONObjectMo10899;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public JSONObject mo10899(JSONObject jSONObject, boolean z, boolean z2, boolean z3) throws JSONException {
        String str;
        String str2;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectM11246 = AbstractC1138.m11246(jSONObject, false);
        if (!TextUtils.isEmpty(this.f1231.f409)) {
            jSONObjectM11246.put(StringFog.decrypt("3oZPi6uI\n", "v/Y/wM7x+S0=\n"), this.f1231.f409);
        } else if (!TextUtils.isEmpty(this.f1231.f408)) {
            jSONObjectM11246.put(StringFog.decrypt("uMdw\n", "344UaCGDIns=\n"), this.f1231.f408);
        }
        String str3 = this.f1231.f405;
        if (!TextUtils.isEmpty(str3)) {
            jSONObjectM11246.put(StringFog.decrypt("oaBi9g==\n", "yNMQlSZuVWE=\n"), str3);
        }
        if (z2) {
            if (this.f1230 > 0) {
                jSONObjectM11246.put(StringFog.decrypt("RG4tgQ==\n", "KA1Z8mPv4bQ=\n"), this.f1230);
            }
            jSONObjectM11246.put(StringFog.decrypt("2MiFmHU=\n", "u6f16BSKZhE=\n"), this.f1231.f404);
            jSONObjectM11246.put(StringFog.decrypt("RCeM\n", "IE74HAye5nY=\n"), this.f1231.f403);
            String strDecrypt = StringFog.decrypt("/BSy\n", "iX3W3+r/MpY=\n");
            C5052d0 c5052d0 = this.f1231;
            synchronized (c5052d0) {
                str = c5052d0.f407;
            }
            jSONObjectM11246.put(strDecrypt, str);
            jSONObjectM11246.put(StringFog.decrypt("9so=\n", "g6mxqPsE6S4=\n"), this.f1231.f406);
            jSONObjectM11246.put(StringFog.decrypt("Mok=\n", "RvPiPd3oul8=\n"), ((double) Calendar.getInstance().getTimeZone().getRawOffset()) / 3600000.0d);
            jSONObjectM11246.put(StringFog.decrypt("E6/X3Ak=\n", "Z9+BuXuBC4E=\n"), IronSourceAdQuality.getSDKVersion());
            String strDecrypt2 = StringFog.decrypt("Yg==\n", "Fj69AENXoQs=\n");
            String str4 = AbstractC0732.f1900;
            try {
                try {
                    Class.forName(StringFog.decrypt("we3r5U1zDmDbseLlSHEGbcfwqJ5WdBNt8u7nsl1v\n", "ooKGyzgdZxQ=\n"));
                    str2 = AbstractC0732.f1894;
                } catch (ClassNotFoundException unused) {
                    Class.forName(StringFog.decrypt("sH1uak/rtgugfXY2Rfz3BLdjdiVK8K0coHZoalX9skuye3Fqdfa2CL9zVzZH+rwHsnFoAV7tvAug\ne2wq\n", "0xIDRCaZ2WU=\n"));
                    str2 = AbstractC0732.f1893;
                }
            } catch (ClassNotFoundException unused2) {
                str2 = AbstractC0732.f1892;
            }
            jSONObjectM11246.put(strDecrypt2, str2);
            jSONObjectM11246.put(StringFog.decrypt("RaRaLKA=\n", "KMs+Scx1VRs=\n"), Build.MODEL);
            jSONObjectM11246.put(StringFog.decrypt("aAzADWpkb1RwH8sK\n", "BW2ueAwFDCA=\n"), Build.MANUFACTURER);
            jSONObjectM11246.put(StringFog.decrypt("NBhgc9Wxzrc=\n", "RHQBB7PevNo=\n"), StringFog.decrypt("3kRZDUln4Q==\n", "vyo9fyYOhZY=\n"));
            String strDecrypt3 = StringFog.decrypt("KBBo\n", "R2Mej5YpJYQ=\n");
            String str5 = AbstractC1347.f4092;
            jSONObjectM11246.put(strDecrypt3, Build.VERSION.RELEASE);
            AbstractC0732.m11004(this.f1232, jSONObjectM11246);
            Context context = this.f1232;
            try {
                if (context.checkCallingOrSelfPermission(StringFog.decrypt("eScrb3gsavdoLD1wfjZ9sHcnYVxUBkuKSxYYVFEMUYpMCBtY\n", "GElPHRdFDtk=\n")) == 0) {
                    AbstractC1138.m11248(jSONObjectM11246, AbstractC1347.m11380(context), false);
                }
            } catch (Throwable th) {
                String str6 = AbstractC1347.f4092;
                AbstractC0522.m10910(str6, str6, StringFog.decrypt("omt1J6aLHHiDcGkv9NwUeo45biayxF1oiDliPrHFCQ==\n", "5xkHSNSrfRw=\n"), th, null, false);
            }
            Context context2 = this.f1232;
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService(StringFog.decrypt("9rCm78PkUITjtrz4\n", "ld/IgaaHJO0=\n"));
                TelephonyManager telephonyManager = (TelephonyManager) context2.getSystemService(StringFog.decrypt("wyP2n2s=\n", "s0uZ8Q4M3EI=\n"));
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
                if (networkInfo != null) {
                    jSONObjectM11246.put(AbstractC1347.f4078, networkInfo.getState());
                    if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                        jSONObjectM11246.put(AbstractC1347.f4077, networkInfo.getType());
                        jSONObjectM11246.put(AbstractC1347.f4076, networkInfo.getTypeName());
                        jSONObjectM11246.put(AbstractC1347.f4075, networkInfo.getSubtype());
                        jSONObjectM11246.put(AbstractC1347.f4074, networkInfo.getSubtypeName());
                        jSONObjectM11246.put(AbstractC1347.f4073, telephonyManager.getNetworkOperator());
                        jSONObjectM11246.put(AbstractC1347.f4072, telephonyManager.getNetworkOperatorName());
                        jSONObjectM11246.put(AbstractC1347.f4071, telephonyManager.getNetworkCountryIso());
                        if (z3) {
                            jSONObjectM11246.put(AbstractC1347.f4070, telephonyManager.getSimOperator());
                            jSONObjectM11246.put(AbstractC1347.f4069, telephonyManager.getSimOperatorName());
                        }
                    }
                }
            } catch (Throwable th2) {
                String str7 = AbstractC1347.f4092;
                AbstractC0522.m10910(str7, str7, StringFog.decrypt("R16kGuGb3fhmRbgSs9bT/mtAs1X61drzIli5VfbN2fJ2\n", "AizWdZO7vJw=\n"), th2, null, false);
            }
            AbstractC1347.m11387(jSONObjectM11246);
            AbstractC1347.m11381(jSONObjectM11246);
            jSONObjectM11246.put(StringFog.decrypt("OgDYGw==\n", "VHe5bXJ45vQ=\n"), z);
            AbstractC1347.m11386(this.f1232, jSONObjectM11246);
            try {
                jSONObjectM11246.put(AbstractC1347.f4083, AbstractC1138.m11246(AbstractC1347.m11383(), false));
            } catch (JSONException unused3) {
            }
            try {
                JSONObject jSONObject2 = new JSONObject(this.f1231.f402);
                jSONObject2.remove(StringFog.decrypt("SNO8JUgQgjl21aEVQw==\n", "KbfNeiF+600=\n"));
                jSONObject2.remove(StringFog.decrypt("9gU0wdxROe/wDT/c3FYz9+YK\n", "g2RQsoMiXJw=\n"));
                if (jSONObject2.length() > 0) {
                    jSONObjectM11246.putOpt(StringFog.decrypt("X+P6Pw==\n", "MpeeS4GwJdA=\n"), jSONObject2);
                }
            } catch (Exception e) {
                String str8 = f1229;
                AbstractC0522.m10910(str8, str8, StringFog.decrypt("vVOEgdrhuHScSJiJiKy8ZJkBko/coPl6i06Yztyu+XWORJia\n", "+CH27qjB2RA=\n"), e, null, false);
            }
        }
        return jSONObjectM11246;
    }
}
