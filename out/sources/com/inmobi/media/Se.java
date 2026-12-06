package com.inmobi.media;

import android.content.Context;
import android.media.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Se implements InterfaceC4901ul {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Te f6164a;

    public Se(Te te) {
        this.f6164a = te;
    }

    @Override // com.inmobi.media.InterfaceC4901ul
    public final void a() {
        Te te = this.f6164a;
        Kh kh = te.g;
        if (kh == Kh.e || kh == Kh.c) {
            Context context = te.i.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (AbstractC4480fp.a(context, te.b.f6420a)) {
                C4357bf c4357bf = te.k;
                AbstractC4772q5.a(c4357bf.b, new Ze(c4357bf, null));
                te.l.b();
                MediaPlayer mediaPlayer = te.j;
                Intrinsics.checkNotNullParameter(mediaPlayer, "<this>");
                try {
                    mediaPlayer.start();
                } catch (IllegalStateException unused) {
                }
                AbstractC4772q5.a(te.h, te.f6185a, new C4932vp(te.j.getCurrentPosition()));
                te.g = Kh.d;
            }
        }
    }

    @Override // com.inmobi.media.InterfaceC4901ul
    public final void b() {
        Te te = this.f6164a;
        if (te.g != Kh.d) {
            return;
        }
        MediaPlayer mediaPlayer = te.j;
        Intrinsics.checkNotNullParameter(mediaPlayer, "<this>");
        try {
            mediaPlayer.pause();
        } catch (IllegalStateException unused) {
        }
        te.l.c();
        C4357bf c4357bf = te.k;
        AbstractC4772q5.a(c4357bf.b, new Ye(c4357bf, null));
        AbstractC4772q5.a(te.h, te.f6185a, new C4396cp(te.j.getCurrentPosition()));
        te.g = Kh.e;
    }

    @Override // com.inmobi.media.InterfaceC4901ul
    public final void c() {
        Te te = this.f6164a;
        if (te.g != Kh.f) {
            return;
        }
        MediaPlayer mediaPlayer = te.j;
        Intrinsics.checkNotNullParameter(mediaPlayer, "<this>");
        try {
            mediaPlayer.seekTo(0);
        } catch (IllegalStateException unused) {
        }
    }
}
