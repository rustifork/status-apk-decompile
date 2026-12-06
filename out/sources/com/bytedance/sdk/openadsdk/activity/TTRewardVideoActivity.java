package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.EV;
import com.bytedance.sdk.openadsdk.core.AXM;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.kBB;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.widget.MY;
import com.bytedance.sdk.openadsdk.core.xF;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static String cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private static String f5368cl;
    private static String ea;
    private static String es;
    private static com.bytedance.sdk.openadsdk.IlO.Cc.IlO oeT;
    private static String zPa;
    private String AXM;
    protected com.bytedance.sdk.openadsdk.IlO.Cc.IlO bWL;
    protected int hp;
    private boolean pP;
    protected int rp;
    private String xF;
    private final AtomicBoolean vAh = new AtomicBoolean(false);
    private int kBB = -1;

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean xF() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        oeT = this.bWL;
        if (this.vAh.get() && this.MY != null) {
            this.MY.MY.SZ();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (ea == null) {
                ea = pP.IlO(this, "tt_reward_msg");
                zPa = pP.IlO(this, "tt_msgPlayable");
                f5368cl = pP.IlO(this, "tt_negtiveBtnBtnText");
                cL = pP.IlO(this, "tt_postiveBtnText");
                es = pP.IlO(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            oeT.EO("TTAD.RVA", th.getMessage());
        }
        if (bundle == null || this.MY == null || this.MY.MY == null || !this.MY.MY.AXI()) {
            return;
        }
        this.vAh.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void IlO() {
        super.IlO();
        if (this.vAh.get() || this.MY == null) {
            return;
        }
        this.MY.PTq = new EV(new EV.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.EV.IlO
            public void IlO() {
                if (TTRewardVideoActivity.this.vAh.get() || TTRewardVideoActivity.this.pP) {
                    return;
                }
                TTRewardVideoActivity.this.EO(1);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.MY == null || this.MY.PTq == null) {
            return;
        }
        this.MY.PTq.MY();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void zPa() {
        com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO;
        super.zPa();
        if (this.MY == null || (myIlO = this.MY.tl.IlO()) == null) {
            return;
        }
        myIlO.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.Cc() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.Cc
            public void IlO() {
                TTRewardVideoActivity.this.pP();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.MY == null || this.MY.PTq == null) {
            return;
        }
        this.MY.PTq.IlO();
    }

    protected void IlO(String str) {
        IlO(str, false, 0, "", 0, "");
    }

    protected void finalize() throws Throwable {
        super.finalize();
        oeT = null;
    }

    private void IlO(final String str, final boolean z, final int i, final String str2, final int i2, final String str3) {
        mmj.EO(new lEW("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.MY(0).executeRewardVideoCallback(TTRewardVideoActivity.this.MY.quf, str, z, i, str2, i2, str3);
                } catch (Throwable th) {
                    oeT.EO("TTAD.RVA", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            this.bWL = com.bytedance.sdk.openadsdk.core.pP.IlO().EO();
        }
        if (this.bWL != null || bundle == null) {
            return;
        }
        this.bWL = oeT;
        oeT = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void Cc() {
        this.MY.YA.IlO(null, TTAdDislikeToast.getSkipText());
        this.MY.YA.Cc(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void es() {
        final View viewNV = this.MY.DM.NV();
        if (viewNV != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
                /* JADX WARN: Removed duplicated region for block: B:31:0x00f1  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onClick(View view) {
                    boolean zCc;
                    if (TTRewardVideoActivity.this.MY.lMM.tl() && TTRewardVideoActivity.this.MY.NV.get()) {
                        boolean zHp = TTRewardVideoActivity.this.MY.nvX.hp();
                        TTRewardVideoActivity.this.MY.lMM.vCE(zHp);
                        TTRewardVideoActivity.this.MY.DM.Cc(8);
                        View view2 = viewNV;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.Cc.tV) {
                            ((com.bytedance.sdk.openadsdk.core.Cc.tV) view2).setImageResource(pP.tV(TTRewardVideoActivity.this.MY.gQ, "tt_close_btn"));
                        }
                        TTRewardVideoActivity.this.MY.HSR.sendEmptyMessageDelayed(600, 5000L);
                        if (!com.bytedance.sdk.openadsdk.core.model.oeT.EO(TTRewardVideoActivity.this.MY.MY)) {
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.core.model.oeT.EO(TTRewardVideoActivity.this.MY.MY) && zHp) {
                            return;
                        }
                    }
                    if (!TTRewardVideoActivity.this.MY.MY.pbX()) {
                        zCc = false;
                    } else if (TTRewardVideoActivity.this.MY.MY.xJ()) {
                        if (TTRewardVideoActivity.this.MY.mmj != null) {
                            TTRewardVideoActivity.this.MY.MY.zLG(2);
                            zCc = TTRewardVideoActivity.this.MY.mmj.Cc();
                        }
                    } else if (TTRewardVideoActivity.this.MY.MY.lQ() == 0 && !TTRewardVideoActivity.this.MY.lMM.cl()) {
                        TTRewardVideoActivity.this.MY.MY.zLG(11);
                        if (TTRewardVideoActivity.this.MY.lMM.tV()) {
                            TTRewardVideoActivity.this.MY.MY.zLG(12);
                        }
                        try {
                            TTRewardVideoActivity.this.MY.DM.cl();
                            zCc = true;
                        } catch (Exception unused) {
                            zCc = false;
                        }
                    }
                    if (zCc) {
                        return;
                    }
                    TTRewardVideoActivity.this.MY.lMM.OOq();
                    TTRewardVideoActivity.this.MY.nvX.EV();
                    TTRewardVideoActivity.this.MY.wPn.vCE();
                    if (OOq.tV(TTRewardVideoActivity.this.MY.MY)) {
                        TTRewardVideoActivity.this.IlO(true, true);
                    } else {
                        TTRewardVideoActivity.this.finish();
                    }
                }
            };
            viewNV.setOnClickListener(onClickListener);
            viewNV.setTag(viewNV.getId(), onClickListener);
        }
        this.MY.YA.IlO(new com.bytedance.sdk.openadsdk.component.reward.top.MY() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void IlO(View view) {
                if (TTRewardVideoActivity.this.MY.MY.ey()) {
                    if (TTRewardVideoActivity.this.MY.DM.EV() != null) {
                        TTRewardVideoActivity.this.MY.MY.zLG(2);
                        TTRewardVideoActivity.this.MY.DM.cl();
                        return;
                    }
                    return;
                }
                if (!TTRewardVideoActivity.this.MY.EO && TTRewardVideoActivity.this.MY.MY.pbX() && !TTRewardVideoActivity.this.MY.MY.xJ()) {
                    TTRewardVideoActivity.this.MY.MY.zLG(13);
                    try {
                        TTRewardVideoActivity.this.MY.DM.cl();
                        return;
                    } catch (Exception unused) {
                    }
                }
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.IlO(OOq.EO(tTRewardVideoActivity.MY.MY), false);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void IlO(View view, String str) {
                if (TTRewardVideoActivity.this.EO != null && TTRewardVideoActivity.this.EO.tV() != null) {
                    TTRewardVideoActivity.this.EO.tV().IlO(TTRewardVideoActivity.this.MY.uvo);
                }
                TTRewardVideoActivity.this.MY.uvo = !TTRewardVideoActivity.this.MY.uvo;
                new Object[]{"rewarded_video", "will set is Mute " + TTRewardVideoActivity.this.MY.uvo + " mLastVolume=" + TTRewardVideoActivity.this.MY.dY.IlO()};
                TTRewardVideoActivity.this.MY.vAh.IlO(TTRewardVideoActivity.this.MY.uvo, str);
                if (!OOq.es(TTRewardVideoActivity.this.MY.MY) || TTRewardVideoActivity.this.MY.NV.get()) {
                    TTRewardVideoActivity.this.MY.lMM.Cc(TTRewardVideoActivity.this.MY.uvo);
                    TTRewardVideoActivity.this.MY.pP.vCE(TTRewardVideoActivity.this.MY.uvo);
                    if (TTRewardVideoActivity.this.MY.MY == null || TTRewardVideoActivity.this.MY.MY.QfH() == null || TTRewardVideoActivity.this.MY.MY.QfH().IlO() == null || TTRewardVideoActivity.this.MY.vAh == null) {
                        return;
                    }
                    if (TTRewardVideoActivity.this.MY.uvo) {
                        TTRewardVideoActivity.this.MY.MY.QfH().IlO().lEW(TTRewardVideoActivity.this.MY.vAh.EV());
                    } else {
                        TTRewardVideoActivity.this.MY.MY.QfH().IlO().DmF(TTRewardVideoActivity.this.MY.vAh.EV());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void MY(View view) {
                TTRewardVideoActivity.this.MY.vSq.IlO(TTRewardVideoActivity.this.EO);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final boolean z, boolean z2) {
        if (!z2 && this.pP && this.MY.NV.get()) {
            if (OOq.lEW(this.MY.MY)) {
                this.MY.lMM.lEW();
                return;
            } else if (OOq.NV(this.MY.MY)) {
                this.MY.pP.cl();
                return;
            }
        }
        if (!cl.tV().Bc(String.valueOf(this.MY.vCE))) {
            if (!z2 && this.MY.NV.get()) {
                if (OOq.lEW(this.MY.MY)) {
                    this.MY.lMM.lEW();
                    return;
                } else if (OOq.NV(this.MY.MY)) {
                    this.MY.pP.cl();
                    return;
                }
            }
            if (z) {
                finish();
                return;
            } else {
                kBB();
                return;
            }
        }
        if (this.vAh.get()) {
            if (this.MY.NV.get()) {
                if (OOq.lEW(this.MY.MY)) {
                    this.MY.lMM.lEW();
                    return;
                } else if (OOq.NV(this.MY.MY)) {
                    this.MY.pP.cl();
                    return;
                }
            }
            if (z) {
                finish();
                return;
            } else {
                kBB();
                return;
            }
        }
        if (OOq.lEW(this.MY.MY) && this.MY.lMM.EV().getVisibility() == 0) {
            this.MY.lMM.lEW();
            return;
        }
        if (OOq.NV(this.MY.MY) && this.MY.lMM.NV().getVisibility() == 0) {
            this.MY.pP.cl();
            return;
        }
        this.MY.xF.set(true);
        this.MY.vAh.xF();
        if (z) {
            this.MY.pP.bWL();
        }
        final com.bytedance.sdk.openadsdk.core.widget.MY my = new com.bytedance.sdk.openadsdk.core.widget.MY(this);
        this.EO.hp = my;
        if (z) {
            this.EO.hp.IlO(zPa).MY(es).EO(f5368cl);
        } else {
            this.EO.hp.IlO(ea).MY(cL).EO(f5368cl);
        }
        this.EO.hp.IlO(new MY.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.MY.IlO
            public void IlO() {
                TTRewardVideoActivity.this.MY.vAh.es();
                if (z) {
                    TTRewardVideoActivity.this.MY.pP.Cc(1000);
                }
                my.dismiss();
                TTRewardVideoActivity.this.MY.xF.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.MY.IlO
            public void MY() {
                my.dismiss();
                TTRewardVideoActivity.this.pP = true;
                TTRewardVideoActivity.this.MY.xF.set(false);
                TTRewardVideoActivity.this.MY.pP.vCE(Integer.MAX_VALUE);
                if (z) {
                    if (OOq.cL(TTRewardVideoActivity.this.MY.MY)) {
                        if (OOq.lEW(TTRewardVideoActivity.this.MY.MY)) {
                            if (TTRewardVideoActivity.this.MY.pP.IlO()) {
                                TTRewardVideoActivity.this.MY.pP.IlO(5);
                                return;
                            } else {
                                TTRewardVideoActivity.this.MY.lMM.lEW();
                                return;
                            }
                        }
                        TTRewardVideoActivity.this.MY.wPn.vCE();
                        if (TTRewardVideoActivity.this.MY.pP.IlO()) {
                            TTRewardVideoActivity.this.MY.pP.IlO(4);
                        }
                        TTRewardVideoActivity.this.finish();
                        return;
                    }
                    if (OOq.vCE(TTRewardVideoActivity.this.MY.MY)) {
                        if (OOq.NV(TTRewardVideoActivity.this.MY.MY)) {
                            TTRewardVideoActivity.this.MY.pP.cl();
                            return;
                        } else {
                            TTRewardVideoActivity.this.MY.wPn.vCE();
                            TTRewardVideoActivity.this.finish();
                            return;
                        }
                    }
                }
                TTRewardVideoActivity.this.kBB();
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void kBB() {
        com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO;
        ea.IlO ilO = new ea.IlO();
        ilO.MY(this.MY.vAh.EV());
        ilO.tV(this.MY.vAh.kBB());
        ilO.EO(this.MY.vAh.ea());
        ilO.EO(3);
        ilO.tV(this.MY.vAh.vAh());
        ilO.IlO(this.MY.vAh.MY());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.MY.vAh.Bc(), ilO, this.MY.vAh.Cc());
        kBB.EO(this.MY.vCE);
        this.MY.vAh.IlO("skip", false);
        if (this.MY.EO) {
            if (es.EO(this.MY.MY) && (myIlO = this.MY.tl.IlO()) != null && myIlO.tV == 0) {
                finish();
            } else {
                IlO(true, 4);
            }
            if (es.IlO(this.MY.MY) && !this.MY.zPa.get()) {
            }
        } else {
            finish();
        }
        com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = this.MY.MY.QfH();
        if (ilOQfH != null) {
            com.bytedance.sdk.openadsdk.core.EV.tV tVVarIlO = ilOQfH.IlO();
            long jEV = this.MY.vAh.EV();
            tVVarIlO.vCE(jEV);
            tVVarIlO.Cc(jEV);
        }
        com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this.MY.MY, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void IlO(Intent intent) {
        super.IlO(intent);
        this.xF = intent.getStringExtra("media_extra");
        this.AXM = intent.getStringExtra("user_id");
    }

    public boolean IlO(long j, boolean z) {
        Bc bc = new Bc();
        bc.IlO(System.currentTimeMillis(), 1.0f);
        this.MY.vAh.IlO(this.MY.DM.vCE(), bc);
        EO.IlO ilO = new EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7
            boolean IlO;

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO(long j2, int i) {
                if (this.IlO) {
                    return;
                }
                this.IlO = true;
                TTRewardVideoActivity.this.tV.removeMessages(300);
                TTRewardVideoActivity.this.cL();
                TTRewardVideoActivity.this.vAh();
                TTRewardVideoActivity.this.MY.vAh.IlO(j2, j2);
                TTRewardVideoActivity.this.MY.es.set(true);
                if (TTRewardVideoActivity.this.MY.MY.vAh() == 36 && TTRewardVideoActivity.this.MY.EO) {
                    TTRewardVideoActivity.this.MY.kBB.EO().tV();
                    com.bytedance.sdk.openadsdk.utils.ea.MY();
                }
                if (TTRewardVideoActivity.this.MY.MY.SU()) {
                    TTRewardVideoActivity.this.MY.MY.zLG(1);
                    TTRewardVideoActivity.this.MY.DM.cl();
                }
                if (TTRewardVideoActivity.this.MY.MY.vAh() == 21 && !TTRewardVideoActivity.this.MY.MY.NV()) {
                    TTRewardVideoActivity.this.MY.MY.MY(true);
                    TTRewardVideoActivity.this.MY.DM.cl();
                }
                TTRewardVideoActivity.this.hp = (int) (System.currentTimeMillis() / 1000);
                if (es.tV(TTRewardVideoActivity.this.MY.MY) || es.MY(TTRewardVideoActivity.this.MY.MY) || es.Cc(TTRewardVideoActivity.this.MY.MY)) {
                    TTRewardVideoActivity.this.IlO(false, 5);
                    if (!es.MY(TTRewardVideoActivity.this.MY.MY) || TTRewardVideoActivity.this.MY.ts == null) {
                        return;
                    }
                    TTRewardVideoActivity.this.MY.ts.IlO(0L);
                    return;
                }
                if (es.IlO(TTRewardVideoActivity.this.MY.MY) && !TTRewardVideoActivity.this.MY.zPa.get()) {
                    TTRewardVideoActivity.this.MY.IlO(true);
                    TTRewardVideoActivity.this.MY.YA.Cc(true);
                    return;
                }
                if (TTRewardVideoActivity.this.MY.EO) {
                    if (TTRewardVideoActivity.this.MY.MY.FNH()) {
                        TTRewardVideoActivity.this.MY.YA.EO();
                        return;
                    }
                    TTRewardVideoActivity.this.IlO(false, 5);
                    if (com.bytedance.sdk.openadsdk.core.model.oeT.Cc(TTRewardVideoActivity.this.MY.MY)) {
                        return;
                    }
                    TTRewardVideoActivity.this.MY.vAh.IlO("skip", true);
                    return;
                }
                if (TTRewardVideoActivity.this.MY.MY.FNH()) {
                    TTRewardVideoActivity.this.MY.YA.EO();
                    return;
                }
                if (!com.bytedance.sdk.openadsdk.core.model.oeT.Cc(TTRewardVideoActivity.this.MY.MY)) {
                    TTRewardVideoActivity.this.MY.vAh.IlO("skip", true);
                }
                TTRewardVideoActivity.this.finish();
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void MY(long j2, int i) {
                TTRewardVideoActivity.this.tV.removeMessages(300);
                if (TTRewardVideoActivity.this.MY.DM.ea != null) {
                    TTRewardVideoActivity.this.MY.DM.ea.NV();
                }
                if (TTRewardVideoActivity.this.MY.vAh.vCE()) {
                    TTRewardVideoActivity.this.cl();
                    return;
                }
                TTRewardVideoActivity.this.MY.vAh.cL();
                TTRewardVideoActivity.this.vAh();
                if (TTRewardVideoActivity.this.MY.EO) {
                    TTRewardVideoActivity.this.IlO(false, true, 3);
                } else {
                    TTRewardVideoActivity.this.finish();
                }
                TTRewardVideoActivity.this.MY.vAh.IlO(1 ^ (TTRewardVideoActivity.this.MY.vAh.nvX() ? 1 : 0), 2);
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO() {
                TTRewardVideoActivity.this.tV.removeMessages(300);
                TTRewardVideoActivity.this.cL();
                TTRewardVideoActivity.this.vAh();
                if (TTRewardVideoActivity.this.MY.EO) {
                    TTRewardVideoActivity.this.IlO(false, true, 6);
                } else {
                    TTRewardVideoActivity.this.finish();
                }
                TTRewardVideoActivity.this.MY.vAh.IlO(!TTRewardVideoActivity.this.MY.vAh.nvX() ? 1 : 0, 1 ^ (TTRewardVideoActivity.this.MY.vAh.nvX() ? 1 : 0));
                TTRewardVideoActivity.this.MY.vAh.cL();
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO(long j2, long j3) {
                if (!TTRewardVideoActivity.this.MY.KC && TTRewardVideoActivity.this.MY.vAh.vCE()) {
                    TTRewardVideoActivity.this.MY.vAh.xF();
                }
                if (TTRewardVideoActivity.this.MY.NV.get()) {
                    return;
                }
                TTRewardVideoActivity.this.tV.removeMessages(300);
                if (j2 != TTRewardVideoActivity.this.MY.vAh.rp()) {
                    TTRewardVideoActivity.this.cL();
                }
                TTRewardVideoActivity.this.MY.vAh.IlO(j2, j3);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                long j4 = j2 / 1000;
                double d = j4;
                tTRewardVideoActivity.vCE = (int) (tTRewardVideoActivity.MY.vAh.YA() - d);
                if (TTRewardVideoActivity.this.vCE >= 0) {
                    TTRewardVideoActivity.this.MY.YA.IlO(String.valueOf(TTRewardVideoActivity.this.vCE), null);
                }
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                tTRewardVideoActivity2.vCE = (int) (tTRewardVideoActivity2.MY.vAh.YA() - d);
                int i = (int) j4;
                int iMY = TTRewardVideoActivity.this.MY.MY.MY();
                boolean z2 = iMY >= 0;
                if ((TTRewardVideoActivity.this.MY.xF.get() || TTRewardVideoActivity.this.MY.EV.get()) && TTRewardVideoActivity.this.MY.vAh.vCE()) {
                    TTRewardVideoActivity.this.MY.vAh.xF();
                }
                TTRewardVideoActivity.this.MY.DM.tV(i);
                TTRewardVideoActivity.this.MY(j2, j3);
                if (TTRewardVideoActivity.this.vCE > 0) {
                    TTRewardVideoActivity.this.MY.YA.tV(true);
                    if (z2 && i >= iMY) {
                        TTRewardVideoActivity.this.MY.IlO(true);
                        TTRewardVideoActivity.this.MY.YA.IlO(String.valueOf(TTRewardVideoActivity.this.vCE), TTAdDislikeToast.getSkipText());
                        TTRewardVideoActivity.this.MY.YA.Cc(true);
                        return;
                    }
                    TTRewardVideoActivity.this.MY.YA.IlO(String.valueOf(TTRewardVideoActivity.this.vCE), null);
                }
            }
        };
        this.MY.vAh.IlO(ilO);
        if (this.MY.DM.ea != null) {
            this.MY.DM.ea.IlO(ilO);
        }
        boolean zIlO = this.MY.vAh.IlO(j, z, null, this.EO);
        if (zIlO && !z) {
            this.rp = (int) (System.currentTimeMillis() / 1000);
        }
        return zIlO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void c_() {
        pP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pP() {
        oeT.IlO("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO = this.bWL;
        if (ilO != null) {
            ilO.onAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final boolean z, final int i, final String str, final int i2, final String str2, final int i3) {
        oeT.IlO("BVA", "invoke callback onRewardVerify: " + z + ", " + i + ", " + str + ", " + i2 + ", " + str2 + "; " + this);
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onRewardVerify", z, i, str, i2, str2);
            EV.IlO(this.MY.MY, z, i3);
        } else {
            mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.8
                @Override // java.lang.Runnable
                public void run() {
                    if (TTRewardVideoActivity.this.bWL != null) {
                        TTRewardVideoActivity.this.bWL.IlO(z, i, str, i2, str2);
                        EV.IlO(TTRewardVideoActivity.this.MY.MY, z, i3);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void hp() {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO = this.bWL;
            if (ilO != null) {
                ilO.IlO();
            }
        }
        if (AXM()) {
            this.MY.tl.NV();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void rp() {
        vAh();
    }

    protected void vAh() {
        EO(0);
    }

    protected void EO(final int i) {
        if (this.vAh.get() || this.pP) {
            return;
        }
        this.vAh.set(true);
        if (this.MY.PTq != null) {
            this.MY.PTq.EO();
        }
        if (cl.tV().ea(String.valueOf(this.MY.vCE))) {
            IlO(true, this.MY.MY.wPn(), this.MY.MY.OOq(), 0, "", i);
        } else {
            cl.EO().IlO(tl(), new xF.MY() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.9
                @Override // com.bytedance.sdk.openadsdk.core.xF.MY
                public void IlO(int i2, String str) {
                    TTRewardVideoActivity.this.IlO(false, 0, "", i2, str, i);
                }

                @Override // com.bytedance.sdk.openadsdk.core.xF.MY
                public void IlO(AXM.MY my) {
                    boolean z = my.MY;
                    TTRewardVideoActivity.this.IlO(my.MY, my.EO.IlO(), my.EO.MY(), 0, "", i);
                }
            });
        }
    }

    private JSONObject tl() {
        JSONObject jSONObject = new JSONObject();
        int iPP = (int) this.MY.vAh.pP();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, this.MY.MY.OOq());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, this.MY.MY.wPn());
            jSONObject.put("network", com.bytedance.sdk.component.utils.xF.EO(getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int iQuf = this.MY.MY.quf();
            String strEO = "unKnow";
            if (iQuf == 2) {
                strEO = zLG.MY();
            } else if (iQuf == 1) {
                strEO = zLG.EO();
            }
            jSONObject.put("user_agent", strEO);
            JSONObject jSONObjectDYs = this.MY.MY.DYs();
            jSONObjectDYs.put("gaid", com.bytedance.sdk.openadsdk.es.IlO.MY.IlO.IlO().MY());
            jSONObject.put("extra", jSONObjectDYs);
            jSONObject.put("media_extra", this.xF);
            jSONObject.put("video_duration", this.MY.MY.fdM().vCE());
            jSONObject.put("play_start_ts", this.rp);
            jSONObject.put("play_end_ts", this.hp);
            jSONObject.put(TypedValues.TransitionType.S_DURATION, iPP);
            jSONObject.put("user_id", this.AXM);
            jSONObject.put("trans_id", com.bytedance.sdk.openadsdk.utils.pP.IlO().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            oeT.IlO("TTAD.RVA", "", th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void tV() {
        pP();
        this.MY.MY.Ei();
        this.MY.MY.IlO(true);
        if (com.bytedance.sdk.openadsdk.core.model.oeT.Cc(this.MY.MY)) {
            com.bytedance.sdk.openadsdk.tV.EO.MY(this.MY.MY, this.MY.Cc, this.MY.MY.VC());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(int i) {
        if (i == 10000) {
            vAh();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        OOq();
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("recycleRes");
        }
        this.bWL = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.MY != null) {
            com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO("videoForceBreak", this.MY.MY);
        }
        OOq();
        super.finish();
    }

    private void OOq() {
        if (this.lEW) {
            return;
        }
        this.lEW = true;
        oeT.IlO("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        if (this.MY != null && this.MY.PTq != null) {
            this.MY.PTq.tV();
        }
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO = this.bWL;
        if (ilO != null) {
            ilO.MY();
        }
    }

    protected void IlO(long j, long j2) {
        if (j2 <= 0) {
            return;
        }
        if (this.kBB == -1) {
            this.kBB = Math.min(100, this.MY.MY.vSq());
        }
        if (((j / 1000.0f) / j2) * 100.0f >= this.kBB) {
            vAh();
        }
    }

    public void MY(long j, long j2) {
        boolean z = false;
        if (this.MY != null) {
            if (this.MY.MY.vSq() >= 0 && this.MY.MY.EO() >= 0) {
                z = true;
            }
            if (z) {
                j2 = this.MY.MY.EO();
            }
        }
        long j3 = j + (((long) this.MY.Ea) * 1000);
        if (z) {
            IlO(j3, j2);
            return;
        }
        if (this.kBB == -1) {
            this.kBB = cl.tV().tl(String.valueOf(this.MY.vCE)).vCE;
        }
        if (j2 <= 0) {
            return;
        }
        if (j2 >= 30000 && j3 >= 27000) {
            vAh();
        } else if ((j3 * 100) / j2 >= this.kBB) {
            vAh();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void bWL() {
        int i = cl.tV().tl(String.valueOf(this.MY.vCE)).vCE;
        boolean z = true;
        boolean z2 = false;
        if (OOq.es(this.MY.MY)) {
            if ((1.0d - (((double) this.vCE) / this.MY.vAh.YA())) * 100.0d < i) {
                z = false;
            }
            z2 = z;
        } else {
            boolean z3 = (1.0f - (this.MY.pP.MY() / ((float) this.MY.MY.XvI()))) * 100.0f >= ((float) i);
            int iIlO = cl.tV().IlO(String.valueOf(this.MY.vCE));
            if (iIlO == 0) {
                boolean zVCE = this.MY.lMM.rp().vCE();
                if (this.MY.pP.EO()) {
                    zVCE = true;
                }
                if (!z3 || !zVCE) {
                }
                z2 = z;
            } else if (iIlO == 1) {
                z2 = z3;
            }
        }
        if (z2) {
            vAh();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(boolean z) {
        if (z) {
            vAh();
            return;
        }
        if ((1.0d - (((double) this.vCE) / this.MY.vAh.YA())) * 100.0d >= cl.tV().tl(String.valueOf(this.MY.vCE)).vCE) {
            vAh();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void d_() {
        EO(2);
    }
}
