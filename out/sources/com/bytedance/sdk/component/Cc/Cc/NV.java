package com.bytedance.sdk.component.Cc.Cc;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.Cc.cl;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class NV extends IlO {
    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        Bitmap bitmapMY;
        int iRp = eo.rp();
        if (iRp != 2 && iRp != 1) {
            bitmapMY = null;
        } else if (eo.xF() || eo.es().DmF()) {
            bitmapMY = MY(eo);
        } else {
            bitmapMY = EO(eo);
        }
        if (bitmapMY == null) {
            eo.IlO(new rp());
        } else {
            eo.IlO(new hp(bitmapMY, null, false));
        }
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public String IlO() {
        return "memory_cache";
    }

    private Bitmap MY(com.bytedance.sdk.component.Cc.EO.EO eo) {
        Collection<cl> collectionIlO = eo.cL().IlO();
        Bitmap bitmapIlO = null;
        if (collectionIlO == null) {
            return null;
        }
        Iterator<cl> it = collectionIlO.iterator();
        while (it.hasNext() && (bitmapIlO = it.next().IlO(eo.NV())) == null) {
        }
        return bitmapIlO;
    }

    private Bitmap EO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        return eo.cL().IlO(eo.es()).IlO(eo.NV());
    }
}
