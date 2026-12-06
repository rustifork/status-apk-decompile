package com.inmobi.media;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class D5 extends CustomTabsServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F5 f5816a;

    public D5(F5 f5) {
        this.f5816a = f5;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName name) {
        Intrinsics.checkNotNullParameter(name, "name");
        F5 f5 = this.f5816a;
        f5.f5861a = null;
        C4798r3 c4798r3 = f5.c;
        if (c4798r3 == null || !c4798r3.m) {
            return;
        }
        c4798r3.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    @Override // androidx.browser.customtabs.CustomTabsServiceConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCustomTabsServiceConnected(ComponentName name, CustomTabsClient client) {
        int iA;
        Yb yb;
        C4758pj c4758pj;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(client, "client");
        F5 f5 = this.f5816a;
        f5.f5861a = client;
        C4798r3 c4798r3 = f5.c;
        if (c4798r3 == null || c4798r3.f6674n || c4798r3.m) {
            return;
        }
        try {
            F5 f52 = c4798r3.e;
            CustomTabsSession customTabsSessionNewSession = f52.d;
            if (customTabsSessionNewSession == null) {
                CustomTabsClient customTabsClient = f52.f5861a;
                customTabsSessionNewSession = customTabsClient != null ? customTabsClient.newSession(new E5(f52)) : null;
                f52.d = customTabsSessionNewSession;
            }
            if (customTabsSessionNewSession != null) {
                Bundle bundle = Bundle.EMPTY;
                if (customTabsSessionNewSession.isEngagementSignalsApiAvailable(bundle)) {
                    customTabsSessionNewSession.setEngagementSignalsCallback(c4798r3.a(), bundle);
                }
            }
        } catch (Throwable unused) {
        }
        try {
            try {
                Uri uri = Uri.parse(c4798r3.f6673a);
                Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(this)");
                c4798r3.a(uri);
                c4798r3.m = true;
            } catch (Exception unused2) {
                iA = 9;
                yb = c4798r3.c;
                if (yb != null) {
                    yb.f = "EX_NATIVE";
                }
                if (iA != 0 || iA == 1) {
                    c4758pj = (C4758pj) c4798r3.k.get();
                    if (c4758pj != null) {
                        AbstractC4514h3.a(c4758pj, Mb.f, c4798r3.c);
                    }
                } else {
                    C4758pj c4758pj2 = (C4758pj) c4798r3.k.get();
                    if (c4758pj2 != null) {
                        Mb landingPageFunnelState = Mb.g;
                        Yb yb2 = c4798r3.c;
                        Integer numValueOf = Integer.valueOf(iA);
                        Intrinsics.checkNotNullParameter(landingPageFunnelState, "landingPageFunnelState");
                        c4758pj2.f6640a.getLandingPageHandler().a(landingPageFunnelState, yb2, numValueOf);
                    }
                }
                c4798r3.b();
            }
        } catch (Throwable unused3) {
            Context contextC = c4798r3.c();
            String str = c4798r3.f6673a;
            Object obj = c4798r3.l.get();
            Intrinsics.checkNotNull(obj);
            iA = Y3.a(contextC, str, (Ji) obj, c4798r3.d);
            yb = c4798r3.c;
            if (yb != null) {
            }
            if (iA != 0) {
                c4758pj = (C4758pj) c4798r3.k.get();
                if (c4758pj != null) {
                }
            }
            c4798r3.b();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        F5 f5 = this.f5816a;
        f5.f5861a = null;
        C4798r3 c4798r3 = f5.c;
        if (c4798r3 != null) {
            Yb yb = c4798r3.c;
            if (yb != null) {
                yb.f = "IN_NATIVE";
            }
            C4758pj c4758pj = (C4758pj) c4798r3.k.get();
            if (c4758pj != null) {
                Mb landingPageFunnelState = Mb.g;
                Yb yb2 = c4798r3.c;
                Intrinsics.checkNotNullParameter(landingPageFunnelState, "landingPageFunnelState");
                c4758pj.f6640a.getLandingPageHandler().a(landingPageFunnelState, yb2, (Integer) 8009);
            }
            c4798r3.b();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        Intrinsics.checkNotNullParameter(name, "name");
        F5 f5 = this.f5816a;
        f5.f5861a = null;
        C4798r3 c4798r3 = f5.c;
        if (c4798r3 == null || !c4798r3.m) {
            return;
        }
        c4798r3.b();
    }
}
