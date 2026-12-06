package com.bytedance.sdk.component.Cc.tV.EO;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.Cc.NV;
import com.bytedance.sdk.component.Cc.ea;
import com.bytedance.sdk.component.Cc.es;
import com.bytedance.sdk.component.Cc.hp;
import com.bytedance.sdk.component.Cc.tV.EO.EO;
import com.bytedance.sdk.component.utils.zPa;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements ea {
    private volatile vCE IlO;

    private MY() {
    }

    public static ea IlO(Context context, hp hpVar) {
        MY my = new MY();
        my.MY(context, hpVar);
        return my;
    }

    private void MY(Context context, hp hpVar) {
        if (this.IlO != null) {
            Log.w("ImageLoader", "already init!");
        }
        if (hpVar == null) {
            hpVar = Cc.IlO(context);
        }
        this.IlO = new vCE(context, hpVar);
    }

    @Override // com.bytedance.sdk.component.Cc.ea
    public NV IlO(String str) {
        return new EO.MY(this.IlO).EO(str);
    }

    @Override // com.bytedance.sdk.component.Cc.ea
    public InputStream IlO(String str, String str2) {
        byte[] bArrIlO;
        if (this.IlO != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = zPa.IlO(str);
            }
            es esVarMY = this.IlO.MY();
            if (esVarMY != null && (bArrIlO = esVarMY.IlO(str2)) != null) {
                return new ByteArrayInputStream(bArrIlO);
            }
            Collection<com.bytedance.sdk.component.Cc.EO> collectionEO = this.IlO.EO();
            if (collectionEO != null) {
                Iterator<com.bytedance.sdk.component.Cc.EO> it = collectionEO.iterator();
                while (it.hasNext()) {
                    InputStream inputStreamIlO = it.next().IlO(str2);
                    if (inputStreamIlO != null) {
                        return inputStreamIlO;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.Cc.ea
    public boolean IlO(String str, String str2, String str3) {
        if (this.IlO == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = zPa.IlO(str);
        }
        com.bytedance.sdk.component.Cc.EO eoIlO = this.IlO.IlO(str3);
        if (eoIlO != null) {
            return eoIlO.MY(str2);
        }
        return false;
    }
}
