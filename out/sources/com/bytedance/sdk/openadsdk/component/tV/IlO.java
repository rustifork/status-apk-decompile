package com.bytedance.sdk.openadsdk.component.tV;

import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.vSq;
import com.bytedance.sdk.openadsdk.ea.EO;
import com.bytedance.sdk.openadsdk.ea.IlO.tV;
import com.bytedance.sdk.openadsdk.ea.MY;
import com.bytedance.sdk.openadsdk.utils.DM;
import io.ktor.http.ContentDisposition;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public static void IlO(final int i, final int i2) {
        EO.IlO("openad_load_ad_timeout", false, new MY() { // from class: com.bytedance.sdk.openadsdk.component.tV.IlO.1
            @Override // com.bytedance.sdk.openadsdk.ea.MY
            public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i);
                jSONObject.put("user_timeout_time", i2);
                return tV.MY().IlO("openad_load_ad_timeout").MY(jSONObject.toString());
            }
        });
    }

    public static void IlO(oeT oet, int i, int i2, float f) {
        JSONObject jSONObject = new JSONObject();
        try {
            IlO(jSONObject, oet);
            jSONObject.put("openad_creative_type", oeT.Cc(oet) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("total_time", f);
            com.bytedance.sdk.openadsdk.tV.EO.IlO(jSONObject, i2, i);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAppOpenAdReport", "reportSkip json error", e);
        }
        com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, "skip", i, jSONObject);
    }

    public static void IlO(oeT oet, long j, float f, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            IlO(jSONObject, oet);
            jSONObject.put("openad_creative_type", oeT.Cc(oet) ? "video_normal_ad" : "image_normal_ad");
            if (z) {
                double d = f;
                jSONObject.put("video_duration", d);
                jSONObject.put("video_percent", (int) (((j * 1.0d) / 10.0d) / d));
            } else {
                jSONObject.put("image_duration", f);
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAppOpenAdReport", "reportDestroy json error", e);
        }
        com.bytedance.sdk.openadsdk.tV.EO.tV(oet, "destroy", jSONObject);
    }

    public static void IlO(oeT oet) {
        com.bytedance.sdk.openadsdk.tV.EO.tV(oet, "cache_expire", (JSONObject) null);
    }

    public static void MY(oeT oet) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", oeT.Cc(oet) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAppOpenAdReport", "reportCacheLoss json error", e);
        }
        com.bytedance.sdk.openadsdk.tV.EO.tV(oet, "cache_loss", jSONObject);
    }

    public static void IlO(oeT oet, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order", z ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, "download_image_duration", j, jSONObject);
    }

    public static void MY(oeT oet, long j, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ContentDisposition.Parameters.Size, oet.fdM().Cc());
            jSONObject.put("video_duration", oet.fdM().vCE());
            jSONObject.put("order", z ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, "download_video_duration", j, jSONObject);
    }

    public static void IlO(oeT oet, int i, vSq vsq) {
        JSONObject jSONObject = new JSONObject();
        long jVCE = 0;
        try {
            jSONObject.put("openad_creative_type", oeT.Cc(oet) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i);
            if (vsq != null) {
                vsq.MY(DM.MY());
                IlO(jSONObject, oet);
                jSONObject.put("client_start_time", vsq.MY());
                jSONObject.put("sever_time", vsq.tV());
                jSONObject.put("network_time", vsq.EO());
                jSONObject.put("client_end_time", vsq.Cc());
                jSONObject.put("download_resource_duration", vsq.Bc());
                jSONObject.put("resource_source", vsq.lEW());
                jSONObject.put("is_bidding", vsq.IlO ? 1 : 0);
                if (vsq.IlO) {
                    jSONObject.put("load_wait_time", vsq.MY);
                }
                jVCE = vsq.vCE();
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAppOpenAdReport", "reportLoadNetDuration json error", e);
        }
        com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, "load_net_duration", jVCE, jSONObject);
    }

    public static void IlO(oeT oet, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            IlO(jSONObject, oet);
            jSONObject.put("openad_creative_type", oeT.Cc(oet) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, "load_cache_duration", j, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void IlO(JSONObject jSONObject, oeT oet) {
        int i;
        if (oet != null) {
            try {
                i = oet.mV() ? 1 : 0;
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.EO("TTAppOpenAdReport", e.getMessage());
                return;
            }
        }
        jSONObject.put("is_icon_only", i);
    }
}
