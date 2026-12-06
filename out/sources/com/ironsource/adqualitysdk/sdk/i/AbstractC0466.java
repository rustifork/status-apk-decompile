package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.UUID;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0466 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String f1008 = StringFog.decrypt("YOF1Oy4YTC524H8kIw0HLXrq\n", "E44aVkJ5Ykk=\n");

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m10890(Context context) {
        String string = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), StringFog.decrypt("y9ZHkCYuW/7D3A==\n", "qrgj4klHP6E=\n"));
        if (string != null) {
            return string;
        }
        AbstractC0522.m10901(StringFog.decrypt("vdTxTayTLr275clrnLcK+afv23qMoT/vkeHfeoyrDPiH\n", "9Ie6COnFb50=\n"), StringFog.decrypt("sTYmQKLiiRjSPzZYpeSOLbwdAWOPyPEltndzebXlwAvSPjZCo/7PGJc9c0Wiog==\n", "8llTLMaMrmw=\n"));
        SharedPreferences sharedPreferences = context.getSharedPreferences(StringFog.decrypt("Vbp21bFiuBAIqns=\n", "Js4Zp9RM02Y=\n"), 0);
        String str = f1008;
        String string2 = sharedPreferences.getString(str, null);
        if (!TextUtils.isEmpty(string2)) {
            return string2;
        }
        String string3 = UUID.randomUUID().toString();
        sharedPreferences.edit().putString(str, string3).commit();
        return string3;
    }
}
