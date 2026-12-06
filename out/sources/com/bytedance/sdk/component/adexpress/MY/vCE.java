package com.bytedance.sdk.component.adexpress.MY;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.MY.NV;

/* JADX INFO: loaded from: classes9.dex */
public class vCE implements NV {
    private hp EO;
    private Context IlO;
    private IlO MY;

    @Override // com.bytedance.sdk.component.adexpress.MY.NV
    public void IlO() {
    }

    public vCE(Context context, hp hpVar, IlO ilO) {
        this.IlO = context;
        this.MY = ilO;
        this.EO = hpVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.MY.NV
    public boolean IlO(final NV.IlO ilO) {
        this.EO.Cc().vCE();
        this.MY.IlO(new Bc() { // from class: com.bytedance.sdk.component.adexpress.MY.vCE.1
            @Override // com.bytedance.sdk.component.adexpress.MY.Bc
            public void IlO(View view, bWL bwl) {
                if (ilO.EO()) {
                    return;
                }
                ea eaVarMY = ilO.MY();
                if (eaVarMY != null) {
                    eaVarMY.IlO(vCE.this.MY, bwl);
                }
                ilO.IlO(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.MY.Bc
            public void IlO(int i, String str) {
                ea eaVarMY = ilO.MY();
                if (eaVarMY != null) {
                    eaVarMY.a_(i);
                }
            }
        });
        return true;
    }

    public void IlO(EO eo) {
        this.MY.IlO(eo);
    }
}
