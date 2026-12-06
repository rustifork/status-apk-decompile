package com.bytedance.sdk.openadsdk.core.rp.MY;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bykv.vk.openvk.IlO.IlO.IlO.IlO;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.component.utils.DmF;
import com.bytedance.sdk.component.utils.wPn;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.bWL.bWL;
import com.bytedance.sdk.openadsdk.bWL.hp;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.lEW.kBB;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.MY.vCE;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends com.bytedance.sdk.openadsdk.core.rp.IlO.IlO {
    private WeakReference<IlO> AK;
    private final boolean BS;
    private final boolean DM;
    private int Dxv;
    private MY Ea;
    private WeakReference<EO.tV> HSR;
    private final Runnable Jz;
    private Bc KC;
    private long YA;
    private final IlO.InterfaceC0203IlO fdM;
    private boolean gQ;
    private int hL;
    private boolean ii;
    private long mmj;
    private int nm;
    private int quf;
    private final boolean ssS;
    private int uvo;
    private final wPn.IlO wD;
    private final String zLG;

    public interface IlO {
        void IlO(int i);

        void vCE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean tV(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    public void vCE(boolean z) {
        this.gQ = z;
    }

    public void IlO(final vCE.IlO ilO) {
        if (!this.ea || this.Bc == null) {
            return;
        }
        this.Bc.IlO(new vCE.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.2
            @Override // com.bytedance.sdk.openadsdk.core.rp.MY.vCE.IlO
            public void IlO(View view, int i) {
                vCE.IlO ilO2 = ilO;
                if (ilO2 != null) {
                    ilO2.IlO(view, i);
                }
            }
        });
    }

    public void IlO(PAGNativeAd pAGNativeAd) {
        if (!this.ea || this.Bc == null) {
            return;
        }
        this.Bc.IlO(pAGNativeAd);
    }

    public void IlO(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.quf = i;
        this.uvo = i2;
    }

    public void MY(int i, int i2) {
        IlO(i, i2);
        if (this.Bc == null || i <= 0 || i2 <= 0) {
            return;
        }
        this.Bc.EO(i, i2);
        this.Bc.IlO(i, i2);
        gQ();
    }

    public void IlO(MY my) {
        this.Ea = my;
    }

    private void IlO(Context context) {
        ViewGroup hpVar;
        EO eo;
        if (this.ea) {
            hpVar = new bWL(context);
        } else {
            hpVar = new hp(context);
        }
        ViewGroup viewGroup = hpVar;
        if (this.ea) {
            eo = this;
            eo.Bc = new Cc(context, viewGroup, true, 17, this.lEW, eo, AXM());
        } else {
            eo = this;
            eo.Bc = new tV(context, viewGroup, true, 17, eo.lEW, eo, false);
        }
        eo.Bc.IlO(this);
    }

    public EO(Context context, ViewGroup viewGroup, oeT oet, String str, boolean z, boolean z2, boolean z3, Bc bc) {
        super(context, oet, viewGroup);
        this.YA = 0L;
        this.mmj = 0L;
        this.gQ = true;
        this.quf = 0;
        this.uvo = 0;
        this.fdM = new IlO.InterfaceC0203IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1
            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void EO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
                EO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(EO.this.lEW, 5);
                            com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(EO.this.lEW, 5);
                            if (EO.this.oc != null) {
                                EO.this.oc.IlO(9);
                            }
                        } catch (Exception unused) {
                        }
                        EO.this.BS();
                    }
                });
                if (EO.this.lEW.QfH() == null || EO.this.lEW.QfH().IlO() == null) {
                    return;
                }
                EO.this.lEW.QfH().IlO().tV(EO.this.DmF);
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, long j) {
                if (!EO.this.AXM.get()) {
                    EO.this.OOq();
                }
                EO.this.pP = false;
                EO.this.EO.removeCallbacks(EO.this.Jz);
                EO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EO.this.Bc != null) {
                            EO.this.Bc.MY();
                        }
                        if (!EO.this.ea || EO.this.AK == null || EO.this.AK.get() == null) {
                            return;
                        }
                        ((IlO) EO.this.AK.get()).vCE();
                    }
                });
                EO.this.nvX();
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(EO.this.lEW, 0);
                if (EO.this.oc != null) {
                    EO.this.oc.EO();
                }
                EO eo = EO.this;
                eo.IlO(eo.KC);
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
                EO.this.EO.removeCallbacks(EO.this.Jz);
                EO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EO.this.HSR != null && EO.this.HSR.get() != null) {
                            EO.this.HSR.get();
                        }
                        if (EO.this.Bc != null) {
                            EO.this.Bc.MY();
                        }
                    }
                });
                if (EO.this.DM) {
                    return;
                }
                EO eo = EO.this;
                eo.IlO(eo.KC);
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, final com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO2) {
                if (oeT.vCE(EO.this.lEW)) {
                    com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.5
                        @Override // com.bytedance.sdk.openadsdk.cl.tV
                        public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                            com.bytedance.sdk.openadsdk.cl.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                            try {
                                ilO3.MY("video_player");
                                ilO3.tV(zLG.IlO(EO.this.lEW));
                                ilO3.IlO(BuildConfig.VERSION_NAME);
                            } catch (Throwable unused) {
                            }
                            return ilO3;
                        }
                    });
                }
                String unused = EO.this.IlO;
                ilO2.IlO();
                ilO2.MY();
                ilO2.EO();
                EO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        int iIlO = ilO2.IlO();
                        int iMY = ilO2.MY();
                        if (!EO.this.tl() || iMY == -1004) {
                            if (EO.this.tV(iIlO, iMY)) {
                                String unused2 = EO.this.IlO;
                                EO.this.Bc.IlO2(EO.this.lEW, (WeakReference<Context>) null, false);
                                EO.this.MY(true);
                                EO.this.tV();
                            }
                            if (EO.this.Bc != null) {
                                EO.this.Bc.MY();
                            }
                            if (EO.this.wPn != null) {
                                EO.this.wPn.MY(EO.this.mmj, com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(EO.this.DmF, EO.this.lMM));
                            }
                            if (EO.this.HSR == null || EO.this.HSR.get() == null || EO.this.tl()) {
                                return;
                            }
                            ((EO.tV) EO.this.HSR.get()).IlO(iIlO, iMY);
                        }
                    }
                });
                EO.this.IlO(ilO2);
                com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = EO.this.lEW.QfH();
                if (ilOQfH != null && ilOQfH.IlO() != null) {
                    ilOQfH.IlO().IlO(com.bytedance.sdk.openadsdk.core.EV.IlO.IlO.GENERAL_LINEAR_AD_ERROR);
                }
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(EO.this.lEW, 6);
                com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY(EO.this.lEW);
                if (EO.this.oc != null) {
                    EO.this.oc.IlO(14);
                }
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, boolean z4) {
                EO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EO.this.Bc != null) {
                            EO.this.Bc.MY();
                        }
                    }
                });
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2) {
                DmF.IlO().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        EO.this.gQ();
                    }
                });
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2, int i3) {
                EO.this.pP = true;
                EO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EO.this.Bc != null) {
                            EO.this.Bc.cl();
                            EO.this.EO.postDelayed(EO.this.Jz, 8000L);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(EO.this.lEW, 2);
                if (EO.this.oc != null) {
                    EO.this.oc.IlO(4);
                }
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
                EO.this.pP = false;
                EO.this.EO.removeCallbacks(EO.this.Jz);
                EO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.10
                    @Override // java.lang.Runnable
                    public void run() {
                        EO.this.Bc.MY();
                    }
                });
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(EO.this.lEW, 0);
                if (EO.this.oc != null) {
                    EO.this.oc.IlO(5);
                }
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, final long j, final long j2) {
                if (Math.abs(j - EO.this.DmF) < 50) {
                    return;
                }
                if (!EO.this.AXM.get()) {
                    EO.this.OOq();
                }
                EO eo = EO.this;
                eo.IlO(eo.KC);
                EO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        EO.this.IlO(j, j2);
                        EO.this.MY(j, j2);
                    }
                });
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void tV(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
                com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = EO.this.lEW.QfH();
                if (ilOQfH != null && ilOQfH.IlO() != null) {
                    ilOQfH.IlO().MY(EO.this.DmF);
                }
                com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(EO.this.lEW, 3);
                if (EO.this.oc != null) {
                    EO.this.oc.IlO(0);
                }
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
            public void Cc(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
                com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = EO.this.lEW.QfH();
                if (ilOQfH != null && ilOQfH.IlO() != null) {
                    ilOQfH.IlO().EO(EO.this.DmF);
                }
                if (EO.this.oc != null) {
                    EO.this.oc.IlO(1);
                }
            }
        };
        this.hL = 0;
        this.Jz = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.4
            @Override // java.lang.Runnable
            public void run() {
                if (EO.this.Bc != null) {
                    EO.this.Bc.IlO2(EO.this.lEW, (WeakReference<Context>) null, false);
                    EO.this.Bc.MY();
                    EO.this.MY(true);
                    String unused = EO.this.IlO;
                }
            }
        };
        this.wD = new wPn.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.6
            @Override // com.bytedance.sdk.component.utils.wPn.IlO
            public void IlO(Context context2, Intent intent, boolean z4, final int i) {
                mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EO.this.vCE(i);
                    }
                });
            }
        };
        this.ii = false;
        this.nm = xF.EO(context);
        IlO(z);
        this.zLG = str;
        try {
            this.quf = viewGroup.getWidth();
            this.uvo = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        IlO(context);
        this.DM = true;
        this.BS = z2;
        this.ssS = z3;
        if (bc != null) {
            this.KC = bc;
        }
    }

    public com.bytedance.sdk.openadsdk.core.EV.vCE IlO(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!this.lEW.xJ()) {
            return null;
        }
        if (this.oc == null) {
            this.oc = com.bytedance.sdk.openadsdk.core.EV.vCE.IlO();
        }
        this.oc.IlO(view, this.lEW.QfH().bWL());
        if (list != null && list.size() > 0) {
            for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                if (pair != null) {
                    this.oc.IlO((View) pair.first, pair.second == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) pair.second);
                }
            }
        }
        return this.oc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.IlO.IlO
    public void IlO(EO.tV tVVar) {
        this.HSR = new WeakReference<>(tVVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.IlO.IlO, com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        super.IlO(eo);
        if (this.vCE != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        }
        if (TextUtils.isEmpty(eo.zPa())) {
            return false;
        }
        MY(false);
        eo.zPa();
        eo.MY(com.bytedance.sdk.openadsdk.AXM.IlO.IlO("player_force_raw_url", 0) == 1);
        int i = this.Dxv + 1;
        this.Dxv = i;
        eo.Cc = i;
        MY(eo);
        vSq();
        if (this.oc != null) {
            this.oc.IlO(false, 0.0f);
        }
        if (!kBB.MY(this.zLG) || this.DmF <= 0) {
            this.DmF = eo.NV();
        }
        if (kBB.MY(this.zLG) && this.DmF == this.lMM) {
            this.DmF = 0L;
        }
        if (eo.NV() <= 0) {
            this.oeT = false;
            this.xF.set(false);
        } else {
            this.DmF = eo.NV();
            this.NV = Math.max(this.NV, this.DmF);
        }
        if (this.Bc != null) {
            this.Bc.IlO();
            if (this.hL == 0) {
                this.Bc.Bc();
            }
            this.Bc.EO(eo.lEW(), eo.DmF());
            this.Bc.EO(this.tl);
            this.Bc.IlO(eo.lEW(), eo.DmF());
        }
        if (this.vCE == null) {
            this.vCE = new com.bytedance.sdk.openadsdk.core.rp.tV.EO();
            this.vCE.IlO(this.fdM);
        }
        cl();
        this.mmj = 0L;
        try {
            EO(eo);
            return true;
        } catch (Exception e) {
            IlO(new com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO(-10, 0, e.getMessage()));
            com.bytedance.sdk.component.utils.oeT.EO(this.IlO, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e)));
            return false;
        }
    }

    private void EO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        eo.tV(0);
        this.vCE.IlO(eo);
        this.YA = System.currentTimeMillis();
        this.Bc.EO(8);
        this.Bc.EO(0);
        IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.3
            @Override // java.lang.Runnable
            public void run() {
                if (EO.this.vCE == null) {
                    return;
                }
                EO.this.YA = System.currentTimeMillis();
                EO.this.Bc.tV(0);
                EO.this.vCE.IlO(true, EO.this.DmF, EO.this.zPa);
            }
        });
        if (this.ea) {
            ea();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void BS() {
        this.hL++;
        if (this.Bc == null) {
            return;
        }
        this.Bc.MY();
        if (this.wPn != null) {
            this.wPn.IlO(this.mmj, com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(this.DmF, this.lMM));
        }
        this.mmj = System.currentTimeMillis() - this.YA;
        if (this.gQ) {
            this.Bc.IlO2(this.lEW, (WeakReference<Context>) null, true);
        }
        if (!this.oeT) {
            this.oeT = true;
            MY(this.lMM, this.lMM);
            long j = this.lMM;
            this.DmF = j;
            this.NV = j;
            MY(this.KC);
        }
        if (!this.ea && this.es) {
            Cc(this.Bc, null);
        }
        this.bWL = true;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void MY() {
        if (this.Bc != null) {
            this.Bc.IlO();
        }
        if (this.Bc != null) {
            this.Bc.cL();
        }
        ssS();
    }

    public void Bc(boolean z) {
        if (this.Bc != null) {
            this.Bc.IlO();
        }
        if (this.Bc != null && z) {
            this.Bc.cL();
        }
        ssS();
    }

    private void ssS() {
        new Object[]{"resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.hp)};
        if (this.vCE != null) {
            if (this.vCE.Bc()) {
                if (this.hp) {
                    es();
                } else {
                    MY(this.nvX);
                }
                new Object[]{"resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.hp)};
            } else {
                this.vCE.IlO(false, this.DmF, this.zPa);
            }
        }
        if (this.xF.get()) {
            wPn();
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void EO() {
        IlO(true, 3);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void IlO(boolean z, int i) {
        if (!this.oeT && this.xF.get()) {
            if (z) {
                IlO(i, false);
                this.oeT = false;
            } else {
                oc();
            }
        }
        tV();
        if (this.oc != null) {
            this.oc.tV();
        }
    }

    public final void IlO(int i, boolean z) {
        if (z || this.dY) {
            if (z) {
                this.dY = false;
            }
            if (this.oeT || !this.xF.get()) {
                return;
            }
            ea.IlO ilO = new ea.IlO();
            ilO.MY(Cc());
            ilO.tV(lEW());
            ilO.EO(vCE());
            ilO.EO(i);
            ilO.tV(Bc());
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.Bc, ilO, this.KC);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void tV() {
        if (this.vCE != null) {
            this.vCE.rp();
            this.vCE = null;
        }
        if (this.gQ) {
            if (!"embeded_ad".equals(this.zLG)) {
                this.Bc.IlO2(this.lEW, (WeakReference<Context>) null, true);
            } else {
                this.Bc.xF();
            }
            this.EO.removeCallbacksAndMessages(null);
            this.rp.clear();
            if (this.ea) {
                YA();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gQ() {
        int i;
        int i2;
        try {
            if (HSR() != null && this.vCE != null && this.tl != null) {
                int iTV = this.vCE.tV();
                int iCc = this.vCE.Cc();
                final int width = this.tl.getWidth();
                final int height = this.tl.getHeight();
                if (width > 0 && height > 0 && iCc > 0 && iTV > 0) {
                    if (iTV == iCc) {
                        i2 = width > height ? height : width;
                        i = i2;
                    } else if (iTV > iCc) {
                        i2 = (int) ((((double) width) * 1.0d) / ((double) ((iTV * 1.0f) / iCc)));
                        i = width;
                    } else {
                        i = (int) ((((double) height) * 1.0d) / ((double) ((iCc * 1.0f) / iTV)));
                        i2 = height;
                    }
                    if (i2 <= height && i2 > 0) {
                        height = i2;
                    }
                    if (i <= width && i > 0) {
                        width = i;
                    }
                    this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.EO.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                                layoutParams.addRule(13);
                                if (EO.this.HSR() instanceof TextureView) {
                                    ((TextureView) EO.this.HSR()).setLayoutParams(layoutParams);
                                    String unused = EO.this.IlO;
                                } else if (EO.this.HSR() instanceof SurfaceView) {
                                    ((SurfaceView) EO.this.HSR()).setLayoutParams(layoutParams);
                                    String unused2 = EO.this.IlO;
                                }
                            } catch (Throwable unused3) {
                                String unused4 = EO.this.IlO;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            new StringBuilder("[step-1] >>>>> mContextRef=").append(this.EV).append(",getIRenderView() =").append(HSR());
            com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
            com.bytedance.sdk.openadsdk.core.rp.tV.EO eo2 = this.vCE;
        } catch (Throwable th) {
            new StringBuilder("[step-11] >>>>> changeVideoSize error !!!!! ：").append(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY HSR() {
        if (this.EV.getResources().getConfiguration().orientation != 1 || this.Bc == null) {
            return null;
        }
        return this.Bc.hp();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        if (this.vCE == null) {
            return;
        }
        if (this.vCE.vCE()) {
            IlO();
            this.Bc.MY(true, false);
            this.Bc.vCE();
        } else {
            if (!this.vCE.Bc()) {
                if (this.Bc != null) {
                    this.Bc.EO(this.tl);
                }
                Cc(this.DmF);
                if (this.Bc != null) {
                    this.Bc.MY(false, false);
                    return;
                }
                return;
            }
            Bc(false);
            if (this.Bc != null) {
                this.Bc.MY(false, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(long j, long j2) {
        this.lEW.EO(j);
        this.DmF = j;
        this.lMM = j2;
        this.Bc.IlO(j, j2);
        this.Bc.IlO(com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(j, j2));
        try {
            if (this.wPn != null) {
                this.wPn.IlO(j, j2);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO(this.IlO, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = this.lEW.QfH();
        if (ilOQfH == null || ilOQfH.IlO() == null) {
            return;
        }
        ilOQfH.IlO().IlO(j, j2, this.oc);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.IlO.IlO
    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view, boolean z) {
        EO(!this.es);
        if (this.EV instanceof Activity) {
            if (this.Bc != null) {
                this.Bc.MY(this.tl);
                this.Bc.EO(false);
            }
            IlO(1);
            EO.MY my2 = this.OOq != null ? this.OOq.get() : null;
            if (my2 != null) {
                my2.IlO(this.es);
            }
        }
    }

    private boolean EO(int i, int i2) {
        if (i2 == 0) {
            IlO();
            this.f5401cl = true;
            if (this.Bc != null) {
                this.Bc.IlO2(this.lEW, (WeakReference<Context>) null, false);
            }
        }
        if (i2 != 4 && i2 != 0) {
            if (this.Bc != null) {
                this.Bc.IlO();
            }
            IlO();
            this.f5401cl = true;
            this.cL = false;
            if (this.Bc != null) {
                return this.Bc.IlO(i, this.lEW.fdM(), this.ssS);
            }
        } else if (i2 == 4) {
            this.f5401cl = false;
            if (this.Bc != null) {
                this.Bc.ea();
            }
        }
        return true;
    }

    private void Cc(int i) {
        if (this.nm == i) {
            return;
        }
        this.nm = i;
        if (i != 4 && i != 0) {
            this.cL = false;
        }
        if (!this.cL && !rp() && this.BS) {
            EO(2, i);
        }
        WeakReference<IlO> weakReference = this.AK;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.AK.get().IlO(this.nm);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vCE(int i) {
        Cc(i);
        if (i == 4) {
            this.f5401cl = false;
        }
    }

    public void EO(int i) {
        Cc(i);
        if (i == 4) {
            this.f5401cl = false;
            MY();
        }
    }

    public void ea() {
        if (this.ii || !this.vAh) {
            return;
        }
        Context applicationContext = cl.IlO().getApplicationContext();
        this.ii = true;
        wPn.IlO(this.wD, applicationContext);
    }

    public void YA() {
        if (this.ii && this.vAh) {
            this.ii = false;
            wPn.IlO(this.wD);
        }
    }

    public void IlO(IlO ilO) {
        this.AK = new WeakReference<>(ilO);
    }

    public void mmj() {
        if (this.oc != null) {
            this.oc.IlO(13);
        }
    }

    public void DM() {
        if (this.vCE != null) {
            MY(false);
            vSq();
            this.xF.set(false);
            this.oeT = false;
            IlO(this.KC);
            this.vCE.DmF();
        }
    }

    public void tV(int i) {
        this.Dxv = i;
    }

    public int zLG() {
        return this.Dxv;
    }
}
