package com.bytedance.sdk.component.adexpress.tV;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    public static void IlO(com.bytedance.sdk.component.lEW.lEW lew, int i) {
        if (lew == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.IlO.IlO.EO EO = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO();
        ExecutorService executorServiceBWL = EO != null ? EO.bWL() : null;
        if (executorServiceBWL != null) {
            lew.setPriority(i);
            executorServiceBWL.execute(lew);
        } else {
            com.bytedance.sdk.component.lEW.vCE.IlO(lew, i);
        }
    }

    public static void MY(com.bytedance.sdk.component.lEW.lEW lew, int i) {
        if (lew == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.IlO.IlO.EO EO = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO();
        ExecutorService executorServiceHp = EO != null ? EO.hp() : null;
        if (executorServiceHp != null) {
            lew.setPriority(i);
            executorServiceHp.execute(lew);
        } else {
            com.bytedance.sdk.component.lEW.vCE.IlO(lew);
        }
    }

    public static ScheduledFuture IlO(Runnable runnable, long j, TimeUnit timeUnit) {
        return com.bytedance.sdk.component.lEW.vCE.vCE().schedule(runnable, j, timeUnit);
    }
}
