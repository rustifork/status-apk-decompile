package com.bytedance.adsdk.ugeno.DmF.Bc;

import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
public abstract class IlO extends com.bytedance.adsdk.ugeno.MY.IlO<com.bytedance.adsdk.ugeno.DmF.MY.IlO> {
    public IlO(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.MY.IlO, com.bytedance.adsdk.ugeno.MY.EO
    public void MY() {
        super.MY();
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        str.hashCode();
        switch (str) {
            case "onVideoProgress":
            case "onVideoFinish":
            case "onVideoPlay":
            case "onVideoResume":
            case "onVideoPause":
                MY(str, str2);
                break;
        }
    }
}
