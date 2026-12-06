package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes9.dex */
public class rp extends YogaNodeJNIBase {
    protected void finalize() throws Throwable {
        try {
            hp();
        } finally {
            super.finalize();
        }
    }

    public void hp() {
        if (this.IlO != 0) {
            long j = this.IlO;
            this.IlO = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
