package com.bytedance.sdk.component.Bc;

import android.os.Bundle;
import androidx.collection.SieveCacheKt;
import com.bytedance.sdk.component.Bc.EO.EO;
import com.bytedance.sdk.component.Bc.MY.tV;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.IlO.IlO.Cc;
import com.bytedance.sdk.component.MY.IlO.lEW;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static Cc IlO;
    private EV MY;

    private IlO(C0226IlO c0226IlO) {
        EV.IlO ilOMY = new EV.IlO().IlO(c0226IlO.IlO, TimeUnit.MILLISECONDS).EO(c0226IlO.EO, TimeUnit.MILLISECONDS).MY(c0226IlO.MY, TimeUnit.MILLISECONDS);
        if (c0226IlO.tV != null && c0226IlO.tV.size() > 0) {
            Iterator<lEW> it = c0226IlO.tV.iterator();
            while (it.hasNext()) {
                ilOMY.IlO(it.next());
            }
        }
        if (c0226IlO.vCE != null) {
            Bundle unused = c0226IlO.vCE;
        }
        Set unused2 = c0226IlO.Cc;
        this.MY = ilOMY.IlO();
    }

    public static void IlO() {
        EO.IlO(EO.IlO.DEBUG);
    }

    public tV MY() {
        return new tV(this.MY);
    }

    public com.bytedance.sdk.component.Bc.MY.MY EO() {
        return new com.bytedance.sdk.component.Bc.MY.MY(this.MY);
    }

    public com.bytedance.sdk.component.Bc.MY.IlO tV() {
        return new com.bytedance.sdk.component.Bc.MY.IlO(this.MY);
    }

    public static boolean Cc() {
        Cc cc = IlO;
        if (cc == null) {
            return false;
        }
        return cc.IlO();
    }

    public static void IlO(Cc cc) {
        IlO = cc;
    }

    public EV vCE() {
        return this.MY;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Bc.IlO$IlO, reason: collision with other inner class name */
    public static final class C0226IlO {
        private Set<String> Cc;
        private Bundle vCE;
        final List<lEW> tV = new ArrayList();
        int IlO = 10000;
        int MY = 10000;
        int EO = 10000;

        public C0226IlO IlO(boolean z) {
            return this;
        }

        public C0226IlO IlO(long j, TimeUnit timeUnit) {
            this.IlO = IlO("timeout", j, timeUnit);
            return this;
        }

        public C0226IlO MY(long j, TimeUnit timeUnit) {
            this.MY = IlO("timeout", j, timeUnit);
            return this;
        }

        public C0226IlO EO(long j, TimeUnit timeUnit) {
            this.EO = IlO("timeout", j, timeUnit);
            return this;
        }

        public C0226IlO IlO(lEW lew) {
            this.tV.add(lew);
            return this;
        }

        private static int IlO(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            long millis = timeUnit.toMillis(j);
            if (millis > SieveCacheKt.NodeLinkMask) {
                throw new IllegalArgumentException(str + " too large.");
            }
            if (millis != 0 || j <= 0) {
                return (int) millis;
            }
            throw new IllegalArgumentException(str + " too small.");
        }

        public IlO IlO() {
            return new IlO(this);
        }
    }
}
