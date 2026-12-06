package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i;
import java.io.IOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class o {
    public static final i.a.AbstractC1558a a(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return e instanceof UnknownHostException ? i.a.AbstractC1558a.q.c : e instanceof SocketException ? i.a.AbstractC1558a.C1560i.c : e instanceof SSLHandshakeException ? i.a.AbstractC1558a.j.c : e instanceof IOException ? i.a.AbstractC1558a.f.c : e instanceof SecurityException ? i.a.AbstractC1558a.g.c : e instanceof p ? i.a.AbstractC1558a.m.c : e instanceof NumberFormatException ? i.a.AbstractC1558a.l.c : i.a.AbstractC1558a.r.c;
    }
}
