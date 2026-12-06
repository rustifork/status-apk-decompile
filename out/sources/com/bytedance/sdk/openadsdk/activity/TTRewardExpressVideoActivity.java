package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.utils.ea;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean AXM() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void Bc() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        oeT();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public boolean IlO(long j, boolean z) {
        Bc bc;
        if (this.MY.tl != null && this.MY.tl.IlO() != null) {
            bc = this.MY.tl.IlO().getAdShowTime();
        } else {
            bc = new Bc();
        }
        this.MY.vAh.IlO(this.MY.tl.MY(), bc);
        HashMap map = new HashMap();
        if (this.MY.tl != null) {
            map.put("dynamic_show_type", Integer.valueOf(this.MY.tl.DmF()));
            JSONObject jSONObjectIlO = this.MY.tl.IlO((JSONObject) null);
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
        this.MY.vAh.IlO(new EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.1
            boolean IlO;

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO(long j2, int i) {
                if (this.IlO) {
                    return;
                }
                this.IlO = true;
                TTRewardExpressVideoActivity.this.tV.removeMessages(300);
                TTRewardExpressVideoActivity.this.cL();
                TTRewardExpressVideoActivity.this.MY.vAh.IlO(j2, j2);
                TTRewardExpressVideoActivity.this.MY.tl.MY(true);
                if (TTRewardExpressVideoActivity.this.MY.MY.vAh() == 36 && TTRewardExpressVideoActivity.this.MY.EO) {
                    TTRewardExpressVideoActivity.this.MY.kBB.EO().tV();
                    ea.MY();
                }
                if (TTRewardExpressVideoActivity.this.MY.MY.vAh() == 21 && !TTRewardExpressVideoActivity.this.MY.MY.NV()) {
                    TTRewardExpressVideoActivity.this.MY.MY.MY(true);
                    TTRewardExpressVideoActivity.this.MY.DM.cl();
                }
                if (TTRewardExpressVideoActivity.this.MY.EO) {
                    if (TTRewardExpressVideoActivity.this.MY.MY.FNH()) {
                        if (TTRewardExpressVideoActivity.this.MY.tl.DmF() == 1) {
                            TTRewardExpressVideoActivity.this.MY.YA.EO();
                        }
                    } else {
                        TTRewardExpressVideoActivity.this.IlO(false, 5);
                        if (!oeT.Cc(TTRewardExpressVideoActivity.this.MY.MY)) {
                            TTRewardExpressVideoActivity.this.MY.vAh.IlO("skip", true);
                        }
                    }
                } else if (TTRewardExpressVideoActivity.this.MY.MY.FNH()) {
                    if (TTRewardExpressVideoActivity.this.MY.tl.DmF() == 1) {
                        TTRewardExpressVideoActivity.this.MY.YA.EO();
                    }
                } else {
                    if (!oeT.Cc(TTRewardExpressVideoActivity.this.MY.MY)) {
                        TTRewardExpressVideoActivity.this.MY.vAh.IlO("skip", true);
                    }
                    TTRewardExpressVideoActivity.this.finish();
                }
                TTRewardExpressVideoActivity.this.hp = (int) (System.currentTimeMillis() / 1000);
                TTRewardExpressVideoActivity.this.vAh();
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void MY(long j2, int i) {
                TTRewardExpressVideoActivity.this.tV.removeMessages(300);
                if (TTRewardExpressVideoActivity.this.MY.DM.ea != null) {
                    TTRewardExpressVideoActivity.this.MY.DM.ea.NV();
                }
                if (TTRewardExpressVideoActivity.this.MY.vAh.vCE()) {
                    TTRewardExpressVideoActivity.this.cl();
                    return;
                }
                TTRewardExpressVideoActivity.this.vAh();
                TTRewardExpressVideoActivity.this.MY.vAh.cL();
                if (TTRewardExpressVideoActivity.this.MY.EO) {
                    TTRewardExpressVideoActivity.this.IlO(false, 3);
                } else {
                    TTRewardExpressVideoActivity.this.finish();
                }
                TTRewardExpressVideoActivity.this.MY.tl.IlO(true);
                TTRewardExpressVideoActivity.this.MY.vAh.IlO(1 ^ (TTRewardExpressVideoActivity.this.MY.vAh.nvX() ? 1 : 0), 2);
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO() {
                TTRewardExpressVideoActivity.this.tV.removeMessages(300);
                TTRewardExpressVideoActivity.this.cL();
                TTRewardExpressVideoActivity.this.vAh();
                if (TTRewardExpressVideoActivity.this.MY.EO) {
                    TTRewardExpressVideoActivity.this.IlO(false, 6);
                } else {
                    TTRewardExpressVideoActivity.this.finish();
                }
                TTRewardExpressVideoActivity.this.MY.vAh.IlO(!TTRewardExpressVideoActivity.this.MY.vAh.nvX() ? 1 : 0, !TTRewardExpressVideoActivity.this.MY.vAh.nvX() ? 1 : 0);
                TTRewardExpressVideoActivity.this.MY.vAh.cL();
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO.IlO
            public void IlO(long j2, long j3) {
                if (!TTRewardExpressVideoActivity.this.MY.KC && TTRewardExpressVideoActivity.this.MY.vAh.vCE()) {
                    TTRewardExpressVideoActivity.this.MY.vAh.xF();
                }
                if (TTRewardExpressVideoActivity.this.MY.NV.get()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.tV.removeMessages(300);
                if (j2 != TTRewardExpressVideoActivity.this.MY.vAh.rp()) {
                    TTRewardExpressVideoActivity.this.cL();
                }
                if (TTRewardExpressVideoActivity.this.MY.vAh.vCE()) {
                    TTRewardExpressVideoActivity.this.MY.vAh.IlO(j2, j3);
                    int iMY = TTRewardExpressVideoActivity.this.MY.MY.MY();
                    boolean z2 = TTRewardExpressVideoActivity.this.MY.tl.lEW() && iMY >= 0;
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                    long j4 = j2 / 1000;
                    tTRewardExpressVideoActivity.vCE = (int) (tTRewardExpressVideoActivity.MY.vAh.YA() - j4);
                    int i = (int) j4;
                    if ((TTRewardExpressVideoActivity.this.MY.xF.get() || TTRewardExpressVideoActivity.this.MY.EV.get()) && TTRewardExpressVideoActivity.this.MY.vAh.vCE()) {
                        TTRewardExpressVideoActivity.this.MY.vAh.xF();
                    }
                    TTRewardExpressVideoActivity.this.MY.DM.tV(i);
                    if (TTRewardExpressVideoActivity.this.MY.vAh.tV()) {
                        if (TTRewardExpressVideoActivity.this.DmF != null) {
                            TTRewardExpressVideoActivity.this.DmF.IlO(j2);
                            return;
                        }
                        return;
                    }
                    if (TTRewardExpressVideoActivity.this.DmF == null || !TTRewardExpressVideoActivity.this.DmF.IlO()) {
                        TTRewardExpressVideoActivity.this.MY(j2, j3);
                        if (TTRewardExpressVideoActivity.this.MY.tl != null && TTRewardExpressVideoActivity.this.MY.tl.IlO() != null) {
                            TTRewardExpressVideoActivity.this.MY.tl.IlO().setTime(String.valueOf(TTRewardExpressVideoActivity.this.vCE), i, 0, false);
                        }
                        if (TTRewardExpressVideoActivity.this.vCE > 0) {
                            if (!z2) {
                                TTRewardExpressVideoActivity.this.MY.YA.IlO(String.valueOf(TTRewardExpressVideoActivity.this.vCE), null);
                                return;
                            }
                            if (i < iMY) {
                                TTRewardExpressVideoActivity.this.MY.YA.IlO(String.valueOf(TTRewardExpressVideoActivity.this.vCE), null);
                                return;
                            }
                            if (TTRewardExpressVideoActivity.this.MY.MY.vAh() == 5 || TTRewardExpressVideoActivity.this.MY.MY.vAh() == 33) {
                                TTRewardExpressVideoActivity.this.MY.YA.IlO(String.valueOf(TTRewardExpressVideoActivity.this.vCE), null);
                                return;
                            }
                            TTRewardExpressVideoActivity.this.MY.IlO(true);
                            TTRewardExpressVideoActivity.this.MY.YA.IlO(String.valueOf(TTRewardExpressVideoActivity.this.vCE), TTAdDislikeToast.getSkipText());
                            TTRewardExpressVideoActivity.this.MY.YA.Cc(true);
                        }
                    }
                }
            }
        });
        boolean zIlO = this.MY.vAh.IlO(j, z, map, this.EO);
        if (zIlO && !z) {
            this.rp = (int) (System.currentTimeMillis() / 1000);
        }
        return zIlO;
    }
}
