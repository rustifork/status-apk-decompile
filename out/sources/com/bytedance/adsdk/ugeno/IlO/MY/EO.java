package com.bytedance.adsdk.ugeno.IlO.MY;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends IlO {
    public EO(Context context, com.bytedance.adsdk.ugeno.MY.EO eo, String str, TreeMap<Float, String> treeMap) {
        super(context, eo, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.MY.IlO
    public void MY() {
        if (this.tV == com.bytedance.adsdk.ugeno.IlO.tV.BACKGROUND_COLOR) {
            this.Cc.add(Keyframe.ofInt(0.0f, this.Bc.DM()));
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.MY.IlO
    public void IlO(float f, String str) {
        Keyframe keyframeOfInt;
        if (this.tV == com.bytedance.adsdk.ugeno.IlO.tV.BACKGROUND_COLOR) {
            keyframeOfInt = Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str));
        } else {
            keyframeOfInt = Keyframe.ofInt(f, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str, 0));
        }
        this.Cc.add(keyframeOfInt);
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.MY.IlO
    public TypeEvaluator vCE() {
        if (this.tV == com.bytedance.adsdk.ugeno.IlO.tV.BACKGROUND_COLOR) {
            return new ArgbEvaluator();
        }
        return new IntEvaluator();
    }
}
