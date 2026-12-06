package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2901Jc extends AbstractRunnableC3224Vt {
    public static String[] A02 = {"LRx", "usnMdIZ0FvkqiUZevNTWLktoEg5pLAC7", "DXfpDntuFVUaB3iAC9xpEYaXMcysh68b", "KPagnGwIHNxRQqHn90bhIF", "OiThbZ96vqk0YqBrWrlbCPGqj", "zO4ylzajSSdkzzLOGvXbKRrkPLlgkkF6", "2QDKj7W9IPpyibsxcOZVzQQBEZY6mcrJ", "j8cJ2BFMipeHC45SmF0VkU4zcd"};
    public final /* synthetic */ JU A00;
    public final /* synthetic */ boolean A01;

    public C2901Jc(JU ju, boolean z) {
        this.A00 = ju;
        this.A01 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3224Vt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07() {
        boolean z;
        AbstractC3267Xm abstractC3267XmA0C = this.A00.A0N.A0C();
        if (abstractC3267XmA0C != null) {
            if (!this.A01) {
                boolean zA0B = abstractC3267XmA0C.A0B();
                if (A02[4].length() != 25) {
                    throw new RuntimeException();
                }
                A02[4] = "GjOMFYo3T7nhomgErVvGRCVPy";
                z = !zA0B;
            }
            abstractC3267XmA0C.setPageDetailsVisible(z);
            abstractC3267XmA0C.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }
}
