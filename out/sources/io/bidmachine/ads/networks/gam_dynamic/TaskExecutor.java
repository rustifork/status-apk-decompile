package io.bidmachine.ads.networks.gam_dynamic;

/* JADX INFO: loaded from: classes4.dex */
public interface TaskExecutor {
    boolean execute(Runnable task);

    boolean execute(Runnable task, long delayMs);
}
