package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.broadcast.NetWorkChangeReceiver;
import com.reactnativecommunity.netinfo.BroadcastReceiverConnectivityReceiver;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetAddressManager.java */
/* JADX INFO: loaded from: classes13.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f7551a;
    private com.mbridge.msdk.setting.k b;
    private long c;
    private final BroadcastReceiver d;
    IntentFilter e;

    /* JADX INFO: compiled from: NetAddressManager.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g0 f7552a = new g0();
    }

    public static g0 a() {
        return b.f7552a;
    }

    public String b() {
        try {
            if (this.f7551a == null) {
                this.f7551a = new JSONObject();
            }
            if (this.f7551a.length() < 2) {
                try {
                    this.f7551a.put("KEY_INFO", (String) d.a(com.mbridge.msdk.foundation.controller.c.n().d(), "KEY_INFO", ""));
                } catch (Exception e) {
                    q0.b("NetAddressManager", e.getMessage());
                }
                try {
                    this.f7551a.put("KEY_TIME", ((Long) d.a(com.mbridge.msdk.foundation.controller.c.n().d(), "KEY_TIME", 0L)).longValue());
                } catch (Exception e2) {
                    q0.b("NetAddressManager", e2.getMessage());
                }
            }
            String strOptString = this.f7551a.optString("KEY_INFO");
            if (TextUtils.isEmpty(strOptString)) {
                return "";
            }
            com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.i.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
            return System.currentTimeMillis() - this.f7551a.optLong("KEY_TIME") > (gVarD != null ? gVarD.T() : 3600L) * 1000 ? "" : strOptString;
        } catch (Exception e3) {
            q0.b("NetAddressManager", e3.getMessage());
            return "";
        }
    }

    public void c() {
        Context contextD;
        try {
            if (com.mbridge.msdk.setting.i.b().d(com.mbridge.msdk.foundation.controller.c.n().b()).U() != 1 || (contextD = com.mbridge.msdk.foundation.controller.c.n().d()) == null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            this.e = intentFilter;
            intentFilter.addAction(BroadcastReceiverConnectivityReceiver.CONNECTIVITY_ACTION);
            contextD.registerReceiver(this.d, this.e);
        } catch (Exception e) {
            q0.b("NetAddressManager", e.getMessage());
        }
    }

    public void d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.c > 3000) {
            if (this.b == null) {
                this.b = new com.mbridge.msdk.setting.k();
            }
            this.b.c(com.mbridge.msdk.foundation.controller.c.n().d(), com.mbridge.msdk.foundation.controller.c.n().b(), com.mbridge.msdk.foundation.controller.c.n().c());
            this.c = jCurrentTimeMillis;
        }
    }

    public void e() {
        Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
        if (contextD != null) {
            try {
                contextD.unregisterReceiver(this.d);
            } catch (Exception e) {
                q0.b("NetAddressManager", e.getMessage());
            }
        }
    }

    private g0() {
        this.f7551a = new JSONObject();
        this.d = new NetWorkChangeReceiver();
        IntentFilter intentFilter = new IntentFilter();
        this.e = intentFilter;
        intentFilter.addAction(BroadcastReceiverConnectivityReceiver.CONNECTIVITY_ACTION);
    }

    public void a(String str) {
        if (this.f7551a == null) {
            this.f7551a = new JSONObject();
        }
        try {
            if (!this.f7551a.optString("KEY_INFO", "").equals(str)) {
                this.f7551a.put("KEY_INFO", str);
                d.b(com.mbridge.msdk.foundation.controller.c.n().d(), "KEY_INFO", str);
            }
        } catch (Exception e) {
            q0.b("NetAddressManager", e.getMessage());
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f7551a.put("KEY_TIME", jCurrentTimeMillis);
            d.b(com.mbridge.msdk.foundation.controller.c.n().d(), "KEY_TIME", Long.valueOf(jCurrentTimeMillis));
        } catch (Exception e2) {
            q0.b("NetAddressManager", e2.getMessage());
        }
    }
}
