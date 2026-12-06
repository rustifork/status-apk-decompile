package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.MY.DmF;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.kBB;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.pP;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.mmj;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.IlO.EO.MY hp;
    private boolean bWL;
    private com.bytedance.sdk.openadsdk.IlO.EO.MY rp;

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void bWL() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void d_() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean xF() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        hp = this.rp;
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void zPa() {
        com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO;
        super.zPa();
        if (this.MY == null || (myIlO = this.MY.tl.IlO()) == null) {
            return;
        }
        myIlO.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.Cc() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.Cc
            public void IlO() {
                TTFullScreenVideoActivity.this.vAh();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.MY == null || oeT.Cc(this.MY.MY)) {
            return;
        }
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = this.MY.MY.fdM();
        if (myFdM == null) {
            com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my = new com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY();
            my.IlO(10.0d);
            this.MY.MY.IlO(my);
        } else if (myFdM.vCE() <= 0.0d) {
            myFdM.IlO(10.0d);
        }
    }

    private void IlO(final String str) {
        mmj.EO(new lEW("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.MY(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.MY.quf, str);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void IlO(Intent intent) {
        super.IlO(intent);
        this.MY.HTA = intent.getBooleanExtra("is_verity_playable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            this.rp = pP.IlO().tV();
        }
        if (this.rp != null || bundle == null) {
            return;
        }
        this.rp = hp;
        hp = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void es() {
        final View viewNV = this.MY.DM.NV();
        if (viewNV != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                /* JADX WARN: Removed duplicated region for block: B:31:0x00f0  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onClick(View view) {
                    boolean zCc;
                    if (TTFullScreenVideoActivity.this.MY.lMM.tl() && TTFullScreenVideoActivity.this.MY.NV.get()) {
                        boolean zHp = TTFullScreenVideoActivity.this.MY.nvX.hp();
                        TTFullScreenVideoActivity.this.MY.lMM.vCE(zHp);
                        TTFullScreenVideoActivity.this.MY.DM.Cc(8);
                        View view2 = viewNV;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.Cc.tV) {
                            ((com.bytedance.sdk.openadsdk.core.Cc.tV) view2).setImageResource(com.bytedance.sdk.component.utils.pP.tV(TTFullScreenVideoActivity.this.MY.gQ, "tt_close_btn"));
                        }
                        TTFullScreenVideoActivity.this.MY.HSR.sendEmptyMessageDelayed(600, 5000L);
                        if (!oeT.EO(TTFullScreenVideoActivity.this.MY.MY)) {
                            return;
                        }
                        if (oeT.EO(TTFullScreenVideoActivity.this.MY.MY) && zHp) {
                            return;
                        }
                    }
                    if (!TTFullScreenVideoActivity.this.MY.MY.pbX()) {
                        zCc = false;
                    } else if (TTFullScreenVideoActivity.this.MY.MY.xJ()) {
                        if (TTFullScreenVideoActivity.this.MY.mmj != null) {
                            TTFullScreenVideoActivity.this.MY.MY.zLG(2);
                            zCc = TTFullScreenVideoActivity.this.MY.mmj.Cc();
                        }
                    } else if (TTFullScreenVideoActivity.this.MY.MY.lQ() == 0 && !TTFullScreenVideoActivity.this.MY.lMM.cl()) {
                        TTFullScreenVideoActivity.this.MY.MY.zLG(11);
                        if (TTFullScreenVideoActivity.this.MY.lMM.tV()) {
                            TTFullScreenVideoActivity.this.MY.MY.zLG(12);
                        }
                        try {
                            TTFullScreenVideoActivity.this.MY.DM.cl();
                            zCc = true;
                        } catch (Exception unused) {
                            zCc = false;
                        }
                    }
                    if (zCc) {
                        return;
                    }
                    TTFullScreenVideoActivity.this.MY.lMM.OOq();
                    TTFullScreenVideoActivity.this.MY.nvX.EV();
                    TTFullScreenVideoActivity.this.MY.wPn.vCE();
                    TTFullScreenVideoActivity.this.finish();
                }
            };
            viewNV.setOnClickListener(onClickListener);
            viewNV.setTag(viewNV.getId(), onClickListener);
        }
        this.MY.YA.IlO(new com.bytedance.sdk.openadsdk.component.reward.top.MY() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void IlO(View view) {
                com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO;
                if (OOq.vCE(TTFullScreenVideoActivity.this.MY.MY) || (OOq.Cc(TTFullScreenVideoActivity.this.MY.MY) && TTFullScreenVideoActivity.this.MY.pP.lEW(com.bytedance.sdk.openadsdk.component.reward.IlO.lEW.MY))) {
                    if (OOq.NV(TTFullScreenVideoActivity.this.MY.MY)) {
                        TTFullScreenVideoActivity.this.MY.pP.cl();
                        return;
                    }
                    View view2 = viewNV;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                        return;
                    }
                }
                if (OOq.lEW(TTFullScreenVideoActivity.this.MY.MY) && (OOq.cL(TTFullScreenVideoActivity.this.MY.MY) || TTFullScreenVideoActivity.this.MY.NV.get())) {
                    if (TTFullScreenVideoActivity.this.MY.pP.IlO()) {
                        TTFullScreenVideoActivity.this.MY.pP.IlO(5);
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.MY.lMM.lEW();
                        return;
                    }
                }
                if (OOq.cL(TTFullScreenVideoActivity.this.MY.MY) || (es.IlO(TTFullScreenVideoActivity.this.MY.MY) && !TTFullScreenVideoActivity.this.MY.zPa.get())) {
                    if (!OOq.lEW(TTFullScreenVideoActivity.this.MY.MY) && TTFullScreenVideoActivity.this.MY.pP.IlO()) {
                        TTFullScreenVideoActivity.this.MY.pP.IlO(4);
                    }
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                if (TTFullScreenVideoActivity.this.MY.MY.ey()) {
                    if (TTFullScreenVideoActivity.this.MY.DM.EV() != null) {
                        TTFullScreenVideoActivity.this.MY.MY.zLG(2);
                        TTFullScreenVideoActivity.this.MY.DM.cl();
                        return;
                    }
                    return;
                }
                if (!TTFullScreenVideoActivity.this.MY.EO && TTFullScreenVideoActivity.this.MY.MY.pbX() && !TTFullScreenVideoActivity.this.MY.MY.xJ()) {
                    TTFullScreenVideoActivity.this.MY.MY.zLG(13);
                    try {
                        TTFullScreenVideoActivity.this.MY.DM.cl();
                        return;
                    } catch (Exception unused) {
                    }
                }
                ea.IlO ilO = new ea.IlO();
                ilO.MY(TTFullScreenVideoActivity.this.MY.vAh.EV());
                ilO.tV(TTFullScreenVideoActivity.this.MY.vAh.kBB());
                ilO.EO(TTFullScreenVideoActivity.this.MY.vAh.ea());
                ilO.EO(3);
                ilO.tV(TTFullScreenVideoActivity.this.MY.vAh.vAh());
                ilO.IlO(TTFullScreenVideoActivity.this.MY.vAh.MY());
                com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(TTFullScreenVideoActivity.this.MY.vAh.Bc(), ilO, TTFullScreenVideoActivity.this.MY.vAh.Cc());
                kBB.EO(TTFullScreenVideoActivity.this.MY.vCE);
                TTFullScreenVideoActivity.this.MY.vAh.IlO("skip", false);
                TTFullScreenVideoActivity.this.MY.YA.tV(false);
                if (TTFullScreenVideoActivity.this.MY.EO && (!es.EO(TTFullScreenVideoActivity.this.MY.MY) || (myIlO = TTFullScreenVideoActivity.this.MY.tl.IlO()) == null || myIlO.tV != 0)) {
                    TTFullScreenVideoActivity.this.IlO(true, 4);
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
                if (TTFullScreenVideoActivity.this.MY.MY != null && TTFullScreenVideoActivity.this.MY.MY.QfH() != null && TTFullScreenVideoActivity.this.MY.vAh != null) {
                    TTFullScreenVideoActivity.this.MY.MY.QfH().IlO().vCE(TTFullScreenVideoActivity.this.MY.vAh.EV());
                    TTFullScreenVideoActivity.this.MY.MY.QfH().IlO().Cc(TTFullScreenVideoActivity.this.MY.vAh.EV());
                }
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(TTFullScreenVideoActivity.this.MY.MY, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void IlO(View view, String str) {
                TTFullScreenVideoActivity.this.MY.uvo = !TTFullScreenVideoActivity.this.MY.uvo;
                if (TTFullScreenVideoActivity.this.EO != null && TTFullScreenVideoActivity.this.EO.tV() != null) {
                    TTFullScreenVideoActivity.this.EO.tV().IlO(TTFullScreenVideoActivity.this.MY.uvo);
                }
                TTFullScreenVideoActivity.this.MY.vAh.IlO(TTFullScreenVideoActivity.this.MY.uvo, str);
                if (!OOq.es(TTFullScreenVideoActivity.this.MY.MY) || TTFullScreenVideoActivity.this.MY.NV.get()) {
                    TTFullScreenVideoActivity.this.MY.lMM.Cc(TTFullScreenVideoActivity.this.MY.uvo);
                    TTFullScreenVideoActivity.this.MY.pP.vCE(TTFullScreenVideoActivity.this.MY.uvo);
                    if (TTFullScreenVideoActivity.this.MY.MY == null || TTFullScreenVideoActivity.this.MY.MY.QfH() == null || TTFullScreenVideoActivity.this.MY.MY.QfH().IlO() == null || TTFullScreenVideoActivity.this.MY.vAh == null) {
                        return;
                    }
                    if (TTFullScreenVideoActivity.this.MY.uvo) {
                        TTFullScreenVideoActivity.this.MY.MY.QfH().IlO().lEW(TTFullScreenVideoActivity.this.MY.vAh.EV());
                    } else {
                        TTFullScreenVideoActivity.this.MY.MY.QfH().IlO().DmF(TTFullScreenVideoActivity.this.MY.vAh.EV());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void MY(View view) {
                TTFullScreenVideoActivity.this.MY.vSq.IlO(TTFullScreenVideoActivity.this.EO);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void EO(View view) {
                View view2 = viewNV;
                if (view2 != null) {
                    view2.performClick();
                }
            }
        });
    }

    public boolean IlO(long j, boolean z) {
        Bc bc = new Bc();
        bc.IlO(System.currentTimeMillis(), 1.0f);
        if (this.EO != null && (this.EO instanceof DmF)) {
            this.MY.vAh.IlO(((DmF) this.EO).oc(), bc);
        } else {
            this.MY.vAh.IlO(this.MY.DM.vCE(), bc);
        }
        EO.IlO ilO = new EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.5
            boolean IlO;

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO(long j2, int i) {
                if (this.IlO) {
                    return;
                }
                this.IlO = true;
                TTFullScreenVideoActivity.this.tV.removeMessages(300);
                TTFullScreenVideoActivity.this.cL();
                TTFullScreenVideoActivity.this.MY.vAh.IlO(j2, j2);
                TTFullScreenVideoActivity.this.MY.es.set(true);
                if (TTFullScreenVideoActivity.this.MY.MY.vAh() == 36 && TTFullScreenVideoActivity.this.MY.EO) {
                    TTFullScreenVideoActivity.this.MY.kBB.EO().tV();
                    com.bytedance.sdk.openadsdk.utils.ea.MY();
                }
                if (TTFullScreenVideoActivity.this.MY.MY.SU()) {
                    TTFullScreenVideoActivity.this.MY.MY.zLG(1);
                    TTFullScreenVideoActivity.this.MY.DM.cl();
                }
                if (TTFullScreenVideoActivity.this.MY.MY.vAh() == 21 && !TTFullScreenVideoActivity.this.MY.MY.NV()) {
                    TTFullScreenVideoActivity.this.MY.MY.MY(true);
                    TTFullScreenVideoActivity.this.MY.DM.cl();
                }
                if (TTFullScreenVideoActivity.this.MY.EO) {
                    if (TTFullScreenVideoActivity.this.MY.MY.FNH()) {
                        TTFullScreenVideoActivity.this.MY.YA.EO();
                        return;
                    }
                    TTFullScreenVideoActivity.this.IlO(false, 5);
                    if (es.MY(TTFullScreenVideoActivity.this.MY.MY) && TTFullScreenVideoActivity.this.MY.ts != null) {
                        TTFullScreenVideoActivity.this.MY.ts.IlO(0L);
                    }
                    if (oeT.Cc(TTFullScreenVideoActivity.this.MY.MY)) {
                        return;
                    }
                    TTFullScreenVideoActivity.this.MY.vAh.IlO("skip", true);
                    return;
                }
                if (TTFullScreenVideoActivity.this.MY.MY.FNH()) {
                    TTFullScreenVideoActivity.this.MY.YA.EO();
                    return;
                }
                if (!oeT.Cc(TTFullScreenVideoActivity.this.MY.MY)) {
                    TTFullScreenVideoActivity.this.MY.vAh.IlO("skip", true);
                }
                TTFullScreenVideoActivity.this.finish();
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void MY(long j2, int i) {
                TTFullScreenVideoActivity.this.tV.removeMessages(300);
                if (TTFullScreenVideoActivity.this.MY.DM.ea != null) {
                    TTFullScreenVideoActivity.this.MY.DM.ea.NV();
                }
                if (TTFullScreenVideoActivity.this.MY.vAh.vCE()) {
                    TTFullScreenVideoActivity.this.cl();
                    return;
                }
                TTFullScreenVideoActivity.this.MY.vAh.cL();
                new Object[]{"fullscreen_interstitial_ad", "onError、、、、、、、、"};
                if (TTFullScreenVideoActivity.this.MY.EO) {
                    TTFullScreenVideoActivity.this.IlO(false, true, 3);
                    TTFullScreenVideoActivity.this.MY.vAh.IlO(!TTFullScreenVideoActivity.this.MY.vAh.nvX() ? 1 : 0, 2);
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO() {
                TTFullScreenVideoActivity.this.tV.removeMessages(300);
                TTFullScreenVideoActivity.this.cL();
                new Object[]{"fullscreen_interstitial_ad", "onTimeOut、、、、、、、、"};
                if (TTFullScreenVideoActivity.this.MY.EO) {
                    TTFullScreenVideoActivity.this.IlO(false, true, 6);
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
                TTFullScreenVideoActivity.this.MY.vAh.IlO(!TTFullScreenVideoActivity.this.MY.vAh.nvX() ? 1 : 0, 1 ^ (TTFullScreenVideoActivity.this.MY.vAh.nvX() ? 1 : 0));
                TTFullScreenVideoActivity.this.MY.vAh.cL();
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO(long j2, long j3) {
                if (!TTFullScreenVideoActivity.this.MY.KC && TTFullScreenVideoActivity.this.MY.vAh.vCE()) {
                    TTFullScreenVideoActivity.this.MY.vAh.xF();
                }
                if (TTFullScreenVideoActivity.this.MY.NV.get()) {
                    return;
                }
                TTFullScreenVideoActivity.this.tV.removeMessages(300);
                if (j2 != TTFullScreenVideoActivity.this.MY.vAh.rp()) {
                    TTFullScreenVideoActivity.this.cL();
                }
                TTFullScreenVideoActivity.this.MY.vAh.IlO(j2, j3);
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                long j4 = j2 / 1000;
                tTFullScreenVideoActivity.vCE = (int) (tTFullScreenVideoActivity.MY.vAh.YA() - j4);
                int i = (int) j4;
                if ((TTFullScreenVideoActivity.this.MY.xF.get() || TTFullScreenVideoActivity.this.MY.EV.get()) && TTFullScreenVideoActivity.this.MY.vAh.vCE()) {
                    TTFullScreenVideoActivity.this.MY.vAh.xF();
                }
                TTFullScreenVideoActivity.this.EO(i);
                if (TTFullScreenVideoActivity.this.vCE >= 0) {
                    TTFullScreenVideoActivity.this.MY.YA.IlO(String.valueOf(TTFullScreenVideoActivity.this.vCE), null);
                }
            }
        };
        this.MY.vAh.IlO(ilO);
        if (this.MY.DM.ea != null) {
            this.MY.DM.ea.IlO(ilO);
        }
        return this.MY.vAh.IlO(j, z, null, this.EO);
    }

    public void EO(int i) {
        int iIlO = this.MY.MY.IlO();
        if (!cl.tV().Cc(String.valueOf(this.MY.vCE)) || (!oeT.Cc(this.MY.MY) && !this.MY.EO)) {
            if (i >= iIlO) {
                if (!this.MY.ii) {
                    this.MY.IlO(true);
                }
                Cc();
                return;
            }
            return;
        }
        if (!this.MY.ii) {
            this.MY.IlO(true);
        }
        if (i <= iIlO) {
            tV(iIlO - i);
            this.MY.YA.Cc(false);
        } else {
            Cc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void Cc() {
        if (!oeT.Cc(this.MY.MY) && !this.MY.EO) {
            this.MY.YA.IlO(null, "X");
        } else {
            this.MY.YA.IlO(null, TTAdDislikeToast.getSkipText());
        }
        this.MY.YA.Cc(true);
    }

    private void tV(int i) {
        this.MY.YA.IlO(null, String.format(com.bytedance.sdk.component.utils.pP.IlO(cl.IlO(), "tt_skip_ad_time_text"), Integer.valueOf(i)));
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void c_() {
        if (this.MY.MY.La() != 100.0f) {
            this.bWL = true;
        }
        vAh();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void hp() {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.IlO.EO.MY my = this.rp;
            if (my != null) {
                my.IlO();
            }
        }
        if (AXM()) {
            this.MY.tl.NV();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void tV() {
        vAh();
        this.MY.MY.Ei();
        this.MY.MY.IlO(true);
        if (oeT.Cc(this.MY.MY)) {
            com.bytedance.sdk.openadsdk.tV.EO.MY(this.MY.MY, this.MY.Cc, this.MY.MY.VC());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vAh() {
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.EO.MY my = this.rp;
        if (my != null) {
            my.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.MY != null) {
            com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO("videoForceBreak", this.MY.MY);
            this.MY.pP.IlO(this.MY.HTA);
        }
        try {
            kBB();
        } catch (Exception unused) {
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        kBB();
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("recycleRes");
        }
        this.rp = null;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        hp = null;
    }

    private void kBB() {
        if (this.lEW) {
            return;
        }
        this.lEW = true;
        com.bytedance.sdk.component.utils.oeT.IlO("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.EO.MY my = this.rp;
        if (my != null) {
            my.MY();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (this.MY == null || !MY(this.MY.MY) || IlO(this.MY.MY)) {
            return;
        }
        if (this.bWL) {
            this.bWL = false;
            finish();
        } else if (this.MY.lMM.nvX()) {
            finish();
        }
    }

    private boolean IlO(oeT oet) {
        return oet == null || oet.La() == 100.0f;
    }

    private boolean MY(oeT oet) {
        if (oet == null) {
            return false;
        }
        return cl.tV().es(String.valueOf(this.MY.vCE));
    }
}
