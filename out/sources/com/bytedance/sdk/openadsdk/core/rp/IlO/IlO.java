package com.bytedance.sdk.openadsdk.core.rp.IlO;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.cl.tV;
import com.bytedance.sdk.openadsdk.core.EV.vCE;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.MY.Cc;
import com.bytedance.sdk.openadsdk.core.widget.es;
import com.bytedance.sdk.openadsdk.tV.Bc;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;
import com.bytedance.sdk.openadsdk.utils.zLG;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public abstract class IlO implements EO, vSq.IlO, com.bytedance.sdk.openadsdk.core.rp.MY.IlO {
    protected Cc Bc;
    protected SurfaceTexture Cc;
    protected final Context EV;
    protected WeakReference<EO.MY> OOq;
    private long YA;
    protected MY kBB;
    protected final oeT lEW;
    protected long lMM;
    protected vCE oc;
    protected boolean oeT;
    protected boolean pP;
    protected SurfaceHolder tV;
    protected final ViewGroup tl;
    protected com.bytedance.sdk.openadsdk.core.rp.tV.EO vCE;
    protected long vSq;
    protected EO.IlO wPn;
    protected boolean zPa;
    protected String IlO = "TTAD.VideoController";
    protected final int MY = 100;
    protected final vSq EO = new vSq(Looper.getMainLooper(), this);
    protected long DmF = 0;
    protected long NV = 0;
    protected final List<Runnable> rp = new ArrayList();
    protected boolean hp = false;
    protected boolean bWL = false;
    protected boolean ea = true;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    protected boolean f5401cl = false;
    protected boolean cL = false;
    protected boolean es = false;
    protected AtomicBoolean xF = new AtomicBoolean(false);
    protected AtomicBoolean AXM = new AtomicBoolean(false);
    protected boolean vAh = true;
    protected boolean dY = false;
    protected Runnable nvX = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO.1
        @Override // java.lang.Runnable
        public void run() {
            new Object[]{"resumeVideo: run ", Boolean.valueOf(IlO.this.hp)};
            IlO.this.es();
        }
    };
    private long mmj = 0;
    private boolean DM = true;
    private int zLG = 1;
    private final AtomicBoolean BS = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.component.utils.vSq.IlO
    public void IlO(Message message) {
    }

    public void IlO(EO.tV tVVar) {
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view, boolean z) {
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean bWL() {
        return true;
    }

    public long zPa() {
        return this.vSq;
    }

    public IlO(Context context, oeT oet, ViewGroup viewGroup) {
        this.lEW = oet;
        this.EV = context;
        this.tl = viewGroup;
        this.IlO += hashCode();
    }

    protected void cl() {
        if (this.vCE == null) {
            return;
        }
        if (ea()) {
            SurfaceTexture surfaceTexture = this.Cc;
            if (surfaceTexture == null || surfaceTexture == this.vCE.es()) {
                return;
            }
            this.vCE.IlO(this.Cc);
            return;
        }
        SurfaceHolder surfaceHolder = this.tV;
        if (surfaceHolder == null || surfaceHolder == this.vCE.cL()) {
            return;
        }
        this.vCE.IlO(this.tV);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        if (!oeT.vCE(this.lEW)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.cl.EO.IlO(new tV() { // from class: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO.2
            @Override // com.bytedance.sdk.openadsdk.cl.tV
            public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                try {
                    ilO.MY("video_player");
                    ilO.tV(zLG.IlO(IlO.this.lEW));
                    ilO.IlO(BuildConfig.VERSION_NAME);
                } catch (Throwable unused) {
                }
                return ilO;
            }
        });
        return false;
    }

    private boolean ea() {
        Cc cc = this.Bc;
        if (cc != null) {
            return cc.hp() instanceof com.bykv.vk.openvk.IlO.IlO.IlO.vCE.tV;
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public long Cc() {
        return this.DmF;
    }

    public void MY(long j) {
        this.DmF = j;
        this.NV = Math.max(this.NV, j);
    }

    protected void IlO(Runnable runnable) {
        if (this.Bc.oeT() && this.hp) {
            runnable.run();
        } else {
            MY(runnable);
        }
    }

    protected void MY(Runnable runnable) {
        this.rp.add(runnable);
    }

    protected void cL() {
        if (this.rp.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.rp).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.rp.clear();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, SurfaceHolder surfaceHolder) {
        this.hp = true;
        this.tV = surfaceHolder;
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo == null) {
            return;
        }
        eo.IlO(surfaceHolder);
        cL();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, SurfaceHolder surfaceHolder) {
        this.hp = false;
        this.tV = null;
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO(false);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, SurfaceTexture surfaceTexture) {
        this.hp = true;
        this.Cc = surfaceTexture;
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO(surfaceTexture);
            this.vCE.IlO(this.hp);
        }
        cL();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, SurfaceTexture surfaceTexture) {
        this.hp = false;
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO(false);
        }
        this.Cc = null;
        cL();
    }

    protected void es() {
        this.EO.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO.3
            @Override // java.lang.Runnable
            public void run() {
                if (IlO.this.vCE != null) {
                    new Object[]{"resumeVideo: execResumePlay", Boolean.valueOf(IlO.this.hp)};
                    IlO.this.vCE.NV();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public com.bykv.vk.openvk.IlO.IlO.IlO.IlO NV() {
        return this.vCE;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    /* JADX INFO: renamed from: xF, reason: merged with bridge method [inline-methods] */
    public final Cc EV() {
        return this.Bc;
    }

    public boolean AXM() {
        return this.ea;
    }

    public void IlO(boolean z) {
        this.ea = z;
        Cc cc = this.Bc;
        if (cc != null) {
            cc.tV(z);
        }
    }

    public void EO(long j) {
        this.mmj = j;
    }

    public boolean oeT() {
        return this.f5401cl;
    }

    public void tV(long j) {
        this.lMM = j;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public final long vCE() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo == null) {
            return 0L;
        }
        return eo.bWL();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public final int Bc() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo == null) {
            return 0;
        }
        return eo.ea();
    }

    public boolean vAh() {
        return this.zPa;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public final void IlO(final boolean z, String str) {
        this.zPa = z;
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.MY(z);
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.Bc, z, str);
        }
        if (this.oc != null) {
            if (com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
                this.oc.IlO(z);
            } else {
                this.EO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO.4
                    @Override // java.lang.Runnable
                    public void run() {
                        IlO.this.oc.IlO(z);
                    }
                });
            }
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public final long lEW() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo == null) {
            return 0L;
        }
        return eo.zPa();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean rp() {
        return this.bWL;
    }

    public final void MY(boolean z) {
        this.bWL = z;
    }

    protected void EO(boolean z) {
        this.es = z;
    }

    public boolean kBB() {
        return this.DM;
    }

    public final void tV(boolean z) {
        this.DM = z;
    }

    public void MY(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        MY my = (MY) eo;
        this.kBB = my;
        this.zPa = my.EV();
        eo.tV(String.valueOf(this.lEW.hFV()));
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public final boolean hp() {
        return this.pP;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public final int DmF() {
        return com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(this.NV, this.lMM);
    }

    public void Cc(boolean z) {
        this.vAh = z;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public final void MY(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        MY(my, view, false, false);
    }

    public final void MY(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view, boolean z, boolean z2) {
        EO(!this.es);
        Context context = this.EV;
        if (context != null && (context instanceof Activity)) {
            if (this.es) {
                IlO(z ? 8 : 0);
                Cc cc = this.Bc;
                if (cc != null) {
                    cc.IlO(this.tl);
                    this.Bc.EO(false);
                }
            } else {
                IlO(1);
                Cc cc2 = this.Bc;
                if (cc2 != null) {
                    cc2.MY(this.tl);
                    this.Bc.EO(false);
                }
            }
            WeakReference<EO.MY> weakReference = this.OOq;
            EO.MY my2 = weakReference != null ? weakReference.get() : null;
            if (my2 != null) {
                my2.IlO(this.es);
            }
        }
    }

    public final void IlO(EO.MY my) {
        this.OOq = new WeakReference<>(my);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public final void Cc(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        IlO(my, view, false);
    }

    public final boolean pP() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        return eo == null || eo.MY();
    }

    public final boolean tl() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        return eo != null && eo.vCE();
    }

    public final void IlO(int i) {
        Context context = this.EV;
        if (context == null) {
            return;
        }
        boolean z = i == 0 || i == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i);
            } catch (Throwable unused) {
            }
            if (!z) {
                activity.getWindow().setFlags(1024, 1024);
            } else {
                activity.getWindow().clearFlags(1024);
            }
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public final void EO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        Cc cc = this.Bc;
        if (cc != null) {
            cc.DmF();
        }
        IlO(true, 3);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public final void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view, boolean z, boolean z2) {
        if (this.ea) {
            IlO();
        }
        if (z && !this.ea && !pP()) {
            this.Bc.MY(!tl(), false);
            this.Bc.IlO(z2, true, false);
        }
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null && eo.vCE()) {
            this.Bc.vCE();
            this.Bc.Cc();
        } else {
            this.Bc.vCE();
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public final void tV(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, View view) {
        if (this.es) {
            EO(false);
            Cc cc = this.Bc;
            if (cc != null) {
                cc.MY(this.tl);
            }
            IlO(1);
            return;
        }
        IlO(true, 3);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public final void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, int i, boolean z) {
        if (this.EV == null) {
            return;
        }
        long j = (long) (((((long) i) * r0) * 1.0f) / 100.0f);
        if (this.lMM > 0) {
            this.YA = (int) j;
        } else {
            this.YA = 0L;
        }
        Cc cc = this.Bc;
        if (cc != null) {
            cc.IlO(this.YA);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public final void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, int i) {
        if (this.vCE == null) {
            return;
        }
        IlO(this.YA, EO(i));
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO
    public final void MY(com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY my, int i) {
        Cc cc = this.Bc;
        if (cc != null) {
            cc.vCE();
        }
    }

    private void IlO(long j, boolean z) {
        if (this.vCE == null) {
            return;
        }
        if (z) {
            YA();
        }
        this.vCE.IlO(j);
    }

    private boolean EO(int i) {
        return this.Bc.MY(i);
    }

    private void YA() {
        Cc cc = this.Bc;
        if (cc != null) {
            cc.tV(0);
            this.Bc.IlO(false, false);
            this.Bc.EO(false);
            this.Bc.Cc();
            this.Bc.Bc();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void OOq() {
        if (oeT.vCE(this.lEW) && this.AXM.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.cl.EO.MY(new tV() { // from class: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO.5
                @Override // com.bytedance.sdk.openadsdk.cl.tV
                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                    try {
                        ilO.MY("video_player");
                        ilO.tV(zLG.IlO(IlO.this.lEW));
                        ilO.IlO(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return ilO;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void IlO(Bc bc) {
        if (this.xF.compareAndSet(false, true)) {
            this.dY = true;
            vCE vce = this.oc;
            if (vce != null) {
                vce.IlO(lEW(), vAh());
            }
            ea.IlO ilO = new ea.IlO();
            ilO.IlO(kBB());
            ilO.tV(lEW());
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(cl.IlO(), this.Bc, ilO, bc);
        }
    }

    protected final void wPn() {
        this.dY = true;
        ea.IlO ilO = new ea.IlO();
        ilO.MY(Cc());
        ilO.tV(lEW() / ((long) dY()));
        ilO.EO(vCE());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY(EV(), ilO);
    }

    protected final void oc() {
        this.dY = true;
        ea.IlO ilO = new ea.IlO();
        ilO.MY(Cc());
        ilO.tV(lEW() / ((long) dY()));
        ilO.EO(vCE());
        ilO.IlO(zPa());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.Bc, ilO);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void MY(Bc bc) {
        this.dY = true;
        ea.IlO ilO = new ea.IlO();
        ilO.MY(Cc());
        ilO.tV(lEW() / ((long) dY()));
        ilO.EO(vCE());
        ilO.tV(Bc());
        ilO.IlO(zPa());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY(this.Bc, ilO, bc);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.IlO ilO) {
        this.dY = true;
        ea.IlO ilO2 = new ea.IlO();
        ilO2.EO(vCE());
        ilO2.tV(lEW() / ((long) dY()));
        ilO2.MY(Cc());
        ilO2.IlO(ilO);
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.EO(EV(), ilO2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void vSq() {
        this.dY = true;
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.lEW, this.Bc, this.kBB);
    }

    public int dY() {
        return this.zLG;
    }

    public void MY(int i) {
        this.zLG = i;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public final void IlO(EO.IlO ilO) {
        this.wPn = ilO;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rp.IlO.IlO$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[es.IlO.values().length];
            IlO = iArr;
            try {
                iArr[es.IlO.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[es.IlO.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[es.IlO.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.MY.IlO
    public final void IlO(es.IlO ilO, String str) {
        int i = AnonymousClass6.IlO[ilO.ordinal()];
        if (i == 1) {
            IlO();
            return;
        }
        if (i == 2) {
            EO();
        } else {
            if (i != 3) {
                return;
            }
            MY();
            this.f5401cl = false;
            this.cL = true;
        }
    }

    public final long lMM() {
        return Cc() + vCE();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public final void IlO() {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.EV();
        }
        if (this.oeT || !this.xF.get()) {
            return;
        }
        oc();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void IlO(long j) {
        this.vSq = j;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean IlO(float f) {
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            return eo.IlO(f);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void nvX() {
        com.bytedance.sdk.openadsdk.tV.IlO.tV.IlO(com.bytedance.sdk.openadsdk.kBB.IlO.IlO(this.lEW.BO(), true, this.lEW), 5, this.lEW.ED());
    }

    public final void Cc(long j) {
        this.DmF = j;
        this.NV = Math.max(this.NV, j);
        Cc cc = this.Bc;
        if (cc != null) {
            cc.IlO();
        }
        com.bytedance.sdk.openadsdk.core.rp.tV.EO eo = this.vCE;
        if (eo != null) {
            eo.IlO(true, this.DmF, this.zPa);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void IlO(long j, long j2) {
        if (!this.BS.get() && com.bytedance.sdk.openadsdk.vCE.IlO.IlO().EO() && (j * 1.0d) / j2 > 0.3d) {
            this.BS.set(true);
            if (this.lEW != null) {
                com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO("videoPercent30", this.lEW);
            }
        }
    }
}
