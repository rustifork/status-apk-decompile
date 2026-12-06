package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.component.utils.vSq;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class Bc extends View implements vSq.IlO {
    private boolean Bc;
    private List<View> Cc;
    private final Handler DmF;
    private IlO EO;
    private ViewTreeObserver.OnGlobalLayoutListener EV;
    private boolean IlO;
    private boolean MY;
    private final AtomicBoolean NV;
    private final Runnable bWL;
    private boolean hp;
    private int lEW;
    private boolean rp;
    private View tV;
    private List<View> vCE;

    public interface IlO {
        void IlO();

        void IlO(View view);

        void IlO(boolean z);

        void MY();
    }

    public Bc(Context context, View view, boolean z) {
        super(cl.IlO());
        this.DmF = new com.bytedance.sdk.component.utils.vSq(bWL.MY().getLooper(), this);
        this.NV = new AtomicBoolean(true);
        this.hp = false;
        this.bWL = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Bc.3
            @Override // java.lang.Runnable
            public void run() {
                if (Bc.this.EO != null) {
                    Bc.this.EO.IlO(Bc.this.tV);
                }
            }
        };
        this.rp = z;
        this.tV = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.EV = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.Bc.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Bc.this.hp) {
                    return;
                }
                Bc.this.Cc();
                Bc.this.tV();
            }
        };
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        IlO ilO = this.EO;
        if (ilO != null) {
            ilO.IlO(z);
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Bc = false;
        MY();
        if (this.EV != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.EV);
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        MY();
    }

    private void MY() {
        IlO ilO;
        if (!this.NV.getAndSet(false) || (ilO = this.EO) == null) {
            return;
        }
        ilO.IlO();
    }

    private void EO() {
        IlO ilO;
        if (this.NV.getAndSet(true) || (ilO = this.EO) == null) {
            return;
        }
        ilO.MY();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Cc();
        this.Bc = true;
        EO();
        IlO(false);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        EO();
    }

    public void setRefClickViews(List<View> list) {
        this.Cc = list;
    }

    public void setRefCreativeViews(List<View> list) {
        this.vCE = list;
    }

    public void IlO() {
        IlO(this.Cc, (com.bytedance.sdk.openadsdk.core.MY.EO) null);
        IlO(this.vCE, (com.bytedance.sdk.openadsdk.core.MY.EO) null);
    }

    public void IlO(List<View> list, com.bytedance.sdk.openadsdk.core.MY.EO eo) {
        if (com.bytedance.sdk.component.utils.hp.MY(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(eo);
                    view.setOnTouchListener(eo);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tV() {
        if (!this.MY || this.IlO) {
            return;
        }
        this.IlO = true;
        this.DmF.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cc() {
        if (this.IlO) {
            this.DmF.removeCallbacksAndMessages(null);
            this.IlO = false;
        }
    }

    public void setNeedCheckingShow(boolean z) {
        this.MY = z;
        if (!z && this.IlO) {
            Cc();
        } else {
            if (!z || this.IlO) {
                return;
            }
            tV();
        }
    }

    public void setCallback(IlO ilO) {
        this.EO = ilO;
    }

    public void setAdType(int i) {
        this.lEW = i;
    }

    @Override // com.bytedance.sdk.component.utils.vSq.IlO
    public void IlO(Message message) {
        if (message.what == 1 && this.IlO) {
            if (vCE() && dY.IlO(this.tV, 20, this.lEW, this.rp)) {
                Cc();
                this.hp = true;
                bWL.EO().post(this.bWL);
                IlO(true);
                return;
            }
            this.DmF.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    private boolean vCE() {
        View view = this.tV;
        if (view instanceof com.bytedance.sdk.openadsdk.core.lEW.xF) {
            return ((com.bytedance.sdk.openadsdk.core.lEW.xF) view).xF();
        }
        return true;
    }

    private void IlO(final boolean z) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        com.bytedance.sdk.component.utils.DmF.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Bc.2
            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserver viewTreeObserver2;
                if (Bc.this.EV != null && (viewTreeObserver2 = viewTreeObserver) != null) {
                    try {
                        viewTreeObserver2.removeOnGlobalLayoutListener(Bc.this.EV);
                    } catch (Exception unused) {
                    }
                }
                if (z) {
                    Bc.this.EV = null;
                }
            }
        });
    }
}
