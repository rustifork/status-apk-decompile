package com.bykv.vk.openvk.IlO.IlO.MY.MY;

import android.os.Looper;

/* JADX INFO: loaded from: classes9.dex */
public final class IlO {
    public static boolean IlO() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }
}
