package com.bytedance.sdk.openadsdk.core.EV;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class Bc {
    private final AdSession Cc;
    protected String EO;
    protected VastProperties tV;
    private final AdEvents vCE;
    private boolean Bc = false;
    protected boolean IlO = false;
    protected int MY = 0;

    void IlO(float f, boolean z) {
    }

    public void IlO(boolean z) {
    }

    public void IlO(boolean z, float f) {
    }

    void MY(int i) {
    }

    public Bc(AdSession adSession, AdEvents adEvents, View view) {
        this.Cc = adSession;
        this.vCE = adEvents;
        this.EO = adSession.getAdSessionId();
        IlO(view);
    }

    void IlO(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.Cc) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    public void IlO(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.Cc;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    boolean IlO() {
        return this.IlO;
    }

    public void IlO(int i) {
        int i2;
        if (this.Cc == null || this.vCE == null || !Cc.EO()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 || (i2 = this.MY) == 0 || i2 == 4) {
                        return;
                    }
                    this.Cc.finish();
                    this.IlO = false;
                } else {
                    if (this.Bc) {
                        return;
                    }
                    int i3 = this.MY;
                    if (i3 != 1 && i3 != 2) {
                        return;
                    }
                    this.vCE.impressionOccurred();
                    this.Bc = true;
                }
            } else {
                if (this.MY != 0) {
                    return;
                }
                this.Cc.start();
                if (this.tV == null) {
                    this.tV = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                }
                this.vCE.loaded(this.tV);
                this.IlO = true;
                this.tV = null;
            }
        } else {
            if (this.MY != 0) {
                return;
            }
            this.Cc.start();
            this.vCE.loaded();
            this.IlO = true;
        }
        this.MY = i;
    }

    void MY() {
        IlO(1);
    }

    void EO() {
        IlO(4);
    }

    public void tV() {
        IlO(3);
    }

    public void IlO(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            IlO((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }
}
