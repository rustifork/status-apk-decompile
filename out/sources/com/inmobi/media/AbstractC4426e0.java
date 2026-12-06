package com.inmobi.media;

import android.os.Build;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.CrashConfig;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import com.inmobi.media.core.config.models.TelemetryConfig;
import expo.modules.updates.codesigning.CodeSigningAlgorithmKt;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4426e0 {
    public static void a(String str, String str2, AdResponse adResponse, Z9 z9) {
        Intrinsics.checkNotNullParameter(adResponse, "adResponse");
        if (z9 == null) {
            return;
        }
        try {
            int i = 0;
            AdSet adSet = adResponse.getAdSets().get(0);
            String value = adResponse.getRequestId();
            Intrinsics.checkNotNullParameter(SDKConstants.REQUEST_ID, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            C4445ej c4445ej = z9.f6308a;
            if (c4445ej != null) {
                c4445ej.a(SDKConstants.REQUEST_ID, value);
            }
            String value2 = String.valueOf(adResponse.getPlacementId());
            Intrinsics.checkNotNullParameter(SDKConstants.PARAM_PLACEMENT_ID, "key");
            Intrinsics.checkNotNullParameter(value2, "value");
            C4445ej c4445ej2 = z9.f6308a;
            if (c4445ej2 != null) {
                c4445ej2.a(SDKConstants.PARAM_PLACEMENT_ID, value2);
            }
            String value3 = String.valueOf(str);
            Intrinsics.checkNotNullParameter("adType", "key");
            Intrinsics.checkNotNullParameter(value3, "value");
            C4445ej c4445ej3 = z9.f6308a;
            if (c4445ej3 != null) {
                c4445ej3.a("adType", value3);
            }
            String value4 = String.valueOf(str2);
            Intrinsics.checkNotNullParameter("placementType", "key");
            Intrinsics.checkNotNullParameter(value4, "value");
            C4445ej c4445ej4 = z9.f6308a;
            if (c4445ej4 != null) {
                c4445ej4.a("placementType", value4);
            }
            String value5 = String.valueOf(U1.f6197a);
            Intrinsics.checkNotNullParameter("bundleID", "key");
            Intrinsics.checkNotNullParameter(value5, "value");
            C4445ej c4445ej5 = z9.f6308a;
            if (c4445ej5 != null) {
                c4445ej5.a("bundleID", value5);
            }
            Y5.f6284a.getClass();
            String value6 = (String) Y5.j.getSecond();
            Intrinsics.checkNotNullParameter("deviceOSVersion", "key");
            Intrinsics.checkNotNullParameter(value6, "value");
            C4445ej c4445ej6 = z9.f6308a;
            if (c4445ej6 != null) {
                c4445ej6.a("deviceOSVersion", value6);
            }
            String value7 = Y5.o();
            Intrinsics.checkNotNullParameter("networkType", "key");
            Intrinsics.checkNotNullParameter(value7, "value");
            C4445ej c4445ej7 = z9.f6308a;
            if (c4445ej7 != null) {
                c4445ej7.a("networkType", value7);
            }
            String value8 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(value8, "MODEL");
            Intrinsics.checkNotNullParameter("deviceModel", "key");
            Intrinsics.checkNotNullParameter(value8, "value");
            C4445ej c4445ej8 = z9.f6308a;
            if (c4445ej8 != null) {
                c4445ej8.a("deviceModel", value8);
            }
            String value9 = String.valueOf(AbstractC4674mk.c);
            Intrinsics.checkNotNullParameter("publisherID", "key");
            Intrinsics.checkNotNullParameter(value9, "value");
            C4445ej c4445ej9 = z9.f6308a;
            if (c4445ej9 != null) {
                c4445ej9.a("publisherID", value9);
            }
            Intrinsics.checkNotNullParameter(com.amazon.a.a.o.b.I, "key");
            Intrinsics.checkNotNullParameter("11.4.0", "value");
            C4445ej c4445ej10 = z9.f6308a;
            if (c4445ej10 != null) {
                c4445ej10.a(com.amazon.a.a.o.b.I, "11.4.0");
            }
            String value10 = String.valueOf(AbstractC4702nk.b);
            Intrinsics.checkNotNullParameter("tpName", "key");
            Intrinsics.checkNotNullParameter(value10, "value");
            C4445ej c4445ej11 = z9.f6308a;
            if (c4445ej11 != null) {
                c4445ej11.a("tpName", value10);
            }
            String value11 = String.valueOf(AbstractC4702nk.f6601a);
            Intrinsics.checkNotNullParameter("tpVersion", "key");
            Intrinsics.checkNotNullParameter(value11, "value");
            C4445ej c4445ej12 = z9.f6308a;
            if (c4445ej12 != null) {
                c4445ej12.a("tpVersion", value11);
            }
            Intrinsics.checkNotNullParameter("source", "key");
            Intrinsics.checkNotNullParameter("sdk_android", "value");
            C4445ej c4445ej13 = z9.f6308a;
            if (c4445ej13 != null) {
                c4445ej13.a("source", "sdk_android");
            }
            String value12 = AbstractC4702nk.a();
            Intrinsics.checkNotNullParameter("mkVersion", "key");
            Intrinsics.checkNotNullParameter(value12, "value");
            C4445ej c4445ej14 = z9.f6308a;
            if (c4445ej14 != null) {
                c4445ej14.a("mkVersion", value12);
            }
            String value13 = AbstractC4674mk.b();
            Intrinsics.checkNotNullParameter("webViewUserAgent", "key");
            Intrinsics.checkNotNullParameter(value13, "value");
            C4445ej c4445ej15 = z9.f6308a;
            if (c4445ej15 != null) {
                c4445ej15.a("webViewUserAgent", value13);
            }
            String value14 = String.valueOf(adSet.getIsPod());
            Intrinsics.checkNotNullParameter("sdkAdPod", "key");
            Intrinsics.checkNotNullParameter(value14, "value");
            C4445ej c4445ej16 = z9.f6308a;
            if (c4445ej16 != null) {
                c4445ej16.a("sdkAdPod", value14);
            }
            String value15 = String.valueOf(adSet.getLogEnabled());
            Intrinsics.checkNotNullParameter("isServerSideLogging", "key");
            Intrinsics.checkNotNullParameter(value15, "value");
            C4445ej c4445ej17 = z9.f6308a;
            if (c4445ej17 != null) {
                c4445ej17.a("isServerSideLogging", value15);
            }
            String value16 = adSet.getTransactionId();
            if (value16 == null) {
                value16 = "Not Set";
            }
            Intrinsics.checkNotNullParameter("transactionID", "key");
            Intrinsics.checkNotNullParameter(value16, "value");
            C4445ej c4445ej18 = z9.f6308a;
            if (c4445ej18 != null) {
                c4445ej18.a("transactionID", value16);
            }
            String value17 = a();
            Intrinsics.checkNotNullParameter("configData", "key");
            Intrinsics.checkNotNullParameter(value17, "value");
            C4445ej c4445ej19 = z9.f6308a;
            if (c4445ej19 != null) {
                c4445ej19.a("configData", value17);
            }
            if (adSet.getIsPod()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (adSet.getAds().isEmpty()) {
                    z9.b("AdLogResponseHandler", "no ads. cannot update vitals");
                } else {
                    for (Object obj : adSet.getAds()) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        com.inmobi.media.ads.network.common.model.Ad ad = (com.inmobi.media.ads.network.common.model.Ad) obj;
                        arrayList.add(i, ad.getCreativeId());
                        arrayList2.add(i, ad.getImpressionId());
                        i = i2;
                    }
                    String value18 = CollectionsKt.joinToString$default(arrayList, " , ", null, null, 0, null, null, 62, null);
                    Intrinsics.checkNotNullParameter("creativeID", "key");
                    Intrinsics.checkNotNullParameter(value18, "value");
                    C4445ej c4445ej20 = z9.f6308a;
                    if (c4445ej20 != null) {
                        c4445ej20.a("creativeID", value18);
                    }
                    String value19 = CollectionsKt.joinToString$default(arrayList2, " , ", null, null, 0, null, null, 62, null);
                    Intrinsics.checkNotNullParameter("impressionID", "key");
                    Intrinsics.checkNotNullParameter(value19, "value");
                    C4445ej c4445ej21 = z9.f6308a;
                    if (c4445ej21 != null) {
                        c4445ej21.a("impressionID", value19);
                    }
                }
            } else if (adSet.getAds().isEmpty()) {
                z9.b("AdLogResponseHandler", "no ads. cannot update vitals");
            } else {
                com.inmobi.media.ads.network.common.model.Ad ad2 = adSet.getAds().get(0);
                String value20 = ad2.getCreativeId();
                Intrinsics.checkNotNullParameter("creativeID", "key");
                Intrinsics.checkNotNullParameter(value20, "value");
                C4445ej c4445ej22 = z9.f6308a;
                if (c4445ej22 != null) {
                    c4445ej22.a("creativeID", value20);
                }
                String value21 = ad2.getImpressionId();
                Intrinsics.checkNotNullParameter("impressionID", "key");
                Intrinsics.checkNotNullParameter(value21, "value");
                C4445ej c4445ej23 = z9.f6308a;
                if (c4445ej23 != null) {
                    c4445ej23.a("impressionID", value21);
                }
            }
        } catch (JSONException e) {
            z9.a("AdLogResponseHandler", "error while update vitals", e);
        }
        a(adResponse, z9);
    }

    public static void a(AdResponse adResponse, Z9 z9) {
        try {
            boolean logEnabled = adResponse.getAdSets().get(0).getLogEnabled();
            z9.a("AdLogResponseHandler", "server side logger lever - " + logEnabled);
            z9.a(logEnabled);
        } catch (JSONException e) {
            z9.a("AdLogResponseHandler", "error while setting server-side lever", e);
            z9.a(false);
        }
    }

    public static String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(RootConfig.class, "clazz");
        J4 j42 = AbstractC5020z4.f6856a;
        jSONObject.put(CodeSigningAlgorithmKt.CODE_SIGNING_METADATA_DEFAULT_KEY_ID, ((RootConfig) j42.a(RootConfig.class)).getLastUpdateTimeStamp());
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        jSONObject.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, ((AdConfig) j42.a(AdConfig.class)).getLastUpdateTimeStamp());
        Intrinsics.checkNotNullParameter(TelemetryConfig.class, "clazz");
        jSONObject.put("telemetry", ((TelemetryConfig) j42.a(TelemetryConfig.class)).getLastUpdateTimeStamp());
        Intrinsics.checkNotNullParameter(CrashConfig.class, "clazz");
        jSONObject.put("crashReporting", ((CrashConfig) j42.a(CrashConfig.class)).getLastUpdateTimeStamp());
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        jSONObject.put("signals", ((SignalsConfig) j42.a(SignalsConfig.class)).getLastUpdateTimeStamp());
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
