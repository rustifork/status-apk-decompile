package com.bytedance.adsdk.ugeno.IlO.MY;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends IlO {
    public MY(Context context, com.bytedance.adsdk.ugeno.MY.EO eo, String str, TreeMap<Float, String> treeMap) {
        super(context, eo, str, treeMap);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.IlO.MY.MY$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[com.bytedance.adsdk.ugeno.IlO.tV.values().length];
            IlO = iArr;
            try {
                iArr[com.bytedance.adsdk.ugeno.IlO.tV.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                IlO[com.bytedance.adsdk.ugeno.IlO.tV.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.MY.IlO
    public void MY() {
        float fBWL;
        switch (AnonymousClass1.IlO[this.tV.ordinal()]) {
            case 1:
                fBWL = this.Bc.bWL();
                break;
            case 2:
                fBWL = this.Bc.ea();
                break;
            case 3:
                fBWL = this.Bc.zPa();
                break;
            case 4:
                fBWL = this.Bc.cl();
                break;
            case 5:
                fBWL = this.Bc.cL();
                break;
            case 6:
                fBWL = this.Bc.es();
                break;
            case 7:
                fBWL = this.Bc.xF();
                break;
            case 8:
                fBWL = this.Bc.AXM();
                break;
            case 9:
                fBWL = this.Bc.oeT();
                break;
            default:
                fBWL = 0.0f;
                break;
        }
        this.Cc.add(Keyframe.ofFloat(0.0f, fBWL));
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.MY.IlO
    public void IlO(float f, String str) {
        float fIlO;
        if (this.MY.startsWith(com.bytedance.adsdk.ugeno.IlO.tV.TRANSLATE.IlO()) || this.tV == com.bytedance.adsdk.ugeno.IlO.tV.BORDER_RADIUS) {
            fIlO = lEW.IlO(this.IlO, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str, 0.0f));
        } else {
            fIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str, 0.0f);
        }
        this.Cc.add(Keyframe.ofFloat(f, fIlO));
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.MY.IlO
    public TypeEvaluator vCE() {
        return new FloatEvaluator();
    }
}
