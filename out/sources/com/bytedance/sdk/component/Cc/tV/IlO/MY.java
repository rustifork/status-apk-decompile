package com.bytedance.sdk.component.Cc.tV.IlO;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private static final TimeUnit IlO = TimeUnit.SECONDS;

    public static ExecutorService IlO() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 2, 30L, IlO, new LinkedBlockingQueue(), new IlO("default"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
