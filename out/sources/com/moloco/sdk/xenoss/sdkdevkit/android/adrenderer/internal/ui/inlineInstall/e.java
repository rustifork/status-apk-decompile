package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall;

import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class e implements k {
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f9386a;
    public final r b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final MetricsRecorder i;

    public e(g inlineInstallSheetLauncher, r fallbackHandler, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(inlineInstallSheetLauncher, "inlineInstallSheetLauncher");
        Intrinsics.checkNotNullParameter(fallbackHandler, "fallbackHandler");
        this.f9386a = inlineInstallSheetLauncher;
        this.b = fallbackHandler;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = str;
        this.h = str2;
        this.i = metricsRecorder;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.k
    public void a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.c) {
            this.f9386a.b(url, this.b);
        } else {
            this.b.a(url);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.k
    public void b(String str) {
        if (this.d && !this.f) {
            this.f9386a.a(str, this.b);
            return;
        }
        if (this.f) {
            String str2 = this.g;
            if (str2 != null) {
                str = str2;
            }
            if (str != null) {
                this.b.a(str);
                MetricsRecorder metricsRecorder = this.i;
                if (metricsRecorder != null) {
                    metricsRecorder.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.R.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), "auto_fullsheet_shown_complete"));
                }
                String str3 = this.h;
                if (str3 != null) {
                    a.i.f9082a.c().a(str3);
                }
            }
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.k
    public void c(String str) {
        if (this.e && !this.f) {
            this.f9386a.a(str, this.b);
            return;
        }
        if (this.f) {
            String str2 = this.g;
            if (str2 != null) {
                str = str2;
            }
            if (str != null) {
                this.b.a(str);
                MetricsRecorder metricsRecorder = this.i;
                if (metricsRecorder != null) {
                    metricsRecorder.recordCountEvent(new CountEvent(com.moloco.sdk.internal.client_metrics_data.b.R.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.d.c(), "auto_fullsheet_shown_skip"));
                }
                String str3 = this.h;
                if (str3 != null) {
                    a.i.f9082a.c().a(str3);
                }
            }
        }
    }
}
