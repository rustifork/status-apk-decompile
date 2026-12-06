package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.InMobiNative;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.de, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4413de implements Fq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4360bi f6394a;
    public final C4642li b;
    public final Hd c;
    public final Gd d;
    public C4386cf e;

    public C4413de(InMobiNative inMobiNative, Context context, long j) {
        Intrinsics.checkNotNullParameter(inMobiNative, "inMobiNative");
        Intrinsics.checkNotNullParameter(context, "context");
        C4360bi c4360bi = new C4360bi();
        c4360bi.f6357a = j;
        this.f6394a = c4360bi;
        C4385ce c4385ce = new C4385ce(this);
        C4642li c4642li = new C4642li();
        this.b = c4642li;
        Hd hd = new Hd(inMobiNative, c4642li, c4385ce);
        this.c = hd;
        this.d = new Gd(context, c4360bi, hd);
    }

    @Override // com.inmobi.media.Fq
    public final String a(double d) {
        return this.d.a(d);
    }

    @Override // com.inmobi.media.Fq
    public final String a(int i, double d) {
        return this.d.a(i, d);
    }
}
