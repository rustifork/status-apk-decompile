package com.bytedance.sdk.openadsdk.ea.EO;

/* JADX INFO: loaded from: classes9.dex */
class tV implements MY {
    private static volatile tV IlO;

    @Override // com.bytedance.sdk.openadsdk.ea.EO.MY
    public void IlO(com.bytedance.sdk.openadsdk.ea.MY my) {
    }

    @Override // com.bytedance.sdk.openadsdk.ea.EO.MY
    public void IlO(com.bytedance.sdk.openadsdk.ea.MY my, boolean z) {
    }

    public static tV IlO() {
        if (IlO == null) {
            synchronized (tV.class) {
                if (IlO == null) {
                    IlO = new tV();
                }
            }
        }
        return IlO;
    }

    private tV() {
    }
}
