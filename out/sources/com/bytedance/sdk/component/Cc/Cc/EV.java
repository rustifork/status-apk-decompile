package com.bytedance.sdk.component.Cc.Cc;

/* JADX INFO: loaded from: classes9.dex */
public class EV extends IlO {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.bytedance.sdk.component.Cc.EO.EO] */
    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        final com.bytedance.sdk.component.Cc.EO.EO eo2;
        final com.bytedance.sdk.component.Cc.EO.vCE vceCL = eo.cL();
        com.bytedance.sdk.component.Cc.tV tVVarTV = vceCL.tV();
        eo.IlO(false);
        try {
            com.bytedance.sdk.component.Cc.vCE vceIlO = tVVarTV.IlO(new com.bytedance.sdk.component.Cc.MY.MY(eo.IlO(), eo.hp(), eo.bWL(), eo.AXM()));
            int iMY = vceIlO.MY();
            eo.IlO(vceIlO.IlO());
            eo2 = 200;
            try {
                if (vceIlO.MY() == 200) {
                    final byte[] bArr = (byte[]) vceIlO.EO();
                    eo.IlO(new MY(bArr, vceIlO));
                    final String strDmF = eo.DmF();
                    final com.bytedance.sdk.component.Cc.MY myEs = eo.es();
                    if (myEs.Cc()) {
                        vceCL.MY(eo.es()).IlO(strDmF, bArr);
                    }
                    eo2 = eo;
                    try {
                        vceCL.Bc().submit(new Runnable() { // from class: com.bytedance.sdk.component.Cc.Cc.EV.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (myEs.Bc()) {
                                    vceCL.EO(eo2.es()).IlO(strDmF, bArr);
                                }
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        th = th;
                    }
                } else {
                    String.valueOf(vceIlO);
                    Object objEO = vceIlO.EO();
                    IlO(iMY, vceIlO.tV(), objEO instanceof Throwable ? (Throwable) objEO : null, eo);
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            eo2 = eo;
        }
        IlO(1004, "net request failed!", th, eo2);
    }

    private void IlO(int i, String str, Throwable th, com.bytedance.sdk.component.Cc.EO.EO eo) {
        eo.IlO(new lEW(i, str, th));
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public String IlO() {
        return "net_request";
    }
}
