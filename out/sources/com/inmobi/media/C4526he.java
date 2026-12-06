package com.inmobi.media;

import android.content.ComponentName;
import android.content.Intent;
import io.ktor.sse.ServerSentEventKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.he, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4526he implements Lb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4581je f6469a;

    public C4526he(C4581je c4581je) {
        this.f6469a = c4581je;
    }

    @Override // com.inmobi.media.Lb
    public final void a(String trackerName, Map macros) {
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(macros, "macros");
    }

    @Override // com.inmobi.media.Lb
    public final void b(String str, String str2, String str3) {
    }

    @Override // com.inmobi.media.Lb
    public final void a() {
        Y9 y9 = this.f6469a.f6510a.g;
        if (y9 != null) {
            ((Z9) y9).a("PublisherViewClickHandler", "User left application");
        }
        AbstractC4510h abstractC4510h = (AbstractC4510h) this.f6469a.f6510a.f;
        abstractC4510h.getClass();
        Ok ok = ((Ad) abstractC4510h).c;
        Tj tj = ok instanceof Tj ? (Tj) ok : null;
        if (tj != null) {
            Y9 y9L = tj.l();
            if (y9L != null) {
                ((Z9) y9L).a("AUM-RenderedState", "onUserLeftApplication");
            }
            AbstractC4772q5.a(tj.k(), new Sj(tj, null));
        }
    }

    @Override // com.inmobi.media.Lb
    public final void a(String str, String message, String str2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Y9 y9 = this.f6469a.f6510a.g;
        if (y9 != null) {
            ((Z9) y9).b("PublisherViewClickHandler", "Landing page error: " + message + ServerSentEventKt.SPACE + str2);
        }
    }

    @Override // com.inmobi.media.Lb
    public final void a(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Y9 y9 = this.f6469a.f6510a.g;
        if (y9 != null) {
            ComponentName component = intent.getComponent();
            ((Z9) y9).a("PublisherViewClickHandler", "Starting activity: " + (component != null ? component.getClassName() : null));
        }
        this.f6469a.a(intent);
    }
}
