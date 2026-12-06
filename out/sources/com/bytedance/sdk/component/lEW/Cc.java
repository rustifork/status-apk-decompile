package com.bytedance.sdk.component.lEW;

/* JADX INFO: loaded from: classes9.dex */
public class Cc {
    private static NV IlO = new NV() { // from class: com.bytedance.sdk.component.lEW.Cc.1
        @Override // com.bytedance.sdk.component.lEW.NV
        public DmF createThreadFactory(int i, String str) {
            return new DmF(i, str);
        }
    };

    public static void IlO(NV nv) {
        IlO = nv;
    }

    public static NV IlO() {
        return IlO;
    }
}
