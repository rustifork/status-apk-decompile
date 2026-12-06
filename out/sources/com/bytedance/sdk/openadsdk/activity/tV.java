package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.activity.MY;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.MY.DmF;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.kBB;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends IlO {
    int Cc;
    private boolean vCE;

    @Override // com.bytedance.sdk.openadsdk.activity.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    protected boolean a_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void d_() {
    }

    public tV(MY my, oeT oet, int i, int i2) {
        super(my, oet, i, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO
    public void MY() {
        if (!oeT.Cc(this.EO.MY) && !this.EO.EO) {
            this.EO.YA.IlO(null, "X");
        } else {
            this.EO.YA.IlO(null, TTAdDislikeToast.getSkipText());
        }
        this.EO.YA.Cc(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO, com.bytedance.sdk.openadsdk.activity.vCE
    public void EO(Activity activity) {
        super.EO(activity);
        if (this.EO == null || !MY(this.EO.MY) || IlO(this.EO.MY)) {
            return;
        }
        if (this.vCE) {
            this.vCE = false;
            OOq();
        } else if (this.EO.lMM.nvX()) {
            OOq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public String b_() {
        return "fullscreen_interstitial_ad";
    }

    private boolean IlO(oeT oet) {
        return oet == null || oet.La() == 100.0f;
    }

    private boolean MY(oeT oet) {
        if (oet == null) {
            return false;
        }
        return cl.tV().es(String.valueOf(this.EO.vCE));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO
    protected void EO() {
        final View viewNV = this.EO.DM.NV();
        if (viewNV != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.tV.1
                /* JADX WARN: Removed duplicated region for block: B:28:0x00d9  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onClick(View view) {
                    boolean zCc;
                    if (tV.this.EO.lMM.tl() && tV.this.EO.NV.get()) {
                        boolean zHp = tV.this.EO.nvX.hp();
                        tV.this.EO.lMM.vCE(zHp);
                        tV.this.EO.DM.Cc(8);
                        tV.this.EO.HSR.sendEmptyMessageDelayed(600, 5000L);
                        if (!oeT.EO(tV.this.EO.MY)) {
                            return;
                        }
                        if (oeT.EO(tV.this.EO.MY) && zHp) {
                            return;
                        }
                    }
                    if (!tV.this.EO.MY.pbX()) {
                        zCc = false;
                    } else if (tV.this.EO.MY.xJ()) {
                        if (tV.this.EO.mmj != null) {
                            tV.this.EO.MY.zLG(2);
                            zCc = tV.this.EO.mmj.Cc();
                        }
                    } else if (tV.this.EO.MY.lQ() == 0 && !tV.this.EO.lMM.cl()) {
                        tV.this.EO.MY.zLG(11);
                        if (tV.this.EO.lMM.tV()) {
                            tV.this.EO.MY.zLG(12);
                        }
                        try {
                            tV.this.EO.DM.cl();
                            zCc = true;
                        } catch (Exception unused) {
                            zCc = false;
                        }
                    }
                    if (zCc) {
                        return;
                    }
                    tV.this.EO.lMM.OOq();
                    tV.this.EO.nvX.EV();
                    tV.this.EO.wPn.vCE();
                    tV.this.OOq();
                }
            };
            viewNV.setOnClickListener(onClickListener);
            viewNV.setTag(viewNV.getId(), onClickListener);
        }
        this.EO.YA.IlO(new com.bytedance.sdk.openadsdk.component.reward.top.MY() { // from class: com.bytedance.sdk.openadsdk.activity.tV.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void IlO(View view) {
                if (OOq.lEW(tV.this.EO.MY) && (OOq.cL(tV.this.EO.MY) || tV.this.EO.NV.get())) {
                    if (tV.this.EO.pP.IlO()) {
                        tV.this.EO.pP.IlO(5);
                        return;
                    } else {
                        tV.this.EO.lMM.lEW();
                        return;
                    }
                }
                if (OOq.cL(tV.this.EO.MY) || (es.IlO(tV.this.EO.MY) && !tV.this.EO.zPa.get())) {
                    if (!OOq.lEW(tV.this.EO.MY) && tV.this.EO.pP.IlO()) {
                        tV.this.EO.pP.IlO(4);
                    }
                    tV.this.OOq();
                    return;
                }
                if (tV.this.EO.MY.ey()) {
                    if (tV.this.EO.DM.EV() != null) {
                        tV.this.EO.MY.zLG(2);
                        tV.this.EO.DM.cl();
                        return;
                    }
                    return;
                }
                if (!tV.this.EO.EO && tV.this.EO.MY.pbX() && !tV.this.EO.MY.xJ()) {
                    tV.this.EO.MY.zLG(13);
                    try {
                        tV.this.EO.DM.cl();
                        return;
                    } catch (Exception unused) {
                    }
                }
                tV.this.EO.vAh.oc();
                ea.IlO ilO = new ea.IlO();
                ilO.MY(tV.this.EO.vAh.EV());
                ilO.tV(tV.this.EO.vAh.kBB());
                ilO.EO(tV.this.EO.vAh.ea());
                ilO.EO(3);
                ilO.tV(tV.this.EO.vAh.vAh());
                ilO.IlO(tV.this.EO.vAh.MY());
                com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(tV.this.EO.vAh.Bc(), ilO, tV.this.EO.vAh.Cc());
                kBB.EO(tV.this.EO.vCE);
                tV.this.EO.vAh.IlO("skip", false);
                tV.this.EO.YA.tV(false);
                if (tV.this.EO.EO) {
                    tV.this.IlO(true, 4);
                } else {
                    tV.this.OOq();
                }
                if (tV.this.EO.MY != null && tV.this.EO.MY.QfH() != null && tV.this.EO.vAh != null) {
                    tV.this.EO.MY.QfH().IlO().vCE(tV.this.EO.vAh.EV());
                    tV.this.EO.MY.QfH().IlO().Cc(tV.this.EO.vAh.EV());
                }
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(tV.this.EO.MY, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void IlO(View view, String str) {
                tV.this.EO.uvo = !tV.this.EO.uvo;
                if (tV.this.MY != null && tV.this.MY.tV() != null) {
                    tV.this.MY.tV().IlO(tV.this.EO.uvo);
                }
                tV.this.EO.vAh.IlO(tV.this.EO.uvo, str);
                if (!OOq.es(tV.this.EO.MY) || tV.this.EO.NV.get()) {
                    tV.this.EO.lMM.Cc(tV.this.EO.uvo);
                    if (tV.this.EO.MY == null || tV.this.EO.MY.QfH() == null || tV.this.EO.MY.QfH().IlO() == null || tV.this.EO.vAh == null) {
                        return;
                    }
                    if (tV.this.EO.uvo) {
                        tV.this.EO.MY.QfH().IlO().lEW(tV.this.EO.vAh.EV());
                    } else {
                        tV.this.EO.MY.QfH().IlO().DmF(tV.this.EO.vAh.EV());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void MY(View view) {
                tV.this.EO.vSq.IlO(tV.this.MY);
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

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public boolean IlO(long j, boolean z) {
        Bc bc;
        if (this.lEW.vCE()) {
            if (this.EO.tl != null && this.EO.tl.IlO() != null) {
                bc = this.EO.tl.IlO().getAdShowTime();
            } else {
                bc = new Bc();
            }
            if (this.MY != null && (this.MY instanceof DmF) && !this.EO.Dxv) {
                this.EO.vAh.IlO(((DmF) this.MY).oc(), bc);
            } else {
                this.EO.vAh.IlO(this.EO.tl.MY(), bc);
            }
            HashMap map = new HashMap();
            if (this.EO.tl != null) {
                map.put("dynamic_show_type", Integer.valueOf(this.EO.tl.DmF()));
                JSONObject jSONObjectIlO = this.EO.tl.IlO((JSONObject) null);
                if (jSONObjectIlO != null) {
                    Iterator<String> itKeys = jSONObjectIlO.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            map.put(next, jSONObjectIlO.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            this.EO.vAh.IlO(new EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.tV.3
                boolean IlO;

                @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
                public void IlO(long j2, int i) {
                    if (this.IlO) {
                        return;
                    }
                    this.IlO = true;
                    tV.this.IlO.removeMessages(300);
                    tV.this.hp();
                    tV.this.EO.vAh.IlO(j2, j2);
                    tV.this.EO.tl.MY(true);
                    if (tV.this.EO.MY.vAh() == 36 && tV.this.EO.EO) {
                        tV.this.EO.kBB.EO().tV();
                        com.bytedance.sdk.openadsdk.utils.ea.MY();
                    }
                    if (tV.this.EO.MY.vAh() == 21 && !tV.this.EO.MY.NV()) {
                        tV.this.EO.MY.MY(true);
                        tV.this.EO.DM.cl();
                    }
                    if (tV.this.EO.BO) {
                        MY.Cc ccMY = tV.this.MY(5);
                        ccMY.Cc = true;
                        tV.this.pP().IlO(tV.this, ccMY);
                        return;
                    }
                    if (tV.this.EO.EO) {
                        if (tV.this.EO.MY.FNH()) {
                            if (tV.this.EO.tl.DmF() == 1) {
                                tV.this.EO.YA.EO();
                                return;
                            }
                            return;
                        } else {
                            tV.this.IlO(false, 5);
                            if (oeT.Cc(tV.this.EO.MY)) {
                                return;
                            }
                            tV.this.EO.vAh.IlO("skip", true);
                            return;
                        }
                    }
                    if (oeT.Cc(tV.this.EO.MY)) {
                        tV.this.OOq();
                        return;
                    }
                    if (tV.this.EO.tl == null || tV.this.EO.tl.IlO() == null) {
                        return;
                    }
                    tV.this.EO.tl.IlO().setTime("0", 0, 0, false);
                    if (tV.this.EO.tl.lEW()) {
                        tV.this.EO.YA.IlO("0", "X");
                        tV.this.EO.YA.Cc(true);
                        tV.this.EO.YA.EO();
                    }
                }

                @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
                public void MY(long j2, int i) {
                    tV.this.IlO.removeMessages(300);
                    if (tV.this.EO.DM.ea != null) {
                        tV.this.EO.DM.ea.NV();
                    }
                    if (tV.this.EO.vAh.vCE()) {
                        tV.this.Cc();
                        return;
                    }
                    tV.this.EO.vAh.cL();
                    new Object[]{"fullscreen_interstitial_ad", "onError、、、、、、、、"};
                    tV.this.EO.tl.IlO(true);
                    MY myPP = tV.this.pP();
                    tV tVVar = tV.this;
                    myPP.IlO(tVVar, tVVar.MY(3));
                }

                @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
                public void IlO() {
                    tV.this.IlO.removeMessages(300);
                    tV.this.hp();
                    new Object[]{"fullscreen_interstitial_ad", "onTimeOut、、、、、、、、"};
                    MY myPP = tV.this.pP();
                    tV tVVar = tV.this;
                    myPP.IlO(tVVar, tVVar.MY(6));
                }

                @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
                public void IlO(long j2, long j3) {
                    if (!tV.this.EO.KC && tV.this.EO.vAh.vCE()) {
                        tV.this.EO.vAh.xF();
                    }
                    if (tV.this.EO.NV.get()) {
                        return;
                    }
                    tV.this.IlO.removeMessages(300);
                    if (j2 != tV.this.EO.vAh.rp()) {
                        tV.this.hp();
                    }
                    if (tV.this.EO.vAh.vCE()) {
                        tV.this.EO.vAh.IlO(j2, j3);
                        tV tVVar = tV.this;
                        long j4 = j2 / 1000;
                        tVVar.Cc = (int) (tVVar.EO.vAh.YA() - j4);
                        int i = (int) j4;
                        if ((tV.this.EO.xF.get() || tV.this.EO.EV.get()) && tV.this.EO.vAh.vCE()) {
                            tV.this.EO.vAh.xF();
                        }
                        if (tV.this.EO.tl != null && tV.this.EO.tl.IlO() != null) {
                            tV.this.EO.tl.IlO().setTime(String.valueOf(tV.this.Cc), i, 0, false);
                        }
                        tV.this.IlO((j2 * 1.0f) / j3);
                        if (tV.this.EO.tl.lEW() || tV.this.EO.MY.pS()) {
                            tV.this.EO(i);
                            if (tV.this.Cc >= 0) {
                                tV.this.EO.YA.tV(true);
                                tV.this.EO.YA.IlO(String.valueOf(tV.this.Cc), null);
                            }
                        }
                    }
                }
            });
            return this.EO.vAh.IlO(j, z, map, this.MY);
        }
        Bc bc2 = new Bc();
        bc2.IlO(System.currentTimeMillis(), 1.0f);
        if (this.MY != null && (this.MY instanceof DmF)) {
            this.EO.vAh.IlO(((DmF) this.MY).oc(), bc2);
        } else {
            this.EO.vAh.IlO(this.EO.DM.vCE(), bc2);
        }
        EO.IlO ilO = new EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.tV.4
            boolean IlO;

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO(long j2, int i) {
                if (this.IlO) {
                    return;
                }
                this.IlO = true;
                tV.this.IlO.removeMessages(300);
                tV.this.hp();
                tV.this.EO.vAh.IlO(j2, j2);
                tV.this.EO.es.set(true);
                if (tV.this.EO.MY.SU()) {
                    tV.this.EO.MY.zLG(1);
                    tV.this.EO.DM.cl();
                }
                if (tV.this.EO.MY.vAh() == 21 && !tV.this.EO.MY.NV()) {
                    tV.this.EO.MY.MY(true);
                    tV.this.EO.DM.cl();
                }
                if (tV.this.EO.BO) {
                    MY.Cc ccMY = tV.this.MY(5);
                    ccMY.Cc = true;
                    tV.this.pP().IlO(tV.this, ccMY);
                    return;
                }
                if (tV.this.EO.EO) {
                    if (tV.this.EO.MY.FNH()) {
                        tV.this.EO.YA.EO();
                        return;
                    }
                    tV.this.IlO(false, 5);
                    if (es.MY(tV.this.EO.MY) && tV.this.EO.ts != null) {
                        tV.this.EO.ts.IlO(0L);
                    }
                    if (oeT.Cc(tV.this.EO.MY)) {
                        return;
                    }
                    tV.this.EO.vAh.IlO("skip", true);
                    return;
                }
                if (tV.this.EO.MY.FNH()) {
                    tV.this.EO.YA.EO();
                    return;
                }
                if (!oeT.Cc(tV.this.EO.MY)) {
                    tV.this.EO.vAh.IlO("skip", true);
                }
                tV.this.OOq();
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void MY(long j2, int i) {
                tV.this.IlO.removeMessages(300);
                if (tV.this.EO.DM.ea != null) {
                    tV.this.EO.DM.ea.NV();
                }
                if (tV.this.EO.vAh.vCE()) {
                    tV.this.Cc();
                    return;
                }
                tV.this.EO.vAh.cL();
                MY myPP = tV.this.pP();
                tV tVVar = tV.this;
                myPP.IlO(tVVar, tVVar.MY(3));
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO() {
                tV.this.IlO.removeMessages(300);
                tV.this.hp();
                new Object[]{"fullscreen_interstitial_ad", "onTimeOut、、、、、、、、"};
                MY myPP = tV.this.pP();
                tV tVVar = tV.this;
                myPP.IlO(tVVar, tVVar.MY(6));
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO(long j2, long j3) {
                if (!tV.this.EO.KC && tV.this.EO.vAh.vCE()) {
                    tV.this.EO.vAh.xF();
                }
                if (tV.this.EO.NV.get()) {
                    return;
                }
                tV.this.IlO.removeMessages(300);
                if (j2 != tV.this.EO.vAh.rp()) {
                    tV.this.hp();
                }
                tV.this.EO.vAh.IlO(j2, j3);
                tV tVVar = tV.this;
                long j4 = j2 / 1000;
                tVVar.Cc = (int) (tVVar.EO.vAh.YA() - j4);
                int i = (int) j4;
                if ((tV.this.EO.xF.get() || tV.this.EO.EV.get()) && tV.this.EO.vAh.vCE()) {
                    tV.this.EO.vAh.xF();
                }
                tV.this.EO(i);
                tV.this.IlO((j2 * 1.0f) / j3);
                if (tV.this.Cc >= 0) {
                    tV.this.EO.YA.IlO(String.valueOf(tV.this.Cc), null);
                }
            }
        };
        this.EO.vAh.IlO(ilO);
        if (this.EO.DM.ea != null) {
            this.EO.DM.ea.IlO(ilO);
        }
        return this.EO.vAh.IlO(j, z, null, this.MY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EO(int i) {
        int iIlO = this.EO.MY.IlO();
        if (!cl.tV().Cc(String.valueOf(this.EO.vCE)) || (!oeT.Cc(this.EO.MY) && !this.EO.EO)) {
            if (i >= iIlO) {
                if (!this.EO.ii) {
                    this.EO.IlO(true);
                }
                MY();
                return;
            }
            return;
        }
        if (!this.EO.ii) {
            this.EO.IlO(true);
        }
        if (i <= iIlO) {
            Cc(iIlO - i);
            this.EO.YA.Cc(false);
        } else {
            MY();
        }
    }

    private void Cc(int i) {
        this.EO.YA.IlO(null, new SpannableStringBuilder(String.format(pP.IlO(cl.IlO(), "tt_skip_ad_time_text"), Integer.valueOf(i))));
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void c_() {
        if (this.EO.MY.La() != 100.0f) {
            this.vCE = true;
        }
        vSq();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO
    protected void Bc() {
        oc();
        if (this.lEW.vCE()) {
            this.EO.tl.NV();
        }
    }
}
