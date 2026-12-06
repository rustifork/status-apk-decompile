package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ⅼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1138 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String f3356 = StringFog.decrypt("UruZbzTOS2dr\n", "GOjWIWG6Igs=\n");

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static JSONObject m11246(JSONObject jSONObject, boolean z) {
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                if (z) {
                    jSONObject2.remove(AbstractC1232.f3801);
                }
                return jSONObject2;
            } catch (JSONException unused) {
            }
        }
        return new JSONObject();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11248(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject.put(next, jSONObject2.opt(next));
            } catch (JSONException unused) {
            }
        }
        if (z) {
            jSONObject.remove(AbstractC1232.f3801);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static List m11244(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt != null) {
                arrayList.add(objOpt);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11247(JSONObject jSONObject, int i, HashMap map) {
        try {
            JSONArray jSONArrayNames = jSONObject.names();
            if (jSONArrayNames != null) {
                for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                    String strOptString = jSONArrayNames.optString(i2);
                    Object obj = null;
                    Integer num = map != null ? (Integer) map.get(strOptString) : null;
                    String strM11242 = m11242(jSONObject.opt(strOptString), num != null ? num.intValue() : i);
                    if (strM11242 != null) {
                        if (!strM11242.equals("")) {
                            obj = strM11242;
                        }
                        jSONObject.put(strOptString, obj);
                    }
                }
            }
        } catch (JSONException e) {
            String str = f3356;
            AbstractC0522.m10910(str, str, StringFog.decrypt("fgrQi1nRHldXEcaFX5gGURsS0YtF\n", "O3ii5CvxaDY=\n"), e, null, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11242(Object obj, int i) throws JSONException {
        if (obj instanceof JSONObject) {
            m11247((JSONObject) obj, i, (HashMap) null);
        } else {
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String strM11242 = m11242(jSONArray.opt(i2), i);
                    if (strM11242 != null) {
                        jSONArray.put(i2, strM11242);
                    }
                }
            } else if (obj instanceof String) {
                String str = (String) obj;
                return str.length() > i ? AbstractC1169.m11281("85HZDs86F1u+3oND32E=\n", "3b/3JrtIYjU=\n", new StringBuilder().append(str.substring(0, i))) : str;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static LinkedHashMap m11243(JSONObject jSONObject, C0870 c0870) {
        AbstractC1103 abstractC1103M11269;
        if (jSONObject == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            c0870.getClass();
            try {
                String strOptString = jSONObject.optString(next);
                if (jSONObject.opt(next) instanceof String) {
                    strOptString = StringFog.decrypt("Nw==\n", "FfXr+fWt7uI=\n") + strOptString + StringFog.decrypt("0w==\n", "8T/lLTBWmk4=\n");
                }
                abstractC1103M11269 = new C1167().m11269(AbstractC0836.m11038(c0870.f2359.f2352, strOptString, strOptString));
            } catch (Throwable th) {
                AbstractC0927.m11093(c0870.f2359.f2352, AbstractC0701.m10990("EFHfOwNxWrgnUMQ6FnE=\n", "VSOtVHFRKtk=\n", new StringBuilder(), next).append(StringFog.decrypt("jCXR8Guc6m4=\n", "rEa+nhjo0E4=\n")).append(jSONObject.optString(next)).toString(), th, null);
                abstractC1103M11269 = null;
            }
            linkedHashMap.put(next, abstractC1103M11269);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static JSONObject m11245(int i, int i2, long j, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (j > -1) {
                jSONObject.put(StringFog.decrypt("+g==\n", "gltrArQqf7Q=\n"), i);
                jSONObject.put(StringFog.decrypt("kA==\n", "6RAwiyEcO9o=\n"), i2);
                jSONObject.put(StringFog.decrypt("Ew==\n", "ZxeTwaNS9jg=\n"), j);
                jSONObject.put(StringFog.decrypt("4g==\n", "l2JWY8IJxaI=\n"), j2);
                return jSONObject;
            }
            jSONObject.put(StringFog.decrypt("wg==\n", "unwXaMR43f4=\n"), -1);
            jSONObject.put(StringFog.decrypt("ww==\n", "uh2QHSKXA8c=\n"), -1);
            jSONObject.put(StringFog.decrypt("UA==\n", "JNgKZGs7xyI=\n"), -1);
            jSONObject.put(StringFog.decrypt("XQ==\n", "KO/LEZGgb7Y=\n"), -1);
            return jSONObject;
        } catch (JSONException e) {
            String str = f3356;
            AbstractC0522.m10910(str, str, StringFog.decrypt("ARB8wpDn+XwhA3rEjKC6YiURevmNsvlmZAh9wow=\n", "RGIOreLHmg4=\n"), e, null, false);
            return jSONObject;
        }
    }
}
