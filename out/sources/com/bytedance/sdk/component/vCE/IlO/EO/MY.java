package com.bytedance.sdk.component.vCE.IlO.EO;

import com.bytedance.sdk.component.vCE.IlO.Cc;
import com.bytedance.sdk.component.vCE.IlO.lEW;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public static void IlO(AtomicLong atomicLong, int i) {
        Cc ccZPa = lEW.Bc().zPa();
        if (ccZPa == null || !ccZPa.Bc() || atomicLong == null) {
            return;
        }
        atomicLong.getAndAdd(i);
    }
}
