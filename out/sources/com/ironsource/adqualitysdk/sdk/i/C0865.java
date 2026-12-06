package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᓖ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0865 {

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static final String f2339;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f2340;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static final String f2341;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static final String f2342;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static final String f2343;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public LinkedHashMap f2344;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public C0903 f2345;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public S0 f2346;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public String f2347;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final String f2348;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final String f2349;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String f2350;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String f2351;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String f2352;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0903 f2353;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject f2354;

    static {
        StringFog.decrypt("8Q9P11szBvfAI07XWDkV\n", "smAhuT5Qcpg=\n");
        StringFog.decrypt("Q8HhBA==\n", "LaCMYaKNJcQ=\n");
        StringFog.decrypt("9WcCXR+yJovwYxQ=\n", "kQ5xLXPTX8U=\n");
        StringFog.decrypt("8GYKcxOPvQ==\n", "hgN4AHrg07E=\n");
        StringFog.decrypt("NwrPtjnu\n", "WmOh5V2Fips=\n");
        StringFog.decrypt("DR9aanux\n", "YH4iOR/aWMk=\n");
        f2343 = StringFog.decrypt("w7Gu5RGZe6veoZPUDKt1od6m\n", "sNXFsX7YHM4=\n");
        f2342 = StringFog.decrypt("qgupFnr4QwGu\n", "3W7LQBOdNEs=\n");
        f2341 = StringFog.decrypt("GI+6P1LD\n", "e+DUTCawx6o=\n");
        StringFog.decrypt("FPUFy/NygAYd6h7a\n", "c5lqqZIew2k=\n");
        f2340 = StringFog.decrypt("SnAEiQCllQ==\n", "JxVp62XX5ik=\n");
        f2339 = StringFog.decrypt("XH0A9VicibJD\n", "MBRzgT3y7MA=\n");
        StringFog.decrypt("6YUcmJlDUlg=\n", "iOFa8fwvNis=\n");
    }

    public C0865(String str, C0903 c0903) {
        this.f2354 = new JSONObject();
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f2354 = jSONObject;
            this.f2353 = c0903;
            this.f2352 = jSONObject.optString(StringFog.decrypt("z8ybLA==\n", "oa32SWEZ1iM=\n"));
            this.f2351 = jSONObject.optString(StringFog.decrypt("EB3a+cE5o6UVGcw=\n", "dHSpia1Y2us=\n"));
            this.f2350 = jSONObject.optString(StringFog.decrypt("K/GERWZoyA==\n", "XZT2Ng8HplU=\n"));
            this.f2349 = jSONObject.optString(StringFog.decrypt("9j8NusCt\n", "m1Zj6aTGypw=\n"));
            this.f2348 = jSONObject.optString(StringFog.decrypt("y+u4GdHr\n", "porASrWAT18=\n"));
            if (jSONObject.has(StringFog.decrypt("0bw32ybWrTLYoyzK\n", "ttBYuUe67l0=\n"))) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(StringFog.decrypt("neU1+rGlWFKU+i7r\n", "+olamNDJGz0=\n"));
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.f2353.m11059(next, jSONObjectOptJSONObject.opt(next));
                }
            }
        } catch (Throwable th) {
            AbstractC0927.m11093(this.f2352, StringFog.decrypt("Sgweaw1I+UpqHxhtEQ+6W2AQAmEcHPVKLx0DahkB/Q==\n", "D35sBH9omjg=\n"), th, null);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final LinkedHashMap m11044() {
        LinkedHashMap linkedHashMap;
        String str = f2339;
        if (this.f2344 == null) {
            JSONObject jSONObjectOptJSONObject = this.f2354.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, new C0787(this.f2352, next, jSONObjectOptJSONObject.optJSONObject(next)));
                }
            } else {
                linkedHashMap = null;
            }
            this.f2344 = linkedHashMap;
        }
        return this.f2344;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0903 m11045() {
        ArrayList arrayList;
        if (this.f2345 == null) {
            C0903 c0903 = new C0903(AbstractC1138.m11243(this.f2354.optJSONObject(f2341), new C0870(this)), this.f2353, true);
            this.f2345 = c0903;
            JSONArray jSONArrayOptJSONArray = this.f2354.optJSONArray(f2340);
            if (jSONArrayOptJSONArray != null) {
                arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strM10898 = AbstractC0488.m10898(jSONArrayOptJSONArray.optString(i));
                    if (strM10898 != null) {
                        arrayList.add(strM10898);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c0903.f2479.put((String) it.next(), null);
                }
            }
        }
        return this.f2345;
    }
}
