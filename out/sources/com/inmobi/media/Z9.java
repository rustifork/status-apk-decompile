package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Z9 implements Y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4445ej f6308a;
    public final Zl b;

    public Z9(Context context, double d, Ac logLevel, boolean z, int i, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        this.b = new Zl();
        if (z) {
            return;
        }
        C4445ej c4445ej = new C4445ej(context, d, logLevel, j, i);
        this.f6308a = c4445ej;
        CopyOnWriteArrayList copyOnWriteArrayList = Mc.f6028a;
        Intrinsics.checkNotNull(c4445ej);
        Lc.b(c4445ej);
    }

    public final void a(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C4445ej c4445ej = this.f6308a;
        if (c4445ej != null) {
            c4445ej.a(Ac.b, tag, message);
        }
        if (this.b != null) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public final void b(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C4445ej c4445ej = this.f6308a;
        if (c4445ej != null) {
            c4445ej.a(Ac.c, tag, message);
        }
        if (this.b != null) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public final void c(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C4445ej c4445ej = this.f6308a;
        if (c4445ej != null) {
            c4445ej.a(Ac.f5764a, tag, message);
        }
        if (this.b != null) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public final void d(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        C4445ej c4445ej = this.f6308a;
        if (c4445ej != null) {
            c4445ej.a(Ac.d, tag, message);
        }
        if (this.b != null) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter("STATE_CHANGE: " + message, "message");
        }
    }

    public final void a(String tag, String message, Exception error) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(error, "error");
        C4445ej c4445ej = this.f6308a;
        if (c4445ej != null) {
            c4445ej.a(Ac.c, tag, message + "\nError: " + ExceptionsKt.stackTraceToString(error));
        }
        if (this.b != null) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(error, "error");
        }
    }

    public final void a(boolean z) {
        String str = "forceSend " + z;
        C4445ej c4445ej = this.f6308a;
        if (c4445ej != null) {
            c4445ej.b(z);
        }
        if (z) {
            return;
        }
        C4445ej c4445ej2 = this.f6308a;
        if (c4445ej2 == null || !c4445ej2.f.a()) {
            CopyOnWriteArrayList copyOnWriteArrayList = Mc.f6028a;
            Lc.a(this.f6308a);
            this.f6308a = null;
        }
    }

    public final void a() {
        C4445ej c4445ej = this.f6308a;
        if (c4445ej != null) {
            c4445ej.b();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = Mc.f6028a;
        Lc.a(this.f6308a);
    }
}
