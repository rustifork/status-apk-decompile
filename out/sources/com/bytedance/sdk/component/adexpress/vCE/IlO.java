package com.bytedance.sdk.component.adexpress.vCE;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bytedance.sdk.component.utils.vSq;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends TextSwitcher implements ViewSwitcher.ViewFactory, vSq.IlO {
    private int Bc;
    private Context Cc;
    private float DmF;
    private int EO;
    private int EV;
    Animation.AnimationListener IlO;
    private List<String> MY;
    private int NV;
    private Handler bWL;
    private int hp;
    private int lEW;
    private int rp;
    private final int tV;
    private TextView vCE;

    public IlO(Context context, int i, float f, int i2, int i3) {
        super(context);
        this.MY = new ArrayList();
        this.EO = 0;
        this.tV = 1;
        this.bWL = new vSq(Looper.getMainLooper(), this);
        this.IlO = new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.vCE.IlO.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (IlO.this.vCE != null) {
                    IlO.this.vCE.setText("");
                }
            }
        };
        this.Cc = context;
        this.lEW = i;
        this.DmF = f;
        this.NV = i2;
        this.hp = i3;
        EO();
    }

    private void EO() {
        setFactory(this);
    }

    public void setAnimationType(int i) {
        this.rp = i;
    }

    public void setAnimationDuration(int i) {
        this.Bc = i;
    }

    public void IlO() {
        int i = this.rp;
        if (i == 1) {
            setInAnimation(getContext(), com.bytedance.sdk.component.utils.pP.DmF(this.Cc, "tt_text_animation_y_in"));
            setOutAnimation(getContext(), com.bytedance.sdk.component.utils.pP.DmF(this.Cc, "tt_text_animation_y_out"));
        } else if (i == 0) {
            setInAnimation(getContext(), com.bytedance.sdk.component.utils.pP.DmF(this.Cc, "tt_text_animation_x_in"));
            setOutAnimation(getContext(), com.bytedance.sdk.component.utils.pP.DmF(this.Cc, "tt_text_animation_x_in"));
            getInAnimation().setInterpolator(new LinearInterpolator());
            getOutAnimation().setInterpolator(new LinearInterpolator());
            getInAnimation().setAnimationListener(this.IlO);
            getOutAnimation().setAnimationListener(this.IlO);
        }
        this.bWL.sendEmptyMessage(1);
    }

    public void setAnimationText(List<String> list) {
        this.MY = list;
    }

    public void MY() {
        List<String> list = this.MY;
        if (list == null || list.size() <= 0) {
            return;
        }
        int i = this.EO;
        this.EO = i + 1;
        this.EV = i;
        setText(this.MY.get(i));
        if (this.EO > this.MY.size() - 1) {
            this.EO = 0;
        }
    }

    public void setTextColor(int i) {
        this.lEW = i;
    }

    public void setTextSize(float f) {
        this.DmF = f;
    }

    public void setMaxLines(int i) {
        this.NV = i;
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(getContext());
        this.vCE = textView;
        textView.setTextColor(this.lEW);
        this.vCE.setTextSize(this.DmF);
        this.vCE.setMaxLines(this.NV);
        this.vCE.setTextAlignment(this.hp);
        return this.vCE;
    }

    @Override // com.bytedance.sdk.component.utils.vSq.IlO
    public void IlO(Message message) {
        if (message.what != 1) {
            return;
        }
        MY();
        this.bWL.sendEmptyMessageDelayed(1, this.Bc);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY(this.MY.get(this.EV), this.DmF, false)[0], 1073741824), i);
        } catch (Exception unused) {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.bWL.removeMessages(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.bWL.sendEmptyMessageDelayed(1, this.Bc);
    }
}
