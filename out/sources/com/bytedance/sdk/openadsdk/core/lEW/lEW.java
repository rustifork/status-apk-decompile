package com.bytedance.sdk.openadsdk.core.lEW;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.MY.EO;
import com.bytedance.sdk.openadsdk.core.model.NV;
import com.bytedance.sdk.openadsdk.utils.BS;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class lEW extends com.bytedance.sdk.openadsdk.core.MY.IlO {
    public lEW(Context context, com.bytedance.sdk.openadsdk.core.model.oeT oet, String str, int i) {
        super(context, oet, str, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.MY.MY
    protected com.bytedance.sdk.openadsdk.core.model.NV IlO(float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, long j, long j2, View view, View view2, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        float fMY;
        float fMY2;
        float fMY3;
        float fMY4;
        int i3;
        int i4;
        int i5;
        long j3;
        long j4;
        int i6;
        int iMY;
        int iMY2;
        int[] iArrIlO = BS.IlO(view);
        int i7 = 0;
        if (iArrIlO == null || iArrIlO.length != 2) {
            fMY = f;
            fMY2 = f2;
            fMY3 = f3;
            fMY4 = f4;
            i3 = 0;
            i4 = 0;
        } else {
            i3 = iArrIlO[0];
            i4 = iArrIlO[1];
            if (this.xF == 0) {
                fMY4 = (BS.MY(this.tV, f4) + i4) - 0.5f;
                fMY3 = (BS.MY(this.tV, f3) + i3) - 0.5f;
                fMY = (BS.MY(this.tV, f) + i3) - 0.5f;
                fMY2 = (BS.MY(this.tV, f2) + i4) - 0.5f;
            } else {
                fMY = f;
                fMY2 = f2;
                fMY3 = f3;
                fMY4 = f4;
            }
        }
        int[] iArrIlO2 = new int[2];
        int[] iArrEO = new int[2];
        if (this.Cc != null) {
            j3 = this.Cc.Cc;
            i5 = 1;
            j4 = this.Cc.vCE;
            if (this.xF == 0) {
                i6 = 0;
                iArrIlO2[0] = BS.MY(this.tV, this.Cc.Bc) + i3;
                iArrIlO2[1] = BS.MY(this.tV, this.Cc.lEW) + i4;
                iMY = BS.MY(this.tV, this.Cc.DmF);
                iMY2 = BS.MY(this.tV, this.Cc.NV);
            } else {
                i6 = 0;
                iArrIlO2[0] = this.Cc.Bc;
                iArrIlO2[1] = this.Cc.lEW;
                iMY = this.Cc.DmF;
                iMY2 = this.Cc.NV;
            }
            iArrEO[i6] = iMY;
            iArrEO[1] = iMY2;
            if (iMY == 0 && iMY2 == 0 && view2 != null) {
                iArrIlO2 = BS.IlO(view2);
                iArrEO = BS.EO(view2);
            }
            i7 = i6;
        } else {
            i5 = 1;
            j3 = j;
            j4 = j2;
        }
        this.xF = i7;
        return new NV.IlO().vCE(fMY).Cc(fMY2).tV(fMY3).EO(fMY4).MY(j3).IlO(j4).MY(iArrIlO).IlO(iArrIlO2).EO(BS.EO(view)).tV(iArrEO).tV(this.OOq).Cc(this.wPn).vCE(this.oc).MY(com.bytedance.sdk.openadsdk.core.DmF.MY().IlO() ? i5 : 2).IlO(sparseArray).IlO(str).IlO(f5).EO(i).MY(f6).IlO(i2).IlO(jSONObject).MY(jSONObject2).IlO();
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.model.bWL bwl) {
        this.Cc = bwl;
    }
}
