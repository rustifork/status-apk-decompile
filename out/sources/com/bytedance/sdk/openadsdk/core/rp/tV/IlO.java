package com.bytedance.sdk.openadsdk.core.rp.tV;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.DmF;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.bWL.bWL;
import com.bytedance.sdk.openadsdk.cl.tV;
import com.bytedance.sdk.openadsdk.core.EV.vCE;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.tV.EO;
import com.bytedance.sdk.openadsdk.kBB.MY.Cc;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends com.bytedance.sdk.openadsdk.core.rp.IlO.IlO {
    private final Runnable AK;
    private long BS;
    final EO.MY DM;
    private final int HSR;
    protected long YA;
    private boolean gQ;
    protected boolean mmj;
    private InterfaceC0293IlO quf;
    private long ssS;
    private final Bc zLG;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rp.tV.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0293IlO {
        void IlO(int i);
    }

    protected void ea() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.IlO.IlO
    public boolean kBB() {
        return true;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rp.tV.IlO$1, reason: invalid class name */
    class AnonymousClass1 implements EO.MY {
        private boolean MY = true;

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
        }

        AnonymousClass1() {
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            String unused = IlO.this.IlO;
            IlO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (IlO.this.oc != null) {
                        try {
                            IlO.this.oc.IlO(9);
                        } catch (Exception unused2) {
                        }
                    }
                    IlO.this.HSR();
                }
            });
            com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = IlO.this.lEW.QfH();
            if (ilOQfH != null && ilOQfH.IlO() != null) {
                long jCc = IlO.this.Cc();
                ilOQfH.IlO().tV(jCc);
                ilOQfH.IlO().Cc(jCc);
            }
            Cc.IlO(IlO.this.lEW, 5);
            com.bytedance.sdk.openadsdk.kBB.IlO.EO.IlO(IlO.this.lEW, 5);
            if (IlO.this.quf != null) {
                IlO.this.quf.IlO(3);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, long j) {
            String unused = IlO.this.IlO;
            if (!IlO.this.xF.get()) {
                IlO.this.OOq();
            }
            IlO.this.pP = false;
            IlO.this.EO.removeCallbacks(IlO.this.AK);
            IlO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (IlO.this.Bc != null) {
                        IlO.this.Bc.MY();
                    }
                }
            });
            if (!IlO.this.xF.get()) {
                IlO.this.YA = j;
                IlO ilO2 = IlO.this;
                ilO2.IlO(ilO2.zLG);
                IlO.this.nvX();
            }
            if (IlO.this.oc != null) {
                IlO.this.oc.EO();
            }
            Cc.IlO(IlO.this.lEW, 0);
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            String unused = IlO.this.IlO;
            IlO.this.EO.removeCallbacks(IlO.this.AK);
            IlO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (IlO.this.Bc != null) {
                        IlO.this.Bc.MY();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO2) {
            String unused = IlO.this.IlO;
            ilO2.IlO();
            ilO2.MY();
            ilO2.EO();
            if (oeT.vCE(IlO.this.lEW)) {
                com.bytedance.sdk.openadsdk.cl.EO.EO(new tV() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.5
                    @Override // com.bytedance.sdk.openadsdk.cl.tV
                    public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                        com.bytedance.sdk.openadsdk.cl.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                        try {
                            ilO3.MY("video_player");
                            ilO3.tV(zLG.IlO(IlO.this.lEW));
                            ilO3.IlO(BuildConfig.VERSION_NAME);
                        } catch (Throwable unused2) {
                        }
                        return ilO3;
                    }
                });
            }
            IlO.this.EO.removeCallbacks(IlO.this.AK);
            IlO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (IlO.this.Bc != null) {
                        IlO.this.Bc.MY();
                    }
                    if (IlO.this.wPn != null) {
                        IlO.this.wPn.MY(IlO.this.ssS, com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(IlO.this.DmF, IlO.this.lMM));
                    }
                }
            });
            IlO.this.IlO(ilO2);
            Cc.IlO(IlO.this.lEW, 6);
            com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY(IlO.this.lEW);
            if (IlO.this.oc != null) {
                IlO.this.oc.IlO(14);
            }
            if (IlO.this.quf != null) {
                IlO.this.quf.IlO(4);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, boolean z) {
            String unused = IlO.this.IlO;
            IlO.this.EO.removeCallbacks(IlO.this.AK);
            IlO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (IlO.this.Bc != null) {
                        IlO.this.Bc.MY();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void EO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            String unused = IlO.this.IlO;
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2) {
            String unused = IlO.this.IlO;
            DmF.IlO().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (IlO.this.vCE == null) {
                        return;
                    }
                    try {
                        final float fTV = IlO.this.vCE.tV();
                        final float fCc = IlO.this.vCE.Cc();
                        if (fTV == 0.0f || fCc == 0.0f) {
                            return;
                        }
                        IlO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (IlO.this.AK()) {
                                    if (!es.MY(IlO.this.lEW) && IlO.this.kBB.vCE != 4) {
                                        if (!es.EO(IlO.this.lEW)) {
                                            if (IlO.this.lEW.DM() != 3) {
                                                if (IlO.this.lEW.DM() == 0) {
                                                    IlO.this.EO(fTV, fCc);
                                                    return;
                                                } else {
                                                    IlO.this.MY(fTV, fCc);
                                                    return;
                                                }
                                            }
                                            IlO.this.IlO(true, fTV, fCc);
                                            return;
                                        }
                                        IlO.this.IlO(true, fTV, fCc);
                                        return;
                                    }
                                    IlO.this.IlO(true, fTV, fCc);
                                    return;
                                }
                                IlO.this.IlO(fTV, fCc);
                            }
                        });
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.oeT.EO(IlO.this.IlO, th.getMessage());
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i, int i2, int i3) {
            String unused = IlO.this.IlO;
            IlO.this.pP = true;
            IlO.this.gQ();
            IlO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.9
                @Override // java.lang.Runnable
                public void run() {
                    if (IlO.this.Bc != null) {
                        IlO.this.Bc.cl();
                    }
                }
            });
            Cc.IlO(IlO.this.lEW, 3);
            if (IlO.this.oc != null) {
                IlO.this.oc.IlO(4);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, int i) {
            String unused = IlO.this.IlO;
            IlO.this.pP = false;
            IlO.this.EO.removeCallbacks(IlO.this.AK);
            IlO.this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.10
                @Override // java.lang.Runnable
                public void run() {
                    if (IlO.this.Bc != null) {
                        IlO.this.Bc.MY();
                    }
                }
            });
            Cc.IlO(IlO.this.lEW, 0);
            if (IlO.this.oc != null) {
                IlO.this.oc.IlO(5);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO, long j, long j2) {
            long j3;
            long j4;
            if (Math.abs(j - IlO.this.DmF) < 50) {
                return;
            }
            if (!IlO.this.xF.get()) {
                IlO.this.OOq();
            }
            IlO ilO2 = IlO.this;
            ilO2.IlO(ilO2.zLG);
            IlO.this.IlO(j, j2);
            IlO.this.MY(j, j2);
            com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = IlO.this.lEW.QfH();
            if (ilOQfH == null || ilOQfH.IlO() == null) {
                j3 = j;
                j4 = j2;
            } else {
                j3 = j;
                j4 = j2;
                ilOQfH.IlO().IlO(j3, j4, IlO.this.oc);
            }
            if (!this.MY || j4 - j3 >= 500) {
                return;
            }
            this.MY = false;
            IlO(ilO);
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void tV(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = IlO.this.lEW.QfH();
            if (ilOQfH != null && ilOQfH.IlO() != null) {
                ilOQfH.IlO().MY(IlO.this.DmF);
            }
            Cc.IlO(IlO.this.lEW, 3);
            if (IlO.this.oc != null) {
                IlO.this.oc.IlO(0);
            }
            if (IlO.this.quf != null) {
                IlO.this.quf.IlO(2);
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO.InterfaceC0203IlO
        public void Cc(com.bykv.vk.openvk.IlO.IlO.IlO.IlO ilO) {
            Cc.IlO(IlO.this.lEW, 0);
            if (IlO.this.oc != null) {
                IlO.this.oc.IlO(1);
            }
            if (IlO.this.quf != null) {
                IlO.this.quf.IlO(1);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.rp.tV.EO.MY
        public void IlO(int i, int i2) {
            IlO ilO = IlO.this;
            ilO.MY(ilO.zLG);
            IlO.this.kBB.Cc = IlO.this.vCE.xF();
            if (oeT.vCE(IlO.this.lEW)) {
                com.bytedance.sdk.openadsdk.cl.EO.IlO(new tV() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.1.2
                    @Override // com.bytedance.sdk.openadsdk.cl.tV
                    public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                        com.bytedance.sdk.openadsdk.cl.MY.IlO ilO2 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                        try {
                            ilO2.MY("video_player");
                            ilO2.tV(zLG.IlO(IlO.this.lEW));
                            ilO2.IlO(BuildConfig.VERSION_NAME);
                        } catch (Throwable unused) {
                        }
                        return ilO2;
                    }
                });
            }
            IlO.this.vSq();
            IlO.this.xF.set(false);
            IlO ilO2 = IlO.this;
            ilO2.IlO(ilO2.zLG);
        }
    }

    public void YA() {
        this.DM.IlO((com.bykv.vk.openvk.IlO.IlO.IlO.IlO) null, 0, 0);
    }

    protected void IlO(boolean z, float f, float f2) {
        try {
            new StringBuilder("landingPageChangeVideoSize start.......").append(this.lEW.ssS());
            if (!quf() || z) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (DM() != null) {
                    if (DM() instanceof TextureView) {
                        ((TextureView) DM()).setLayoutParams(layoutParams);
                    } else if (DM() instanceof SurfaceView) {
                        ((SurfaceView) DM()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.tl.getLayoutParams();
                    if (this.tl.getHeight() > 0) {
                        float fMin = Math.min(this.tl.getWidth() / f, this.tl.getHeight() / f2);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f * fMin);
                            layoutParams.height = (int) (f2 * fMin);
                            if (DM() instanceof TextureView) {
                                ((TextureView) DM()).setLayoutParams(layoutParams);
                            } else if (DM() instanceof SurfaceView) {
                                ((SurfaceView) DM()).setLayoutParams(layoutParams);
                            }
                            if (this.kBB.vCE == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.tl.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO(this.IlO, "changeSize error", th);
        }
    }

    public IlO(Context context, ViewGroup viewGroup, oeT oet, Bc bc) {
        super(context, oet, viewGroup);
        this.BS = 0L;
        this.ssS = 0L;
        this.gQ = false;
        this.YA = 0L;
        this.mmj = false;
        this.DM = new AnonymousClass1();
        this.AK = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.3
            @Override // java.lang.Runnable
            public void run() {
                if (IlO.this.wPn != null) {
                    IlO.this.ea();
                    IlO.this.wPn.IlO();
                }
            }
        };
        this.zLG = bc;
        this.HSR = oet.hFV();
        if (oet.xJ() && oet.QfH() != null && this.tl != null) {
            if (this.oc == null) {
                this.oc = vCE.IlO();
            }
            this.oc.IlO(this.tl, oet.QfH().bWL());
        }
        this.Bc = new com.bytedance.sdk.openadsdk.core.rp.MY.Cc(context.getApplicationContext(), new bWL(context), true, 17, this.lEW, this);
        this.Bc.IlO(this);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.IlO.IlO, com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        int iIlO;
        View view;
        super.IlO(eo);
        if (this.vCE != null) {
            return false;
        }
        eo.zPa();
        if (TextUtils.isEmpty(eo.zPa())) {
            return false;
        }
        eo.MY(com.bytedance.sdk.openadsdk.AXM.IlO.IlO("player_force_raw_url", 0) == 1);
        MY(eo);
        eo.tV(1);
        this.mmj = !eo.zPa().startsWith("http");
        if (this.oc != null) {
            if (this.kBB.vCE == 1) {
                iIlO = this.lEW.MY();
            } else {
                iIlO = this.lEW.IlO();
            }
            if (this.tl != null && (view = (View) this.tl.getParent()) != null) {
                try {
                    View viewFindViewById = view.findViewById(zPa.rp);
                    this.oc.IlO(view.findViewById(zPa.Ei), FriendlyObstructionPurpose.OTHER);
                    this.oc.IlO(viewFindViewById, FriendlyObstructionPurpose.OTHER);
                } catch (Throwable unused) {
                }
            }
            this.oc.IlO(iIlO > 0, iIlO / 1000.0f);
        }
        vSq();
        if (eo.NV() > 0) {
            this.DmF = eo.NV();
            this.NV = Math.max(this.NV, this.DmF);
        }
        if (this.Bc != null) {
            this.Bc.IlO();
            this.Bc.Bc();
            this.Bc.EO(eo.lEW(), eo.DmF());
            this.Bc.EO(this.tl);
        }
        this.vCE = new EO();
        this.vCE.IlO(this.DM);
        cl();
        this.ssS = 0L;
        ssS();
        return true;
    }

    private void ssS() {
        this.vCE.EO(dY());
        this.vCE.IlO(this.kBB);
        this.BS = System.currentTimeMillis();
        this.Bc.EO(8);
        this.Bc.EO(0);
        IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.2
            @Override // java.lang.Runnable
            public void run() {
                if (IlO.this.vCE == null) {
                    return;
                }
                IlO.this.BS = System.currentTimeMillis();
                IlO.this.Bc.tV(0);
                IlO.this.vCE.IlO(true, IlO.this.DmF, IlO.this.zPa);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gQ() {
        int iZLG;
        int i = this.kBB.vCE;
        if (i == 2 || i == 1) {
            iZLG = cl.tV().zLG() * 1000;
        } else {
            iZLG = i == 4 ? cl.tV().lEW(String.valueOf(this.HSR)) : 5000;
        }
        this.EO.removeCallbacks(this.AK);
        this.EO.postDelayed(this.AK, iZLG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HSR() {
        if (this.Bc == null) {
            return;
        }
        this.EO.removeCallbacks(this.AK);
        this.Bc.MY();
        this.ssS = System.currentTimeMillis() - this.BS;
        if (!this.gQ) {
            this.gQ = true;
            MY(this.lMM, this.lMM);
            long j = this.lMM;
            this.DmF = j;
            this.NV = j;
            MY(this.zLG);
        }
        if (this.wPn != null) {
            this.wPn.IlO(this.ssS, com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(this.DmF, this.lMM));
        }
        this.bWL = true;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void MY() {
        if (this.Bc != null) {
            this.Bc.IlO();
            this.Bc.ea();
            this.Bc.cL();
        }
        new Object[]{"resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.hp)};
        if (this.vCE != null) {
            if (this.vCE.Bc()) {
                if (this.hp) {
                    if (com.bytedance.sdk.openadsdk.core.DmF.kBB()) {
                        this.vCE.MY(3);
                        this.vCE.IlO(false, this.vCE.cl(), this.zPa);
                    } else {
                        es();
                    }
                } else {
                    MY(this.nvX);
                }
                new Object[]{"resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.hp)};
            } else {
                this.vCE.IlO(false, this.DmF, this.zPa);
            }
        }
        if (this.gQ || !this.xF.get()) {
            return;
        }
        wPn();
        com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = this.lEW.QfH();
        if (ilOQfH == null || ilOQfH.IlO() == null) {
            return;
        }
        ilOQfH.IlO().EO(Cc());
    }

    public void mmj() {
        if (this.gQ || !this.xF.get()) {
            return;
        }
        wPn();
        com.bytedance.sdk.openadsdk.core.EV.IlO ilOQfH = this.lEW.QfH();
        if (ilOQfH == null || ilOQfH.IlO() == null) {
            return;
        }
        ilOQfH.IlO().EO(Cc());
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void EO() {
        if (this.vCE == null) {
            return;
        }
        this.vCE.rp();
        this.vCE = null;
        if (this.Bc != null) {
            this.Bc.DmF();
        }
        this.EO.removeCallbacks(this.AK);
        this.EO.removeCallbacksAndMessages(null);
        if (this.oc != null) {
            this.oc.tV();
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void IlO(boolean z, int i) {
        EO();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void tV() {
        EO();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean AK() {
        return this.lEW.La() == 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(float f, float f2) {
        try {
            if (DM() != null && this.vCE != null && this.tl != null) {
                float width = this.tl.getWidth();
                float f3 = f / (width * 1.0f);
                float height = this.tl.getHeight();
                if (f3 <= f2 / (1.0f * height)) {
                    width = f * (height / f2);
                } else {
                    height = f2 * (width / f);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (DM() instanceof TextureView) {
                    ((TextureView) DM()).setLayoutParams(layoutParams);
                } else if (DM() instanceof SurfaceView) {
                    ((SurfaceView) DM()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO(this.IlO, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private boolean quf() {
        return DM() == null || this.vCE == null || (!com.bytedance.sdk.openadsdk.core.NV.tV.IlO(this.lEW.nvX()) ? this.lEW.uvo() != null : this.lEW.Ea() != null) || this.lEW.zLG() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void MY(float f, float f2) {
        IlO ilO;
        Throwable th;
        float f3;
        float f4;
        float f5;
        float f6;
        try {
            new StringBuilder("changeVideoSize start.......slot=").append(this.lEW.ssS());
            if (quf()) {
                return;
            }
            int[] iArrMY = BS.MY(cl.IlO());
            boolean z = false;
            boolean z2 = this.lEW.BES() == 1;
            float f7 = iArrMY[0];
            float f8 = iArrMY[1];
            try {
                if (!z2) {
                    f3 = f;
                    f4 = f2;
                    if (f3 < f4) {
                        IlO(f7, f8, f3, f4, false);
                        return;
                    }
                } else if (f > f2) {
                    try {
                        IlO(f7, f8, f, f2, true);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        ilO = this;
                    }
                } else {
                    f3 = f;
                    f4 = f2;
                }
                float f9 = f3 / f4;
                float f10 = f7 / f8;
                if (z2) {
                    if (f10 >= 0.5625f || f9 != 0.5625f) {
                        f6 = f3;
                        f5 = f4;
                    } else {
                        f6 = (f8 * 9.0f) / 16.0f;
                        z = true;
                        f5 = f8;
                    }
                } else if (f10 > 1.7777778f && f9 == 1.7777778f) {
                    f5 = (f7 * 9.0f) / 16.0f;
                    z = true;
                    f6 = f7;
                }
                if (z) {
                    f7 = f6;
                    f8 = f5;
                }
                int i = (int) f7;
                int i2 = (int) f8;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
                layoutParams.addRule(13);
                if (DM() != null) {
                    if (DM() instanceof TextureView) {
                        ((TextureView) DM()).setLayoutParams(layoutParams);
                    } else if (DM() instanceof SurfaceView) {
                        ((SurfaceView) DM()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.tl.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = i2;
                        layoutParams2.width = i;
                        this.tl.setLayoutParams(layoutParams2);
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            ilO = this;
        }
        th = th;
        com.bytedance.sdk.component.utils.oeT.IlO(ilO.IlO, "changeSize error", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EO(float f, float f2) {
        try {
            if (DM() != null && this.vCE != null) {
                boolean z = this.lEW.BES() == 1;
                int[] iArrMY = BS.MY(cl.IlO());
                IlO(iArrMY[0], iArrMY[1], f, f2, z);
            }
        } catch (Throwable unused) {
        }
    }

    private void IlO(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            try {
                f3 = this.lEW.fdM().EO();
                f4 = this.lEW.fdM().MY();
            } catch (Throwable unused) {
                return;
            }
        }
        if (f4 > 0.0f && f3 > 0.0f) {
            if (z) {
                if (f3 < f4) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
            } else if (f3 > f4) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
            }
            layoutParams.addRule(13);
            if (DM() != null) {
                if (DM() instanceof TextureView) {
                    ((TextureView) DM()).setLayoutParams(layoutParams);
                } else if (DM() instanceof SurfaceView) {
                    ((SurfaceView) DM()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.tl.getLayoutParams();
                if (!com.bytedance.sdk.component.adexpress.tV.MY.IlO(cl.IlO()) || this.tl.getHeight() <= 0 || layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                this.tl.setLayoutParams(layoutParams2);
            }
        }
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
            MY();
            if (this.Bc != null) {
                this.Bc.MY(false, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(final long j, final long j2) {
        this.lEW.EO(j);
        this.DmF = j;
        this.lMM = j2;
        final int iIlO = com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(j, j2);
        this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.tV.IlO.4
            @Override // java.lang.Runnable
            public void run() {
                IlO.this.Bc.IlO(j, j2);
                IlO.this.Bc.IlO(iIlO);
                try {
                    if (IlO.this.wPn != null) {
                        IlO.this.wPn.IlO(j, j2);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.IlO(IlO.this.IlO, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY DM() {
        if (this.Bc != null) {
            return this.Bc.hp();
        }
        return null;
    }

    public void zLG() {
        if (this.oc != null) {
            this.oc.IlO(2);
        }
    }

    public void BS() {
        if (this.oc != null) {
            this.oc.IlO(13);
        }
    }

    public void IlO(InterfaceC0293IlO interfaceC0293IlO) {
        this.quf = interfaceC0293IlO;
    }
}
