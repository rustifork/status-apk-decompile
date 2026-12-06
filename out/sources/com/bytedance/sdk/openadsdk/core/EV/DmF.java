package com.bytedance.sdk.openadsdk.core.EV;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

/* JADX INFO: loaded from: classes9.dex */
public class DmF extends Bc {
    private final MediaEvents Cc;
    private boolean vCE;

    public DmF(AdSession adSession, AdEvents adEvents, View view, MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.Cc = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.EV.Bc
    public void IlO(boolean z, float f) {
        if (z) {
            this.tV = VastProperties.createVastPropertiesForSkippableMedia(f, true, Position.STANDALONE);
        } else {
            this.tV = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        IlO(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.EV.Bc
    public void IlO(float f, boolean z) {
        if (IlO()) {
            this.Cc.start(f, z ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.EV.Bc
    public void IlO(boolean z) {
        this.vCE = z;
        MY(12);
    }

    @Override // com.bytedance.sdk.openadsdk.core.EV.Bc
    public void MY(int i) {
        if (IlO()) {
            switch (i) {
                case 0:
                    this.Cc.pause();
                    break;
                case 1:
                    this.Cc.resume();
                    break;
                case 2:
                case 14:
                    this.Cc.skipped();
                    break;
                case 4:
                    this.Cc.bufferStart();
                    break;
                case 5:
                    this.Cc.bufferFinish();
                    break;
                case 6:
                    this.Cc.firstQuartile();
                    break;
                case 7:
                    this.Cc.midpoint();
                    break;
                case 8:
                    this.Cc.thirdQuartile();
                    break;
                case 9:
                    this.Cc.complete();
                    break;
                case 10:
                    this.Cc.playerStateChange(PlayerState.FULLSCREEN);
                    break;
                case 11:
                    this.Cc.playerStateChange(PlayerState.NORMAL);
                    break;
                case 12:
                    this.Cc.volumeChange(this.vCE ? 0.0f : 1.0f);
                    break;
                case 13:
                    this.Cc.adUserInteraction(InteractionType.CLICK);
                    break;
            }
        }
    }
}
