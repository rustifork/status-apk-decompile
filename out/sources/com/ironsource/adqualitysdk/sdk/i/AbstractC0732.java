package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.র, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0732 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String f1900 = StringFog.decrypt("MwU18L6UqLk=\n", "cnVFpcr9xMo=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String f1899 = StringFog.decrypt("dKI=\n", "BMzy9OtHMdM=\n");

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f1898 = StringFog.decrypt("DMI=\n", "b6QnZBh68sY=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f1897 = StringFog.decrypt("+g4=\n", "jG1NovTmqhk=\n");

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String f1896 = StringFog.decrypt("DjQ=\n", "eFo8R7KT2HQ=\n");

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final String f1895 = StringFog.decrypt("ysk=\n", "rqcK7m6XuLU=\n");

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f1894 = StringFog.decrypt("Ig==\n", "V6MSh+dIWlU=\n");

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f1893 = StringFog.decrypt("BA==\n", "ZdkDKFdl3K0=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static final String f1892 = StringFog.decrypt("cw==\n", "HTvve0x1FbU=\n");

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11004(Context context, JSONObject jSONObject) {
        String packageName = context.getPackageName();
        try {
            jSONObject.put(f1899, packageName);
        } catch (JSONException e) {
            String str = f1900;
            AbstractC0522.m10910(str, str, StringFog.decrypt("G5KoEAYAGJB4nLkYQgxKijyRuDUGTlaKPpL9CA1OVZc3kw==\n", "WP3dfGJuP+Q=\n"), e, null, false);
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            jSONObject.put(f1898, packageManager.getInstallerPackageName(packageName));
        } catch (JSONException e2) {
            AbstractC0522.m10902(f1900, StringFog.decrypt("EbYIIrzfFAtyuBkq+NhdDCa4ESK9wxMPM7oWL7/UExEztBhurN4TFSG2E2D41EENPatHbg==\n", "Utl9TtixM38=\n") + e2.getLocalizedMessage());
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            jSONObject.put(f1897, Integer.toString(packageInfo.versionCode));
            jSONObject.put(f1896, packageInfo.versionName);
        } catch (PackageManager.NameNotFoundException e3) {
            AbstractC0522.m10902(f1900, AbstractC0701.m10990("/G0Fj6vt0uefZRWX7/OU8NRjF4bv7pT93mUVke/lmuGf\n", "vwJw48+D9ZM=\n", new StringBuilder(), packageName).append(StringFog.decrypt("u3517fIpEgahcw==\n", "m1NViIBbfXQ=\n")).append(e3.getLocalizedMessage()).toString());
        } catch (JSONException e4) {
            AbstractC0522.m10902(f1900, StringFog.decrypt("IVeozNqkbJNCWbnEnqs7l0JOuNLNoySJQlGzxtHqP4hCUq7P0ORrghBKstKE6g==\n", "YjjdoL7KS+c=\n") + e4.getLocalizedMessage());
        }
        try {
            jSONObject.put(f1895, packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString());
        } catch (PackageManager.NameNotFoundException e5) {
            AbstractC0522.m10902(f1900, AbstractC0701.m10990("/p2F0vHFYiidlZXKtdskP9aTl9u1xiQy3JWVzLXNKi6d\n", "vfLwvpWrRVw=\n", new StringBuilder(), packageName).append(StringFog.decrypt("90hDRrb8FXTtRQ==\n", "12VjI8SOegY=\n")).append(e5.getLocalizedMessage()).toString());
        } catch (JSONException e6) {
            AbstractC0522.m10902(f1900, StringFog.decrypt("9rt+9ZhTo1CVtW/93Fz0VJW6avSZHe1K07sr7ZMd7lfauiW5mU/2S8fuKw==\n", "tdQLmfw9hCQ=\n") + e6.getLocalizedMessage());
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11003(Context context) {
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        try {
            return packageManager.getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            AbstractC0522.m10902(f1900, AbstractC0701.m10990("dabtMKjoR0IWrv0o7PYBVV2o/zns6wFYV679LuzgD0QW\n", "NsmYXMyGYDY=\n", new StringBuilder(), packageName).append(StringFog.decrypt("8WpErrWSKqjrZw==\n", "0Udky8fgRdo=\n")).append(e.getLocalizedMessage()).toString());
            return null;
        }
    }
}
