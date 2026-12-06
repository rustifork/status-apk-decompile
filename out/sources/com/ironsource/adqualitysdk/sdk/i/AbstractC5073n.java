package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC5073n {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final ScheduledExecutorService f498;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final Handler f499;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final Handler f500 = new Handler(Looper.getMainLooper());

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    static {
        Handler handler;
        HandlerThread handlerThread;
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            try {
                handlerThread = new HandlerThread(StringFog.decrypt("uNmPbGCaN/aN/w==\n", "7JvNKzTyRZM=\n"));
            } catch (Throwable unused) {
                handlerThread = null;
            }
            try {
                handlerThread.start();
                handler = new Handler(handlerThread.getLooper());
                break;
            } catch (Throwable unused2) {
                if (handlerThread != null) {
                    try {
                        handlerThread.quitSafely();
                    } catch (Throwable unused3) {
                        AbstractC0522.m10912(StringFog.decrypt("mMoHpFJzf12g/RKa\n", "2a5W0TMfFik=\n"), StringFog.decrypt("uFIH9C5W1dyREw3qLlOBzd5RD/sgVYfHi10KuCNTm8ySVhw=\n", "/jNumEsy9ag=\n"), true);
                        handler = null;
                        f499 = handler;
                        f498 = handler == null ? Executors.newSingleThreadScheduledExecutor() : null;
                    }
                }
                AbstractC0522.m10912(StringFog.decrypt("14WcnQTaEtbvsomj\n", "luHN6GW2e6I=\n"), StringFog.decrypt("6VGiGM0iPKTAEKgGzSdotY9SqhfDIW6/2l6vVMAncrTDVblYiDR5pN1JohrPaDL+\n", "rzDLdKhGHNA=\n"), true);
                i++;
            }
            i++;
        }
        f499 = handler;
        f498 = handler == null ? Executors.newSingleThreadScheduledExecutor() : null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m10815(AbstractRunnableC1109 abstractRunnableC1109) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            abstractRunnableC1109.run();
        } else {
            m10817(abstractRunnableC1109);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m10816(AbstractRunnableC1109 abstractRunnableC1109) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m10819(abstractRunnableC1109);
        } else {
            abstractRunnableC1109.run();
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m10818(AbstractRunnableC1109 abstractRunnableC1109, long j) {
        try {
            f500.postDelayed(abstractRunnableC1109, j);
        } catch (Throwable unused) {
            AbstractC0522.m10912(StringFog.decrypt("YdlLomTgbKZZ7l6c\n", "IL0a1wWMBdI=\n"), StringFog.decrypt("G8Kg1Lvy9lEyg7nXreL2QTjPqMG78vZKM4Ok2bf49lE10azZug==\n", "XaPJuN6W1iU=\n"), false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m10820(AbstractRunnableC1109 abstractRunnableC1109, long j) {
        try {
            Handler handler = f499;
            if (handler != null) {
                handler.postDelayed(abstractRunnableC1109, j);
                return;
            }
            ScheduledExecutorService scheduledExecutorService = f498;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.schedule(abstractRunnableC1109, j, TimeUnit.MILLISECONDS);
            } else {
                AbstractC0522.m10912(StringFog.decrypt("NAIUrcK7wnoMNQGT\n", "dWZF2KPXqw4=\n"), StringFog.decrypt("vnwRmyy2yZGCfESXKfXKl553XZw/9c2E0HVQlSG3w5WbM1SBKLbXgp9hEZg7tMuakXFdnA==\n", "8BMx+U3VovY=\n"), false);
            }
        } catch (Throwable unused) {
            AbstractC0522.m10912(StringFog.decrypt("IyWS04Bi1VYbEoft\n", "YkHDpuEOvCI=\n"), StringFog.decrypt("NEWi4mldI5gdBLvhf00jiBdIqvdpXSODHASp729SZJ4dUaXqLFFighZIrvw=\n", "ciTLjgw5A+w=\n"), false);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m10817(AbstractRunnableC1109 abstractRunnableC1109) {
        try {
            f500.post(abstractRunnableC1109);
        } catch (Throwable unused) {
            AbstractC0522.m10912(StringFog.decrypt("EinTTB5P2lsqHsZy\n", "U02COX8jsy8=\n"), StringFog.decrypt("AhzsKyRhe3IrXfUoMnF7aSpd6CYoa3tyLA/gJiU=\n", "RH2FR0EFWwY=\n"), false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m10819(AbstractRunnableC1109 abstractRunnableC1109) {
        try {
            Handler handler = f499;
            if (handler != null) {
                handler.post(abstractRunnableC1109);
                return;
            }
            ScheduledExecutorService scheduledExecutorService = f498;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.execute(abstractRunnableC1109);
            } else {
                AbstractC0522.m10912(StringFog.decrypt("QxsOj/EVCat7LBux\n", "An9f+pB5YN8=\n"), StringFog.decrypt("wRcsH6nKyBv9F3kTrInLHeEcYBi6icwOrx5tEaTLwh/kWGkFrcrWCOAKLBy+yMoQ7hpgGA==\n", "j3gMfcipo3w=\n"), false);
            }
        } catch (Throwable unused) {
            AbstractC0522.m10912(StringFog.decrypt("yAGw51wwFsnwNqXZ\n", "iWXhkj1cf70=\n"), StringFog.decrypt("V2aUCyieJEF+J40IPo4kWn8nnwYukWNHfnKTA22SZVt1a5gV\n", "EQf9Z036BDU=\n"), false);
        }
    }
}
