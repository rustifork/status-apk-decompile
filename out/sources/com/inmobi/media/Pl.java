package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.appset.AppSetIdInfo;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import com.inmobi.sdk.InMobiSdk;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Pl {
    public static final Map a(Fa mConfigIncludeIdMaskMap) {
        C4989y1 c4989y1;
        String str;
        Intrinsics.checkNotNullParameter(mConfigIncludeIdMaskMap, "mConfigIncludeIdMaskMap");
        HashMap map = new HashMap();
        try {
            if (mConfigIncludeIdMaskMap.a() && (c4989y1 = Mm.f6037a) != null && (str = c4989y1.b) != null) {
                Intrinsics.checkNotNull(str);
                map.put("GPID", str);
            }
            return map;
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("Nm", "getSimpleName(...)");
            return map;
        }
    }

    public static final JSONObject c() {
        return AbstractC5023z7.b();
    }

    public static final Map d() {
        return Y5.f6284a.a(AbstractC4674mk.g);
    }

    public static final String e() {
        return AbstractC4674mk.c;
    }

    public static final String f() {
        Y5.f6284a.getClass();
        return Y5.i;
    }

    public static final String g() {
        return AbstractC4702nk.a();
    }

    public static final Map h() {
        AppSetIdInfo appSetIdInfo = V1.f6219a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        V1.a(linkedHashMap);
        return linkedHashMap;
    }

    public static JSONObject i() {
        final Fa fa = (Fa) b(new Function0() { // from class: com.inmobi.media.Pl$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Pl.j();
            }
        });
        if (fa == null) {
            fa = new Fa(false, 1, null);
        }
        return new JSONObject(a(new Function0() { // from class: com.inmobi.media.Pl$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Pl.a(fa);
            }
        }));
    }

    public static final Fa j() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(RootConfig.class, "clazz");
        return ((RootConfig) AbstractC5020z4.f6856a.a(RootConfig.class)).getIncludeIds();
    }

    public static final JSONObject k() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        return ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getExt();
    }

    public static final String b() {
        SharedPreferences sharedPreferencesA;
        return (AbstractC4674mk.f6581a == null || (sharedPreferencesA = Dk.a()) == null || !sharedPreferencesA.contains("IABGPP_HDR_GppString")) ? "" : String.valueOf(sharedPreferencesA.getString("IABGPP_HDR_GppString", ""));
    }

    public static Object b(Function0 function0) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            return null;
        }
        return objM15024constructorimpl;
    }

    public static JSONObject a(String str) throws JSONException {
        Map mapA = a(new Function0() { // from class: com.inmobi.media.Pl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Pl.d();
            }
        });
        JSONObject jSONObjectPut = new JSONObject().put("compliance", a()).put("u-id-map", i()).put("u-appbid", str);
        String str2 = (String) b(new Function0() { // from class: com.inmobi.media.Pl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Pl.e();
            }
        });
        if (str2 == null) {
            str2 = "";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("im-accid", str2);
        String str3 = (String) b(new Function0() { // from class: com.inmobi.media.Pl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Pl.f();
            }
        });
        if (str3 == null) {
            str3 = "";
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("os-version", str3);
        String str4 = (String) b(new Function0() { // from class: com.inmobi.media.Pl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Pl.g();
            }
        });
        if (str4 == null) {
            str4 = "";
        }
        JSONObject jSONObjectPutOpt = jSONObjectPut3.put("mk-version", str4).putOpt("d-devicemachinehw", mapA.get("d-devicemachinehw")).putOpt("d-t1", mapA.get("d-t1"));
        String str5 = (String) a(new Function0() { // from class: com.inmobi.media.Pl$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Pl.h();
            }
        }).get("d-app-set-id");
        JSONObject jSONObjectPut4 = jSONObjectPutOpt.put("app_set_id", str5 != null ? str5 : "");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
        return jSONObjectPut4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public static JSONObject a() throws JSONException {
        boolean zBooleanValue;
        JSONObject jSONObject = (JSONObject) b(new Function0() { // from class: com.inmobi.media.Pl$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Pl.c();
            }
        });
        HashMap map = new HashMap();
        map.putAll(AbstractC4992y4.f6830a);
        ?? jSONObject2 = new JSONObject();
        ?? BooleanValue = 0;
        if (jSONObject != null && jSONObject.has(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES)) {
            Object objOpt = jSONObject.opt(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES);
            if ((objOpt instanceof String) && ((CharSequence) objOpt).length() == 0) {
                objOpt = null;
            }
            if (objOpt != null) {
                if (objOpt instanceof Boolean) {
                    zBooleanValue = ((Boolean) objOpt).booleanValue();
                } else {
                    zBooleanValue = !(objOpt instanceof Number) ? !((objOpt instanceof String) && (StringsKt.equals((String) objOpt, "true", true) || Intrinsics.areEqual(objOpt, "1"))) : ((Number) objOpt).intValue() == 0;
                }
                jSONObject2.put("gdpr_applies", zBooleanValue);
            }
        }
        if (jSONObject != null && jSONObject.has(InMobiSdk.IM_GDPR_CONSENT_IAB)) {
            String strOptString = jSONObject.optString(InMobiSdk.IM_GDPR_CONSENT_IAB, "");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() == 0) {
                strOptString = null;
            }
            if (strOptString != null) {
                jSONObject2.put("consent_string", strOptString);
            }
        }
        String str = (String) b(new Function0() { // from class: com.inmobi.media.Pl$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Pl.b();
            }
        });
        if (str != null) {
            if (str.length() == 0) {
                str = null;
            }
            if (str != null) {
                jSONObject2.put("gpp", str);
            }
        }
        String str2 = (String) map.get("us_privacy");
        if (str2 != null) {
            if (str2.length() == 0) {
                str2 = null;
            }
            if (str2 != null) {
                jSONObject2.put("us_privacy", str2);
            }
        }
        String str3 = (String) map.get("do_not_sell");
        if (str3 != null) {
            if (str3.length() == 0) {
                str3 = null;
            }
            if (str3 != null) {
                jSONObject2.put("do_not_sell", Intrinsics.areEqual(str3, "1") ? 1 : 0);
            }
        }
        Boolean bool = AbstractC4700ni.b;
        if (bool != null) {
            BooleanValue = bool.booleanValue();
        } else {
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "user_info_store");
                Intrinsics.checkNotNullParameter("user_age_restricted", "key");
                AbstractC4700ni.b = Boolean.valueOf(dbA.f5821a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = AbstractC4700ni.b;
            if (bool2 != null) {
                BooleanValue = bool2.booleanValue();
            }
        }
        jSONObject2.put("age_restricted", BooleanValue);
        if (jSONObject != null) {
            if (jSONObject.length() <= 0) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                jSONObject2.put("consentObject", jSONObject);
            }
        }
        a((JSONObject) jSONObject2);
        return jSONObject2;
    }

    public static void a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = (JSONObject) b(new Function0() { // from class: com.inmobi.media.Pl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Pl.k();
            }
        });
        if (jSONObject2 == null || jSONObject2.length() <= 0) {
            return;
        }
        jSONObject.put("im-ext", jSONObject2);
    }

    public static Map a(Function0 function0) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m15027exceptionOrNullimpl(objM15024constructorimpl) != null) {
            objM15024constructorimpl = MapsKt.emptyMap();
        }
        return (Map) objM15024constructorimpl;
    }
}
