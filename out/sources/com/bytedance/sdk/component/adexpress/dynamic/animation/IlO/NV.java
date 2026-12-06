package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class NV extends tV {
    private float Cc;
    private IlO tV;
    private float vCE;

    public NV(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.tV
    List<ObjectAnimator> IlO() {
        int i;
        String str;
        if ((this.EO instanceof ImageView) && (this.EO.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc)) {
            this.EO = (View) this.EO.getParent();
        }
        this.EO.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.EO, "alpha", 0.0f, 1.0f).setDuration((int) (this.MY.NV() * 1000.0d));
        this.tV = new IlO(this.EO);
        final int i2 = this.EO.getLayoutParams().height;
        this.Cc = i2;
        this.vCE = this.EO.getLayoutParams().width;
        if ("left".equals(this.MY.IlO()) || "right".equals(this.MY.IlO())) {
            i = (int) this.vCE;
            str = "width";
        } else {
            str = "height";
            i = i2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.tV, str, 0, i).setDuration((int) (this.MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        arrayList.add(IlO(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.NV.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                NV.this.tV.IlO(i2);
            }
        });
        return arrayList;
    }

    private class IlO {
        private View MY;

        public IlO(View view) {
            this.MY = view;
        }

        public void IlO(int i) {
            if ("top".equals(NV.this.MY.IlO())) {
                if (NV.this.EO instanceof ViewGroup) {
                    for (int i2 = 0; i2 < ((ViewGroup) NV.this.EO).getChildCount(); i2++) {
                        ((ViewGroup) NV.this.EO).getChildAt(i2).setTranslationY(i - NV.this.Cc);
                    }
                }
                NV.this.EO.setTranslationY(NV.this.Cc - i);
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.MY.getLayoutParams();
            layoutParams.height = i;
            this.MY.setLayoutParams(layoutParams);
            this.MY.requestLayout();
        }
    }
}
