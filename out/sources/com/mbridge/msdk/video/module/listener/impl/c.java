package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.signal.factory.IJSFactory;

/* JADX INFO: compiled from: ContainerViewJSListener.java */
/* JADX INFO: loaded from: classes14.dex */
public class c extends d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IJSFactory f8400n;

    public c(IJSFactory iJSFactory, CampaignEx campaignEx, com.mbridge.msdk.videocommon.entity.c cVar, com.mbridge.msdk.videocommon.download.a aVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i, z);
        this.f8400n = iJSFactory;
        if (iJSFactory == null) {
            this.f8404a = false;
        }
    }

    @Override // com.mbridge.msdk.video.module.listener.impl.d, com.mbridge.msdk.video.module.listener.impl.k, com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
    public void a(int i, Object obj) {
        if (this.f8404a) {
            if (i != 8) {
                if (i == 105) {
                    this.f8400n.getJSNotifyProxy().a(3, obj.toString());
                    i = -1;
                } else if (i == 107) {
                    this.f8400n.getJSContainerModule().showVideoClickView(-1);
                    this.f8400n.getJSVideoModule().setCover(false);
                    this.f8400n.getJSVideoModule().setMiniEndCardState(false);
                    this.f8400n.getJSVideoModule().videoOperate(1);
                } else if (i == 112) {
                    this.f8400n.getJSVideoModule().setCover(true);
                    this.f8400n.getJSVideoModule().setMiniEndCardState(true);
                    this.f8400n.getJSVideoModule().videoOperate(2);
                } else if (i == 115) {
                    com.mbridge.msdk.video.signal.j jSVideoModule = this.f8400n.getJSVideoModule();
                    this.f8400n.getJSContainerModule().resizeMiniCard(jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                }
            } else if (this.f8400n.getJSContainerModule().showAlertWebView()) {
                this.f8400n.getJSVideoModule().alertWebViewShowed();
            } else {
                this.f8400n.getJSVideoModule().showAlertView();
            }
        }
        super.a(i, obj);
    }
}
