package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class a6 extends t5 {
    private final AppLovinAdLoadListener i;

    public a6(u uVar, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.l lVar) {
        this(uVar, appLovinAdLoadListener, "TaskFetchNextAd", lVar);
    }

    @Override // com.applovin.impl.t5
    protected k5 a(JSONObject jSONObject) {
        return new g6(jSONObject, this.g, this.i, this.f4823a);
    }

    @Override // com.applovin.impl.t5
    protected String e() {
        return s0.a(this.f4823a);
    }

    @Override // com.applovin.impl.t5
    protected String f() {
        return s0.b(this.f4823a);
    }

    public a6(u uVar, AppLovinAdLoadListener appLovinAdLoadListener, String str, com.applovin.impl.sdk.l lVar) {
        super(uVar, str, lVar);
        this.i = appLovinAdLoadListener;
    }

    @Override // com.applovin.impl.t5
    protected void a(int i, String str) {
        super.a(i, str);
        AppLovinAdLoadListener appLovinAdLoadListener = this.i;
        if (!(appLovinAdLoadListener instanceof o2)) {
            appLovinAdLoadListener.failedToReceiveAd(i);
        } else {
            ((o2) this.i).failedToReceiveAdV2(new AppLovinError(i, str));
        }
    }
}
