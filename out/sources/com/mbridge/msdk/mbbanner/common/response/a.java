package com.mbridge.msdk.mbbanner.common.response;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: BannerResponseHandler.java */
/* JADX INFO: loaded from: classes13.dex */
public abstract class a extends c<JSONObject> {
    private static final String b = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7666a = "";

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.response.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BannerResponseHandler.java */
    class RunnableC1420a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f7667a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;

        /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.response.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BannerResponseHandler.java */
        class RunnableC1421a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f7668a;

            RunnableC1421a(CampaignUnit campaignUnit) {
                this.f7668a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                CampaignUnit campaignUnit = this.f7668a;
                if (campaignUnit != null && campaignUnit.getAds() != null && this.f7668a.getAds().size() > 0) {
                    a.this.a(this.f7668a);
                    if (!TextUtils.isEmpty(a.this.f7666a)) {
                        a.this.saveHbState(1);
                    }
                    a.this.saveRequestTime(this.f7668a.getAds().size());
                    return;
                }
                CampaignUnit campaignUnit2 = this.f7668a;
                String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = RunnableC1420a.this.f7667a.optString("msg");
                }
                RunnableC1420a runnableC1420a = RunnableC1420a.this;
                a.this.a(runnableC1420a.c, msg);
            }
        }

        RunnableC1420a(JSONObject jSONObject, String str, int i) {
            this.f7667a = jSONObject;
            this.b = str;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectOptJSONObject = this.f7667a.optJSONObject("data");
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC1421a("v5".equals(this.b) ? b.parseV5CampaignUnit(jSONObjectOptJSONObject, a.this.f7666a) : b.parseCampaignUnit(jSONObjectOptJSONObject, a.this.f7666a)));
        }
    }

    public abstract void a(int i, String str);

    public abstract void a(CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        q0.c(b, "onFailed errorCode = " + aVar.f7469a);
        a(aVar.f7469a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onSuccess(e<JSONObject> eVar) {
        super.onSuccess(eVar);
        a(eVar.b.b, eVar.c);
    }

    public void a(String str) {
        this.f7666a = str;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        q0.c(b, "parseLoad content = " + jSONObject);
        int iOptInt = jSONObject.optInt("status");
        if (1 == iOptInt) {
            calcRequestTime(System.currentTimeMillis());
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new RunnableC1420a(jSONObject, jSONObject.optString("version"), iOptInt));
            return;
        }
        a(iOptInt, jSONObject.optString("msg"));
    }
}
