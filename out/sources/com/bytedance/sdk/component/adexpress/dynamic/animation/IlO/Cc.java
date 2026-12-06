package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends tV {
    public Cc(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.tV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    List<ObjectAnimator> IlO() {
        byte b;
        ArrayList arrayList = new ArrayList();
        String strAXM = this.MY.AXM();
        switch (strAXM.hashCode()) {
            case 3029889:
                b = !strAXM.equals("both") ? (byte) -1 : (byte) 0;
                break;
            case 3387192:
                if (strAXM.equals("none")) {
                    b = 3;
                    break;
                }
                break;
            case 483313230:
                if (strAXM.equals("forwards")) {
                    b = 1;
                    break;
                }
                break;
            case 1356771568:
                if (strAXM.equals("backwards")) {
                    b = 2;
                    break;
                }
                break;
        }
        if (b == 0) {
            IlO(arrayList);
            return arrayList;
        }
        if (b == 1) {
            tV(arrayList);
            return arrayList;
        }
        if (b == 2) {
            MY(arrayList);
            return arrayList;
        }
        EO(arrayList);
        return arrayList;
    }

    private void IlO(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.EO, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.MY.xF())).setDuration(((int) (this.MY.NV() * 1000.0d)) / 2);
        duration.setInterpolator(new LinearInterpolator());
        duration.setRepeatMode(2);
        this.MY.vCE(this.MY.ea() * 2);
        list.add(IlO(duration));
    }

    private void MY(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.EO, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.MY.xF())).setDuration((int) (this.MY.NV() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.Cc.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Cc.this.EO.setTranslationY(0.0f);
            }
        });
        list.add(IlO(duration));
    }

    private void EO(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.EO, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.MY.xF())).setDuration((int) (this.MY.NV() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.Cc.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Cc.this.EO.setTranslationY(0.0f);
            }
        });
        list.add(IlO(duration));
    }

    private void tV(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.EO, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.MY.xF())).setDuration((int) (this.MY.NV() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        list.add(IlO(duration));
    }
}
