package com.ironsource.adqualitysdk.sdk.i;

import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ห, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0761 implements AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ String f2074;

    public C0761(String str) {
        this.f2074 = str;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public final String getCommunicatorId() {
        return this.f2074;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public final void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
    }
}
