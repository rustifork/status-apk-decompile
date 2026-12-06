package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class rp {
    private boolean EO = true;
    protected int IlO;
    private final com.bytedance.sdk.openadsdk.component.reward.IlO.IlO MY;
    private IlO tV;

    public rp(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        this.IlO = 0;
        this.MY = ilO;
        EO();
        if (ilO.IlO == 2) {
            return;
        }
        try {
            this.IlO = BS.EO(ilO.BS, BS.IlO());
            if (!ilO.BS.getWindow().hasFeature(1)) {
                ilO.BS.requestWindowFeature(1);
            }
            ilO.BS.getWindow().addFlags(16777344);
            if (ilO.fdM != 2 && BS.EO(ilO.BS)) {
                return;
            }
            ilO.BS.getWindow().addFlags(1024);
        } catch (Throwable th) {
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    public void IlO(vSq vsq) {
        if (vsq == null) {
            return;
        }
        vsq.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.rp.1
            @Override // java.lang.Runnable
            public void run() {
                View viewFindViewById;
                try {
                    View decorView = rp.this.MY.BS.getWindow().getDecorView();
                    if (decorView == null || (viewFindViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                        return;
                    }
                    viewFindViewById.setVisibility(8);
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    private void EO() {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        ilO.hL = ilO.MY.La();
        if (26 == Build.VERSION.SDK_INT) {
            if (this.MY.BS.getResources().getConfiguration().orientation == 1) {
                this.MY.fdM = 1;
                return;
            } else {
                this.MY.fdM = 2;
                return;
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
        ilO2.fdM = ilO2.MY.BES();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO(boolean z) {
        float fMin;
        float fMax;
        int iMax;
        int iMax2;
        int i;
        if (Build.VERSION.SDK_INT != 26) {
            if (Build.VERSION.SDK_INT == 27) {
                try {
                    tV();
                } catch (Throwable unused) {
                }
            } else {
                tV();
            }
        }
        float fCc = Cc();
        float fVCE = vCE();
        if (this.MY.fdM == 2) {
            fMin = Math.max(fCc, fVCE);
            fMax = Math.min(fCc, fVCE);
        } else {
            fMin = Math.min(fCc, fVCE);
            fMax = Math.max(fCc, fVCE);
        }
        Activity activity = this.MY.BS;
        int iEO = BS.EO(activity, BS.IlO());
        if (this.MY.fdM != 2) {
            if (BS.EO(activity)) {
                fMax -= iEO;
            }
        } else if (BS.EO(activity)) {
            fMin -= iEO;
        }
        if (z) {
            this.MY.Jz = (int) fMin;
            this.MY.wD = (int) fMax;
            return;
        }
        int i2 = 20;
        if (this.MY.fdM != 2) {
            if (this.MY.hL == 0.0f || this.MY.hL == 100.0f) {
                i2 = 0;
                iMax = 0;
                iMax2 = 0;
                i = 0;
            } else {
                iMax2 = (int) Math.max((fMax - (((fMin - 20.0f) - 20.0f) / this.MY.hL)) / 2.0f, 0.0f);
                i = iMax2;
                iMax = 20;
            }
        } else if (this.MY.hL != 0.0f && this.MY.hL != 100.0f) {
            iMax = (int) Math.max((fMin - (((fMax - 20.0f) - 20.0f) * this.MY.hL)) / 2.0f, 0.0f);
            iMax2 = 20;
            i = 20;
            i2 = iMax;
        }
        float f = i2;
        float f2 = iMax;
        this.MY.Jz = (int) ((fMin - f) - f2);
        float f3 = iMax2;
        float f4 = i;
        this.MY.wD = (int) ((fMax - f3) - f4);
        if (this.MY.ED == null || this.MY.ED.DmF <= 0) {
            activity.getWindow().getDecorView().setPadding(BS.MY(activity, f), BS.MY(activity, f3), BS.MY(activity, f2), BS.MY(activity, f4));
        }
    }

    public void MY(vSq vsq) {
        try {
            if (this.MY.ED == null || this.MY.ED.DmF <= 0) {
                final boolean z = true;
                final boolean z2 = this.EO && com.bytedance.sdk.openadsdk.core.cl.tV().nvX() == 1;
                if (!this.EO || !BS.EO(this.MY.BS)) {
                    z = false;
                }
                if (z || z2) {
                    if (this.tV == null) {
                        this.tV = new IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.rp.2
                            boolean IlO;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super();
                            }

                            /* JADX WARN: Removed duplicated region for block: B:28:0x00e9 A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:8:0x006a, B:10:0x0088, B:12:0x0097, B:14:0x00ab, B:15:0x00af, B:26:0x00e3, B:28:0x00e9, B:29:0x00ee, B:31:0x00fc, B:16:0x00b2, B:18:0x00bc, B:20:0x00d0, B:22:0x00d4, B:23:0x00da, B:25:0x00de, B:33:0x0102, B:35:0x0106, B:7:0x0045), top: B:38:0x0000 }] */
                            /* JADX WARN: Removed duplicated region for block: B:31:0x00fc A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001f, B:8:0x006a, B:10:0x0088, B:12:0x0097, B:14:0x00ab, B:15:0x00af, B:26:0x00e3, B:28:0x00e9, B:29:0x00ee, B:31:0x00fc, B:16:0x00b2, B:18:0x00bc, B:20:0x00d0, B:22:0x00d4, B:23:0x00da, B:25:0x00de, B:33:0x0102, B:35:0x0106, B:7:0x0045), top: B:38:0x0000 }] */
                            /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                            @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.rp.IlO
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            void IlO(int i, int i2) {
                                int iAbs;
                                float fIlO;
                                try {
                                    if (rp.this.MY.fdM != 2 || rp.this.MY.BS.getResources().getConfiguration().orientation != 2) {
                                        iAbs = Math.abs(BS.EV(rp.this.MY.BS) - rp.this.MY.BS.getWindow().getDecorView().getHeight());
                                    } else {
                                        iAbs = Math.abs(BS.rp(rp.this.MY.BS) - rp.this.MY.BS.getWindow().getDecorView().getWidth());
                                    }
                                    View decorView = rp.this.MY.BS.getWindow().getDecorView();
                                    int paddingLeft = decorView.getPaddingLeft();
                                    int paddingRight = decorView.getPaddingRight();
                                    int paddingBottom = decorView.getPaddingBottom();
                                    if (iAbs == 0) {
                                        int paddingTop = decorView.getPaddingTop();
                                        if (rp.this.MY.fdM != 1 || rp.this.MY.BS.getResources().getConfiguration().orientation != 1) {
                                            if (rp.this.MY.fdM == 2 && rp.this.MY.BS.getResources().getConfiguration().orientation == 2) {
                                                if (z) {
                                                    paddingLeft += (int) BS.IlO();
                                                }
                                                if (z2) {
                                                    fIlO = BS.IlO();
                                                }
                                            }
                                            if (decorView.isAttachedToWindow()) {
                                                decorView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                                                this.IlO = true;
                                            }
                                            if (rp.this.MY.hL != 100.0f) {
                                                decorView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                                                return;
                                            }
                                            return;
                                        }
                                        fIlO = BS.IlO();
                                        paddingTop += (int) fIlO;
                                        if (decorView.isAttachedToWindow()) {
                                        }
                                        if (rp.this.MY.hL != 100.0f) {
                                        }
                                    } else if (this.IlO) {
                                        decorView.setPadding(paddingLeft, 0, paddingRight, paddingBottom);
                                        this.IlO = false;
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        };
                    }
                    this.MY.BS.getWindow().getDecorView().addOnLayoutChangeListener(this.tV);
                }
                this.EO = false;
            }
        } catch (Exception unused) {
        }
    }

    public float[] IlO(int i) {
        float[] fArrMY = new float[2];
        Activity activity = this.MY.BS;
        View decorView = activity.getWindow().getDecorView();
        if (Build.VERSION.SDK_INT >= 35 && this.MY.MY.La() == 100.0f) {
            fArrMY[0] = decorView.getWidth() - decorView.getPaddingLeft();
            fArrMY[1] = decorView.getHeight() - decorView.getPaddingTop();
        } else {
            fArrMY[0] = decorView.getWidth() - (decorView.getPaddingLeft() * 2);
            fArrMY[1] = decorView.getHeight() - (decorView.getPaddingTop() * 2);
        }
        fArrMY[0] = BS.EO(activity, fArrMY[0]);
        float fEO = BS.EO(activity, fArrMY[1]);
        fArrMY[1] = fEO;
        if (fArrMY[0] < 10.0f || fEO < 10.0f) {
            fArrMY = MY(this.IlO);
        }
        if (Build.VERSION.SDK_INT != 26 && Build.VERSION.SDK_INT != 27 && activity.getResources() != null && activity.getResources().getConfiguration() != null) {
            if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i) {
                if (i == 2) {
                    float f = fArrMY[0];
                    float f2 = fArrMY[1];
                    if (f < f2) {
                        fArrMY[1] = f;
                        fArrMY[0] = f2;
                        return fArrMY;
                    }
                } else {
                    float f3 = fArrMY[0];
                    float f4 = fArrMY[1];
                    if (f3 > f4) {
                        fArrMY[1] = f3;
                        fArrMY[0] = f4;
                    }
                }
            }
        }
        return fArrMY;
    }

    public void IlO() {
        BS.IlO(this.MY.BS);
        this.MY.BS.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.rp.3
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (rp.this.MY.BS.isFinishing()) {
                            return;
                        }
                        rp.this.MY.BS.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.rp.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                BS.IlO(rp.this.MY.BS);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        oeT.EO("TTAD.RFSM", e.getMessage());
                    }
                }
            }
        });
    }

    private float[] MY(int i) {
        float fVCE = vCE();
        float fCc = Cc();
        if ((this.MY.fdM == 1) != (fVCE > fCc)) {
            float f = fVCE + fCc;
            fCc = f - fCc;
            fVCE = f - fCc;
        }
        if (this.MY.fdM == 1) {
            fVCE -= i;
        } else {
            fCc -= i;
        }
        return new float[]{fCc, fVCE};
    }

    private void tV() {
        if (this.MY.fdM == 2) {
            if (this.MY.nm) {
                IlO(this.MY.BS, 8);
                return;
            } else {
                IlO(this.MY.BS, 0);
                return;
            }
        }
        IlO(this.MY.BS, 1);
    }

    private static void IlO(Activity activity, int i) {
        if (activity.getRequestedOrientation() == i) {
            return;
        }
        activity.setRequestedOrientation(i);
    }

    private float Cc() {
        return BS.EO(this.MY.BS, BS.rp(this.MY.BS));
    }

    private float vCE() {
        return BS.EO(this.MY.BS, BS.EV(this.MY.BS));
    }

    public void MY() {
        if (this.tV != null) {
            this.MY.BS.getWindow().getDecorView().removeOnLayoutChangeListener(this.tV);
            this.tV = null;
        }
    }

    private static abstract class IlO implements View.OnLayoutChangeListener {
        private int IlO;
        private int MY;

        abstract void IlO(int i, int i2);

        private IlO() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 == this.IlO && i10 == this.MY) {
                return;
            }
            this.IlO = i9;
            this.MY = i10;
            IlO(i9, i10);
        }
    }
}
