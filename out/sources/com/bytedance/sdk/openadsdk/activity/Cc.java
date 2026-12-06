package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.activity.MY;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.AXM;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.kBB;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.widget.MY;
import com.bytedance.sdk.openadsdk.core.xF;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.ea;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends IlO {
    private static String bWL;
    private static String cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private static String f5362cl;
    private static String ea;
    private static String zPa;
    private int AXM;
    int Bc;
    protected int Cc;
    private String es;
    protected int vCE;
    private String xF;

    @Override // com.bytedance.sdk.openadsdk.activity.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    protected boolean a_() {
        return true;
    }

    public Cc(MY my, oeT oet, int i, int i2) {
        super(my, oet, i, i2);
        this.AXM = -1;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO, com.bytedance.sdk.openadsdk.activity.vCE
    public void IlO(Activity activity, MY.Cc cc) {
        super.IlO(activity, cc);
        if (activity.isFinishing()) {
            return;
        }
        Intent intent = activity.getIntent();
        this.xF = intent.getStringExtra("media_extra");
        this.es = intent.getStringExtra("user_id");
        try {
            if (f5362cl == null) {
                f5362cl = pP.IlO(this.EO.gQ, "tt_reward_msg");
                bWL = pP.IlO(this.EO.gQ, "tt_msgPlayable");
                zPa = pP.IlO(this.EO.gQ, "tt_negtiveBtnBtnText");
                cL = pP.IlO(this.EO.gQ, "tt_postiveBtnText");
                ea = pP.IlO(this.EO.gQ, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTAD.RewardAdScene", th.getMessage());
        }
        MY myPP = pP();
        if (this.EO == null || myPP == null) {
            return;
        }
        this.EO.PTq = myPP.MY;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public String b_() {
        return "rewarded_video";
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO
    protected void MY() {
        this.EO.YA.IlO(null, TTAdDislikeToast.getSkipText());
        this.EO.YA.Cc(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO
    protected void EO() {
        final View viewNV = this.EO.DM.NV();
        if (viewNV != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.1
                /* JADX WARN: Removed duplicated region for block: B:28:0x00da  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onClick(View view) {
                    boolean zCc;
                    if (Cc.this.EO.lMM.tl() && Cc.this.EO.NV.get()) {
                        boolean zHp = Cc.this.EO.nvX.hp();
                        Cc.this.EO.lMM.vCE(zHp);
                        Cc.this.EO.DM.Cc(8);
                        Cc.this.EO.HSR.sendEmptyMessageDelayed(600, 5000L);
                        if (!oeT.EO(Cc.this.EO.MY)) {
                            return;
                        }
                        if (oeT.EO(Cc.this.EO.MY) && zHp) {
                            return;
                        }
                    }
                    if (!Cc.this.EO.MY.pbX()) {
                        zCc = false;
                    } else if (Cc.this.EO.MY.xJ()) {
                        if (Cc.this.EO.mmj != null) {
                            Cc.this.EO.MY.zLG(2);
                            zCc = Cc.this.EO.mmj.Cc();
                        }
                    } else if (Cc.this.EO.MY.lQ() == 0 && !Cc.this.EO.lMM.cl()) {
                        Cc.this.EO.MY.zLG(11);
                        if (Cc.this.EO.lMM.tV()) {
                            Cc.this.EO.MY.zLG(12);
                        }
                        try {
                            Cc.this.EO.DM.cl();
                            zCc = true;
                        } catch (Exception unused) {
                            zCc = false;
                        }
                    }
                    if (zCc) {
                        return;
                    }
                    Cc.this.EO.lMM.OOq();
                    Cc.this.EO.nvX.EV();
                    Cc.this.EO.wPn.vCE();
                    if (OOq.tV(Cc.this.EO.MY)) {
                        Cc.this.IlO(true, true, (Runnable) null);
                    } else {
                        Cc.this.OOq();
                    }
                }
            };
            viewNV.setOnClickListener(onClickListener);
            viewNV.setTag(viewNV.getId(), onClickListener);
        }
        this.EO.YA.IlO(new com.bytedance.sdk.openadsdk.component.reward.top.MY() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void IlO(View view) {
                if (Cc.this.EO.MY.ey()) {
                    if (Cc.this.EO.DM.EV() != null) {
                        Cc.this.EO.MY.zLG(2);
                        Cc.this.EO.DM.cl();
                        return;
                    }
                    return;
                }
                if (!Cc.this.EO.EO && Cc.this.EO.MY.pbX() && !Cc.this.EO.MY.xJ()) {
                    Cc.this.EO.MY.zLG(13);
                    try {
                        Cc.this.EO.DM.cl();
                        return;
                    } catch (Exception unused) {
                    }
                }
                Cc cc = Cc.this;
                cc.IlO(OOq.EO(cc.EO.MY), false, (Runnable) null);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void IlO(View view, String str) {
                if (Cc.this.MY != null && Cc.this.MY.tV() != null) {
                    Cc.this.MY.tV().IlO(Cc.this.EO.uvo);
                }
                Cc.this.EO.uvo = !Cc.this.EO.uvo;
                new Object[]{"rewarded_video", "will set is Mute " + Cc.this.EO.uvo + " mLastVolume=" + Cc.this.EO.dY.IlO()};
                Cc.this.EO.vAh.IlO(Cc.this.EO.uvo, str);
                if (!OOq.es(Cc.this.EO.MY) || Cc.this.EO.NV.get()) {
                    Cc.this.EO.lMM.Cc(Cc.this.EO.uvo);
                    if (Cc.this.EO.MY == null || Cc.this.EO.MY.QfH() == null || Cc.this.EO.MY.QfH().IlO() == null || Cc.this.EO.vAh == null) {
                        return;
                    }
                    if (Cc.this.EO.uvo) {
                        Cc.this.EO.MY.QfH().IlO().lEW(Cc.this.EO.vAh.EV());
                    } else {
                        Cc.this.EO.MY.QfH().IlO().DmF(Cc.this.EO.vAh.EV());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.MY
            public void MY(View view) {
                Cc.this.EO.vSq.IlO(Cc.this.MY);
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

    @Override // com.bytedance.sdk.openadsdk.activity.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(int i) {
        if (i == 10000) {
            vAh();
        }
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
            this.EO.vAh.IlO(this.EO.tl.MY(), bc);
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
            this.EO.vAh.IlO(new EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.3
                boolean IlO;

                @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
                public void IlO(long j2, int i) {
                    if (this.IlO) {
                        return;
                    }
                    this.IlO = true;
                    Cc.this.IlO.removeMessages(300);
                    Cc.this.hp();
                    Cc.this.EO.vAh.IlO(j2, j2);
                    Cc.this.EO.tl.MY(true);
                    if (Cc.this.EO.MY.vAh() == 36 && Cc.this.EO.EO) {
                        Cc.this.EO.kBB.EO().tV();
                        ea.MY();
                    }
                    if (Cc.this.EO.MY.vAh() == 21 && !Cc.this.EO.MY.NV()) {
                        Cc.this.EO.MY.MY(true);
                        Cc.this.EO.DM.cl();
                    }
                    if (Cc.this.EO.BO) {
                        MY myPP = Cc.this.pP();
                        Cc cc = Cc.this;
                        myPP.IlO(cc, cc.MY(5));
                    } else if (Cc.this.EO.EO) {
                        if (Cc.this.EO.MY.FNH()) {
                            if (Cc.this.EO.tl.DmF() == 1) {
                                Cc.this.EO.YA.EO();
                            }
                        } else {
                            Cc.this.IlO(false, 5);
                            if (!oeT.Cc(Cc.this.EO.MY)) {
                                Cc.this.EO.vAh.IlO("skip", true);
                            }
                        }
                    } else if (Cc.this.EO.MY.FNH()) {
                        if (Cc.this.EO.tl.DmF() == 1) {
                            Cc.this.EO.YA.EO();
                        }
                    } else {
                        if (!oeT.Cc(Cc.this.EO.MY)) {
                            Cc.this.EO.vAh.IlO("skip", true);
                        }
                        Cc.this.OOq();
                    }
                    Cc.this.Cc = (int) (System.currentTimeMillis() / 1000);
                    if (Cc.this.EO.BO) {
                        return;
                    }
                    Cc.this.vAh();
                }

                @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
                public void MY(long j2, int i) {
                    Cc.this.IlO.removeMessages(300);
                    if (Cc.this.EO.DM.ea != null) {
                        Cc.this.EO.DM.ea.NV();
                    }
                    if (Cc.this.EO.vAh.vCE()) {
                        Cc.this.Cc();
                        return;
                    }
                    Cc.this.vAh();
                    Cc.this.EO.vAh.cL();
                    Cc.this.EO.tl.IlO(true);
                    MY myPP = Cc.this.pP();
                    Cc cc = Cc.this;
                    myPP.IlO(cc, cc.MY(3));
                }

                @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
                public void IlO() {
                    Cc.this.IlO.removeMessages(300);
                    Cc.this.hp();
                    Cc.this.vAh();
                    MY myPP = Cc.this.pP();
                    Cc cc = Cc.this;
                    myPP.IlO(cc, cc.MY(6));
                }

                @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
                public void IlO(long j2, long j3) {
                    if (!Cc.this.EO.KC && Cc.this.EO.vAh.vCE()) {
                        Cc.this.EO.vAh.xF();
                    }
                    if (Cc.this.EO.NV.get()) {
                        return;
                    }
                    Cc.this.IlO.removeMessages(300);
                    if (j2 != Cc.this.EO.vAh.rp()) {
                        Cc.this.hp();
                    }
                    if (Cc.this.EO.vAh.vCE()) {
                        Cc.this.EO.vAh.IlO(j2, j3);
                        int iMY = Cc.this.lEW.MY();
                        boolean z2 = Cc.this.EO.tl.lEW() && iMY != -1 && iMY >= 0;
                        Cc cc = Cc.this;
                        long j4 = j2 / 1000;
                        cc.Bc = (int) (cc.EO.vAh.YA() - j4);
                        int i = (int) j4;
                        if ((Cc.this.EO.xF.get() || Cc.this.EO.EV.get()) && Cc.this.EO.vAh.vCE()) {
                            Cc.this.EO.vAh.xF();
                        }
                        if (Cc.this.Bc >= 0) {
                            Cc.this.EO.YA.IlO(String.valueOf(Cc.this.Bc), null);
                        }
                        Cc.this.EO.DM.tV(i);
                        Cc.this.IlO(j2, j3);
                        if (Cc.this.EO.tl != null && Cc.this.EO.tl.IlO() != null) {
                            Cc.this.EO.tl.IlO().setTime(String.valueOf(Cc.this.Bc), i, 0, false);
                        }
                        Cc.this.IlO((j2 * 1.0f) / j3);
                        if (Cc.this.Bc > 0) {
                            if (z2 && i >= iMY && Cc.this.EO.MY.vAh() != 5) {
                                Cc.this.EO.IlO(true);
                                Cc.this.EO.YA.IlO(String.valueOf(Cc.this.Bc), TTAdDislikeToast.getSkipText());
                                Cc.this.EO.YA.Cc(true);
                                return;
                            }
                            Cc.this.EO.YA.IlO(String.valueOf(Cc.this.Bc), null);
                        }
                    }
                }
            });
            boolean zIlO = this.EO.vAh.IlO(j, z, map, this.MY);
            if (zIlO && !z) {
                this.vCE = (int) (System.currentTimeMillis() / 1000);
            }
            return zIlO;
        }
        Bc bc2 = new Bc();
        bc2.IlO(System.currentTimeMillis(), 1.0f);
        this.EO.vAh.IlO(this.EO.DM.vCE(), bc2);
        EO.IlO ilO = new EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.4
            boolean IlO;

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO(long j2, int i) {
                if (this.IlO) {
                    return;
                }
                this.IlO = true;
                Cc.this.IlO.removeMessages(300);
                Cc.this.hp();
                if (!Cc.this.EO.BO) {
                    Cc.this.vAh();
                }
                Cc.this.EO.vAh.IlO(j2, j2);
                Cc.this.EO.es.set(true);
                if (Cc.this.EO.MY.SU()) {
                    Cc.this.EO.MY.zLG(1);
                    Cc.this.EO.DM.cl();
                }
                if (Cc.this.EO.MY.vAh() == 21 && !Cc.this.EO.MY.NV()) {
                    Cc.this.EO.MY.MY(true);
                    Cc.this.EO.DM.cl();
                }
                Cc.this.Cc = (int) (System.currentTimeMillis() / 1000);
                if (Cc.this.EO.BO) {
                    MY.Cc ccMY = Cc.this.MY(5);
                    ccMY.Cc = true;
                    Cc.this.pP().IlO(Cc.this, ccMY);
                    return;
                }
                if (es.tV(Cc.this.EO.MY) || es.MY(Cc.this.EO.MY) || es.Cc(Cc.this.EO.MY)) {
                    Cc.this.IlO(false, 5);
                    if (!es.MY(Cc.this.EO.MY) || Cc.this.EO.ts == null) {
                        return;
                    }
                    Cc.this.EO.ts.IlO(0L);
                    return;
                }
                if (es.IlO(Cc.this.EO.MY) && !Cc.this.EO.zPa.get()) {
                    Cc.this.EO.IlO(true);
                    Cc.this.EO.YA.Cc(true);
                    return;
                }
                if (Cc.this.EO.EO) {
                    if (Cc.this.EO.MY.FNH()) {
                        Cc.this.EO.YA.EO();
                        return;
                    }
                    Cc.this.IlO(false, 5);
                    if (oeT.Cc(Cc.this.EO.MY)) {
                        return;
                    }
                    Cc.this.EO.vAh.IlO("skip", true);
                    return;
                }
                if (Cc.this.EO.MY.FNH()) {
                    Cc.this.EO.YA.EO();
                    return;
                }
                if (!oeT.Cc(Cc.this.EO.MY)) {
                    Cc.this.EO.vAh.IlO("skip", true);
                }
                Cc.this.OOq();
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void MY(long j2, int i) {
                Cc.this.IlO.removeMessages(300);
                if (Cc.this.EO.DM.ea != null) {
                    Cc.this.EO.DM.ea.NV();
                }
                if (Cc.this.EO.vAh.vCE()) {
                    Cc.this.Cc();
                    return;
                }
                Cc.this.EO.vAh.cL();
                Cc.this.vAh();
                MY myPP = Cc.this.pP();
                Cc cc = Cc.this;
                myPP.IlO(cc, cc.MY(3));
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO() {
                Cc.this.IlO.removeMessages(300);
                Cc.this.hp();
                Cc.this.vAh();
                MY myPP = Cc.this.pP();
                Cc cc = Cc.this;
                myPP.IlO(cc, cc.MY(6));
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO(long j2, long j3) {
                if (!Cc.this.EO.KC && Cc.this.EO.vAh.vCE()) {
                    Cc.this.EO.vAh.xF();
                }
                if (Cc.this.EO.NV.get()) {
                    return;
                }
                Cc.this.IlO.removeMessages(300);
                if (j2 != Cc.this.EO.vAh.rp()) {
                    Cc.this.hp();
                }
                Cc.this.EO.vAh.IlO(j2, j3);
                Cc cc = Cc.this;
                long j4 = j2 / 1000;
                double d = j4;
                cc.Bc = (int) (cc.EO.vAh.YA() - d);
                if (Cc.this.Bc >= 0) {
                    Cc.this.EO.YA.IlO(String.valueOf(Cc.this.Bc), null);
                }
                Cc cc2 = Cc.this;
                cc2.Bc = (int) (cc2.EO.vAh.YA() - d);
                int i = (int) j4;
                int iMY = Cc.this.lEW.MY();
                boolean z2 = iMY >= 0;
                if ((Cc.this.EO.xF.get() || Cc.this.EO.EV.get()) && Cc.this.EO.vAh.vCE()) {
                    Cc.this.EO.vAh.xF();
                }
                Cc.this.EO.DM.tV(i);
                Cc.this.IlO(j2, j3);
                Cc.this.IlO((j2 * 1.0f) / j3);
                if (Cc.this.Bc > 0) {
                    Cc.this.EO.YA.tV(true);
                    if (z2 && i >= iMY) {
                        Cc.this.EO.IlO(true);
                        Cc.this.EO.YA.IlO(String.valueOf(Cc.this.Bc), TTAdDislikeToast.getSkipText());
                        Cc.this.EO.YA.Cc(true);
                        return;
                    }
                    Cc.this.EO.YA.IlO(String.valueOf(Cc.this.Bc), null);
                }
            }
        };
        this.EO.vAh.IlO(ilO);
        if (this.EO.DM.ea != null) {
            this.EO.DM.ea.IlO(ilO);
        }
        boolean zIlO2 = this.EO.vAh.IlO(j, z, null, this.MY);
        if (zIlO2 && !z) {
            this.vCE = (int) (System.currentTimeMillis() / 1000);
        }
        return zIlO2;
    }

    public void IlO(long j, long j2) {
        if (this.EO.BO) {
            return;
        }
        if (this.lEW != null && this.lEW.vSq() >= 0 && this.lEW.EO() >= 0) {
            MY(j, this.lEW.EO());
            return;
        }
        if (j2 <= 0) {
            return;
        }
        long j3 = j + (((long) this.EO.Ea) * 1000);
        if (this.AXM == -1) {
            this.AXM = cl.tV().tl(String.valueOf(this.EO.vCE)).vCE;
        }
        if (j2 >= 30000 && j3 >= 27000) {
            vAh();
        } else if ((j3 * 100) / j2 >= this.AXM) {
            vAh();
        }
    }

    protected void MY(long j, long j2) {
        if (j2 <= 0) {
            return;
        }
        if (this.AXM == -1) {
            this.AXM = Math.min(100, this.lEW.vSq());
        }
        if (((j / 1000.0f) / j2) * 100.0f >= this.AXM) {
            vAh();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void c_() {
        vSq();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO
    protected void Bc() {
        oc();
        if (this.lEW.vCE()) {
            this.EO.tl.NV();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void rp() {
        vAh();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    @Override // com.bytedance.sdk.openadsdk.activity.IlO, com.bytedance.sdk.openadsdk.activity.vCE, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void bWL() {
        if (this.lEW.EJ()) {
            int i = cl.tV().tl(String.valueOf(this.EO.vCE)).vCE;
            boolean z = false;
            if (OOq.es(this.EO.MY)) {
                if ((1.0d - (((double) this.Bc) / this.EO.vAh.YA())) * 100.0d >= i) {
                    z = true;
                }
            } else {
                boolean z2 = (1.0f - (this.EO.pP.MY() / ((float) this.EO.MY.XvI()))) * 100.0f >= ((float) i);
                int iIlO = cl.tV().IlO(String.valueOf(this.EO.vCE));
                if (iIlO == 0) {
                    boolean zVCE = this.EO.lMM.rp().vCE();
                    if (this.EO.pP.EO()) {
                        zVCE = true;
                    }
                    if (z2 && zVCE) {
                    }
                } else if (iIlO == 1) {
                    z = z2;
                }
            }
            if (z) {
                vAh();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void d_() {
        EO(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean IlO(final boolean z, boolean z2, final Runnable runnable) {
        if (!z2 && pP().EV().getBoolean("user_has_give_up_reward", false) && (OOq.lEW(this.EO.MY) || runnable != null)) {
            if (runnable == null) {
                lMM();
            }
            return false;
        }
        if (!cl.tV().Bc(String.valueOf(this.EO.vCE))) {
            if (runnable == null) {
                if (z) {
                    OOq();
                    return false;
                }
                lMM();
            }
            return false;
        }
        if (pP().EV().getBoolean("reward_verify", false)) {
            if (runnable == null) {
                if (OOq.lEW(this.EO.MY)) {
                    lMM();
                    return false;
                }
                if (z) {
                    OOq();
                    return false;
                }
                lMM();
            }
            return false;
        }
        this.EO.xF.set(true);
        this.EO.vAh.xF();
        if (z) {
            this.EO.pP.bWL();
        }
        final com.bytedance.sdk.openadsdk.core.widget.MY my = new com.bytedance.sdk.openadsdk.core.widget.MY(tl());
        this.MY.hp = my;
        if (z) {
            this.MY.hp.IlO(bWL).MY(ea).EO(zPa);
        } else {
            this.MY.hp.IlO(f5362cl).MY(cL).EO(zPa);
        }
        this.MY.hp.IlO(new MY.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.MY.IlO
            public void IlO() {
                Cc.this.EO.vAh.es();
                if (z) {
                    Cc.this.EO.pP.Cc(1000);
                }
                my.dismiss();
                Cc.this.EO.xF.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.MY.IlO
            public void MY() {
                my.dismiss();
                Cc.this.pP().EV().putBoolean("user_has_give_up_reward", true);
                Cc.this.EO.xF.set(false);
                Cc.this.EO.pP.vCE(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                if (!z) {
                    Cc.this.lMM();
                    return;
                }
                if (OOq.lEW(Cc.this.EO.MY)) {
                    if (!Cc.this.EO.pP.IlO()) {
                        Cc.this.lMM();
                        return;
                    } else {
                        Cc.this.EO.pP.IlO(5);
                        return;
                    }
                }
                Cc.this.EO.wPn.vCE();
                if (Cc.this.EO.pP.IlO()) {
                    Cc.this.EO.pP.IlO(4);
                }
                Cc.this.OOq();
            }
        }).show();
        return true;
    }

    private JSONObject dY() {
        JSONObject jSONObject = new JSONObject();
        int iPP = (int) this.EO.vAh.pP();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, this.EO.MY.OOq());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, this.EO.MY.wPn());
            jSONObject.put("network", xF.EO(this.EO.gQ));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int iQuf = this.EO.MY.quf();
            String strEO = "unKnow";
            if (iQuf == 2) {
                strEO = zLG.MY();
            } else if (iQuf == 1) {
                strEO = zLG.EO();
            }
            jSONObject.put("user_agent", strEO);
            JSONObject jSONObjectDYs = this.EO.MY.DYs();
            jSONObjectDYs.put("gaid", com.bytedance.sdk.openadsdk.es.IlO.MY.IlO.IlO().MY());
            jSONObject.put("extra", jSONObjectDYs);
            jSONObject.put("media_extra", this.xF);
            jSONObject.put("video_duration", this.EO.MY.fdM().vCE());
            jSONObject.put("play_start_ts", this.vCE);
            jSONObject.put("play_end_ts", this.Cc);
            jSONObject.put(TypedValues.TransitionType.S_DURATION, iPP);
            jSONObject.put("user_id", this.es);
            jSONObject.put("trans_id", com.bytedance.sdk.openadsdk.utils.pP.IlO().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RewardAdScene", "", th);
            return null;
        }
    }

    public void vAh() {
        EO(0);
    }

    public void EO(final int i) {
        if (pP().EV().getBoolean("reward_verify", false) || pP().ea() || pP().EV().getBoolean("user_has_give_up_reward", false)) {
            return;
        }
        pP().EV().putBoolean("reward_verify", true);
        if (cl.tV().ea(String.valueOf(this.EO.vCE))) {
            IlO(true, this.EO.MY.wPn(), this.EO.MY.OOq(), 0, "", i);
        } else {
            cl.EO().IlO(dY(), new xF.MY() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.6
                @Override // com.bytedance.sdk.openadsdk.core.xF.MY
                public void IlO(int i2, String str) {
                    Cc.this.IlO(false, 0, "", i2, str, i);
                }

                @Override // com.bytedance.sdk.openadsdk.core.xF.MY
                public void IlO(AXM.MY my) {
                    boolean z = my.MY;
                    Cc.this.IlO(my.MY, my.EO.IlO(), my.EO.MY(), 0, "", i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lMM() {
        this.EO.vAh.oc();
        ea.IlO ilO = new ea.IlO();
        ilO.MY(this.EO.vAh.EV());
        ilO.tV(this.EO.vAh.kBB());
        ilO.EO(this.EO.vAh.ea());
        ilO.EO(3);
        ilO.tV(this.EO.vAh.vAh());
        ilO.IlO(this.EO.vAh.MY());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.EO.vAh.Bc(), ilO, this.EO.vAh.Cc());
        kBB.EO(this.EO.vCE);
        this.EO.vAh.IlO("skip", false);
        if (this.EO.EO) {
            IlO(true, 4);
            if (es.IlO(this.EO.MY) && !this.EO.zPa.get()) {
                OOq();
            }
        }
        com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = this.EO.MY.QfH();
        if (ilOQfH != null) {
            com.bytedance.sdk.openadsdk.core.EV.tV tVVarIlO = ilOQfH.IlO();
            long jEV = this.EO.vAh.EV();
            tVVarIlO.vCE(jEV);
            tVVarIlO.Cc(jEV);
        }
        com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this.EO.MY, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(final String str, final JSONObject jSONObject) {
        if ("skipToNextAd".equals(str) && this.EO.ED != null && pP().lEW() == null && IlO(OOq.EO(this.EO.MY), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.Cc.7
            @Override // java.lang.Runnable
            public void run() {
                Cc.super.IlO(str, jSONObject);
            }
        })) {
            return;
        }
        super.IlO(str, jSONObject);
    }
}
