package com.inmobi.media;

import android.content.SharedPreferences;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.sdk.InMobiSdk;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.z7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC5023z7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static JSONObject f6857a;
    public static JSONObject b;

    public static final void a(JSONObject jSONObject) {
        Intrinsics.checkNotNullExpressionValue("z7", "TAG");
        String str = "Setting consent object consentObject=" + jSONObject + " publisherConsentObject=" + f6857a;
        if (jSONObject != null) {
            f6857a = jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00c0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final JSONObject b() {
        String string;
        int i;
        JSONObject jSONObject;
        String string2;
        String string3;
        Intrinsics.checkNotNullExpressionValue("z7", "TAG");
        SharedPreferences sharedPreferencesA = Dk.a();
        if (sharedPreferencesA != null) {
            try {
                Intrinsics.checkNotNullExpressionValue("z7", "TAG");
                string = sharedPreferencesA.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, null);
                try {
                    i = sharedPreferencesA.getInt("IABTCF_gdprApplies", -1);
                } catch (Exception unused) {
                    i = -1;
                }
            } catch (Exception unused2) {
                string = null;
            }
            if (string != null) {
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_IAB, string);
                    if (i != -1) {
                        jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, String.valueOf(i));
                    }
                } catch (JSONException unused3) {
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    try {
                        Intrinsics.checkNotNullExpressionValue("z7", "TAG");
                        string2 = sharedPreferencesA.getString("IABConsent_ConsentString", null);
                        try {
                            string3 = sharedPreferencesA.getString("IABConsent_SubjectToGDPR", null);
                        } catch (Exception unused4) {
                            string3 = null;
                        }
                    } catch (Exception unused5) {
                        string2 = null;
                    }
                    if (string2 != null) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(InMobiSdk.IM_GDPR_CONSENT_IAB, string2);
                            if (string3 != null) {
                                jSONObject2.put(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, string3);
                            }
                            jSONObject = jSONObject2;
                        } catch (JSONException unused6) {
                            jSONObject = null;
                        }
                    } else {
                        jSONObject = null;
                    }
                }
                if (jSONObject != null) {
                    return jSONObject;
                }
            } else {
                jSONObject = null;
                if (jSONObject == null) {
                }
                if (jSONObject != null) {
                }
            }
        }
        JSONObject jSONObject3 = b;
        if (jSONObject3 == null) {
            return f6857a;
        }
        if (f6857a != null) {
            jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = b;
            Iterator<String> itKeys = jSONObject4 != null ? jSONObject4.keys() : null;
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        JSONObject jSONObject5 = b;
                        jSONObject3.put(next, jSONObject5 != null ? jSONObject5.opt(next) : null);
                    } catch (JSONException unused7) {
                    }
                }
            }
            JSONObject jSONObject6 = f6857a;
            Iterator<String> itKeys2 = jSONObject6 != null ? jSONObject6.keys() : null;
            if (itKeys2 != null) {
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    try {
                        JSONObject jSONObject7 = f6857a;
                        jSONObject3.put(next2, jSONObject7 != null ? jSONObject7.opt(next2) : null);
                    } catch (JSONException unused8) {
                    }
                }
            }
        }
        return jSONObject3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a() {
        ?? r0;
        JSONObject jSONObjectB = b();
        if (jSONObjectB != null) {
            if (jSONObjectB.has(InMobiSdk.IM_GDPR_CONSENT_IAB)) {
                r0 = 1;
            } else if (jSONObjectB.has(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE)) {
                try {
                    r0 = jSONObjectB.getBoolean(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE);
                } catch (JSONException unused) {
                    r0 = -1;
                }
            } else {
                r0 = -1;
            }
        }
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(RootConfig.class, "clazz");
        boolean zShouldTransmitRequest = ((RootConfig) AbstractC5020z4.f6856a.a(RootConfig.class)).shouldTransmitRequest();
        Intrinsics.checkNotNullExpressionValue("z7", "TAG");
        String str = "userConsent " + r0 + ", configTransmitRequest " + zShouldTransmitRequest + ", transmitRequestReservation false";
        return r0 == 1 || zShouldTransmitRequest;
    }
}
