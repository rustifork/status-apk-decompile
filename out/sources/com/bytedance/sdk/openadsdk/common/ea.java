package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.EO.NV;
import com.bytedance.sdk.openadsdk.EO.rp;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class ea extends com.bytedance.sdk.openadsdk.core.Cc.EO implements NV.MY {
    private final com.bytedance.sdk.openadsdk.EO.NV Bc;
    private String Cc;
    private IlO EO;
    private View IlO;
    private oeT MY;
    private Context tV;
    private boolean vCE;

    public interface IlO {
        void IlO(View view);

        void IlO(FilterWord filterWord);

        void MY(View view);
    }

    public ea(Context context, oeT oet) {
        this(context.getApplicationContext());
        this.MY = oet;
        this.tV = context;
        tV();
        Cc();
    }

    private void tV() {
        this.Bc.IlO(this.MY.KT());
        this.Bc.IlO(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ea(Context context) {
        this(context, (AttributeSet) null);
    }

    public ea(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ea(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.vCE = false;
        this.Bc = new com.bytedance.sdk.openadsdk.EO.NV();
        IlO(context, attributeSet);
    }

    private void IlO(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.ea.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ea.this.Bc != null) {
                    ea.this.Bc.Cc();
                } else {
                    ea.this.MY();
                }
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.IlO = new com.bytedance.sdk.openadsdk.EO.DmF(context, this.Bc);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = BS.MY(getContext(), 20.0f);
        layoutParams.rightMargin = BS.MY(getContext(), 20.0f);
        this.IlO.setLayoutParams(layoutParams);
        this.IlO.setClickable(true);
        Cc();
    }

    private void Cc() {
        com.bytedance.sdk.openadsdk.EO.NV nv;
        oeT oet = this.MY;
        if (oet == null || (nv = this.Bc) == null) {
            return;
        }
        nv.IlO(oet.cJK());
    }

    public void setDislikeSource(String str) {
        this.Cc = str;
        this.Bc.MY(str);
    }

    public void IlO() {
        if (this.IlO.getParent() == null) {
            addView(this.IlO);
        }
        setVisibility(0);
        this.vCE = true;
        IlO ilO = this.EO;
        if (ilO != null) {
            ilO.IlO(this);
        }
    }

    public void MY() {
        setVisibility(8);
        this.vCE = false;
        IlO ilO = this.EO;
        if (ilO != null) {
            ilO.MY(this);
        }
    }

    public void setCallback(IlO ilO) {
        this.EO = ilO;
    }

    @Override // com.bytedance.sdk.openadsdk.EO.NV.MY
    public void IlO(int i) {
        if (com.bytedance.sdk.openadsdk.EO.NV.MY == i) {
            FilterWord filterWordMY = this.Bc.MY();
            if (filterWordMY == null || com.bytedance.sdk.openadsdk.EO.NV.IlO.equals(filterWordMY)) {
                return;
            }
            IlO ilO = this.EO;
            if (ilO != null) {
                try {
                    ilO.IlO(filterWordMY);
                } catch (Throwable unused) {
                }
            }
            MY();
            return;
        }
        if (com.bytedance.sdk.openadsdk.EO.NV.EO == i) {
            MY();
        } else if (com.bytedance.sdk.openadsdk.EO.NV.Cc == i) {
            EO();
        }
    }

    public void EO() {
        Context context = this.tV;
        if (context instanceof Activity) {
            boolean zIsFinishing = ((Activity) context).isFinishing();
            com.bytedance.sdk.openadsdk.EO.rp rpVar = new com.bytedance.sdk.openadsdk.EO.rp(this.tV, this.Bc);
            rpVar.IlO(vCE());
            rpVar.IlO(this.MY.KT(), this.MY.eDn().toString());
            rpVar.IlO(this.Cc);
            if (zIsFinishing || rpVar.isShowing()) {
                return;
            }
            rpVar.show();
        }
    }

    private rp.IlO vCE() {
        return new rp.IlO() { // from class: com.bytedance.sdk.openadsdk.common.ea.2
            @Override // com.bytedance.sdk.openadsdk.EO.rp.IlO
            public void IlO() {
                ea.this.setVisibility(8);
            }

            @Override // com.bytedance.sdk.openadsdk.EO.rp.IlO
            public void MY() {
                ea.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.EO.rp.IlO
            public void EO() {
                ea.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.EO.rp.IlO
            public void IlO(int i, FilterWord filterWord, String str) {
                ea.this.Bc.EO(str);
                ea.this.setVisibility(0);
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.sdk.openadsdk.EO.NV nv = this.Bc;
        if (nv != null) {
            nv.IlO();
        }
    }
}
