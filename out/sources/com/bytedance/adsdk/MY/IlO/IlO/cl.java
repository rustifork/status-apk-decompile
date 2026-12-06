package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.PointF;
import com.bytedance.adsdk.MY.IlO.MY.IlO;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class cl implements xF, IlO.InterfaceC0210IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> EO;
    private final com.bytedance.adsdk.MY.DmF IlO;
    private final String MY;
    private com.bytedance.adsdk.MY.EO.MY.bWL tV;

    @Override // com.bytedance.adsdk.MY.IlO.IlO.EO
    public void IlO(List<EO> list, List<EO> list2) {
    }

    public cl(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.hp hpVar) {
        this.IlO = dmF;
        this.MY = hpVar.IlO();
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO = hpVar.MY().IlO();
        this.EO = IlO;
        ilO.IlO(IlO);
        IlO.IlO(this);
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.InterfaceC0210IlO
    public void IlO() {
        this.IlO.invalidateSelf();
    }

    public com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> MY() {
        return this.EO;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    @Override // com.bytedance.adsdk.MY.IlO.IlO.xF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.bytedance.adsdk.MY.EO.MY.bWL IlO(com.bytedance.adsdk.MY.EO.MY.bWL bwl) {
        boolean z;
        List<com.bytedance.adsdk.MY.EO.IlO> list;
        boolean z2;
        List<com.bytedance.adsdk.MY.EO.IlO> listEO = bwl.EO();
        if (listEO.size() > 2) {
            float fFloatValue = this.EO.Bc().floatValue();
            if (fFloatValue != 0.0f) {
                com.bytedance.adsdk.MY.EO.MY.bWL bwlMY = MY(bwl);
                bwlMY.IlO(bwl.IlO().x, bwl.IlO().y);
                List<com.bytedance.adsdk.MY.EO.IlO> listEO2 = bwlMY.EO();
                boolean zMY = bwl.MY();
                int i = 0;
                int i2 = 0;
                while (i < listEO.size()) {
                    com.bytedance.adsdk.MY.EO.IlO ilO = listEO.get(i);
                    com.bytedance.adsdk.MY.EO.IlO ilO2 = listEO.get(IlO(i - 1, listEO.size()));
                    com.bytedance.adsdk.MY.EO.IlO ilO3 = listEO.get(IlO(i - 2, listEO.size()));
                    PointF pointFEO = (i != 0 || zMY) ? ilO2.EO() : bwl.IlO();
                    PointF pointFMY = (i != 0 || zMY) ? ilO2.MY() : pointFEO;
                    PointF pointFIlO = ilO.IlO();
                    PointF pointFEO2 = ilO3.EO();
                    PointF pointFEO3 = ilO.EO();
                    if (bwl.MY() || i != 0) {
                        z = false;
                    } else {
                        z = true;
                        if (i != listEO.size() - 1) {
                        }
                    }
                    if (pointFMY.equals(pointFEO) && pointFIlO.equals(pointFEO) && !z) {
                        float f = pointFEO.x - pointFEO2.x;
                        float f2 = pointFEO.y - pointFEO2.y;
                        float f3 = pointFEO3.x - pointFEO.x;
                        float f4 = pointFEO3.y - pointFEO.y;
                        list = listEO;
                        z2 = zMY;
                        float fHypot = (float) Math.hypot(f, f2);
                        float fHypot2 = (float) Math.hypot(f3, f4);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f5 = pointFEO.x + ((pointFEO2.x - pointFEO.x) * fMin);
                        float f6 = pointFEO.y + ((pointFEO2.y - pointFEO.y) * fMin);
                        float f7 = pointFEO.x + ((pointFEO3.x - pointFEO.x) * fMin2);
                        float f8 = pointFEO.y + ((pointFEO3.y - pointFEO.y) * fMin2);
                        float f9 = f5 - ((f5 - pointFEO.x) * 0.5519f);
                        float f10 = f6 - ((f6 - pointFEO.y) * 0.5519f);
                        float f11 = f7 - ((f7 - pointFEO.x) * 0.5519f);
                        float f12 = f8 - ((f8 - pointFEO.y) * 0.5519f);
                        com.bytedance.adsdk.MY.EO.IlO ilO4 = listEO2.get(IlO(i2 - 1, listEO2.size()));
                        com.bytedance.adsdk.MY.EO.IlO ilO5 = listEO2.get(i2);
                        ilO4.MY(f5, f6);
                        ilO4.EO(f5, f6);
                        if (i == 0) {
                            bwlMY.IlO(f5, f6);
                        }
                        ilO5.IlO(f9, f10);
                        com.bytedance.adsdk.MY.EO.IlO ilO6 = listEO2.get(i2 + 1);
                        ilO5.MY(f11, f12);
                        ilO5.EO(f7, f8);
                        ilO6.IlO(f7, f8);
                        i2 += 2;
                    } else {
                        list = listEO;
                        z2 = zMY;
                        com.bytedance.adsdk.MY.EO.IlO ilO7 = listEO2.get(IlO(i2 - 1, listEO2.size()));
                        com.bytedance.adsdk.MY.EO.IlO ilO8 = listEO2.get(i2);
                        ilO7.MY(ilO2.MY().x, ilO2.MY().y);
                        ilO7.EO(ilO2.EO().x, ilO2.EO().y);
                        ilO8.IlO(ilO.IlO().x, ilO.IlO().y);
                        i2++;
                    }
                    i++;
                    listEO = list;
                    zMY = z2;
                }
                return bwlMY;
            }
        }
        return bwl;
    }

    private com.bytedance.adsdk.MY.EO.MY.bWL MY(com.bytedance.adsdk.MY.EO.MY.bWL bwl) {
        List<com.bytedance.adsdk.MY.EO.IlO> listEO = bwl.EO();
        boolean zMY = bwl.MY();
        int size = listEO.size() - 1;
        int i = 0;
        while (size >= 0) {
            com.bytedance.adsdk.MY.EO.IlO ilO = listEO.get(size);
            com.bytedance.adsdk.MY.EO.IlO ilO2 = listEO.get(IlO(size - 1, listEO.size()));
            PointF pointFEO = (size != 0 || zMY) ? ilO2.EO() : bwl.IlO();
            i = (((size != 0 || zMY) ? ilO2.MY() : pointFEO).equals(pointFEO) && ilO.IlO().equals(pointFEO) && !(!bwl.MY() && size == 0 && size == listEO.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        com.bytedance.adsdk.MY.EO.MY.bWL bwl2 = this.tV;
        if (bwl2 == null || bwl2.EO().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new com.bytedance.adsdk.MY.EO.IlO());
            }
            this.tV = new com.bytedance.adsdk.MY.EO.MY.bWL(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.tV.IlO(zMY);
        return this.tV;
    }

    private static int IlO(int i, int i2) {
        return i - (MY(i, i2) * i2);
    }

    private static int MY(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }
}
