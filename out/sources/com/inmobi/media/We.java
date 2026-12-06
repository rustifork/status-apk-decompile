package com.inmobi.media;

import android.media.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class We implements InterfaceC4542i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4357bf f6249a;

    public We(C4357bf c4357bf) {
        this.f6249a = c4357bf;
    }

    @Override // com.inmobi.media.InterfaceC4542i2
    public final void a() {
        this.f6249a.a();
    }

    @Override // com.inmobi.media.InterfaceC4542i2
    public final void b() {
        C4357bf c4357bf = this.f6249a;
        MediaPlayer mediaPlayer = c4357bf.c;
        Intrinsics.checkNotNullParameter(mediaPlayer, "<this>");
        try {
            mediaPlayer.setVolume(1.0f, 1.0f);
        } catch (IllegalStateException unused) {
        }
        c4357bf.a(c4357bf.k, c4357bf.j);
        AbstractC4772q5.a(c4357bf.e, c4357bf.b, new C4626l2(1.0f, false));
        c4357bf.i = false;
    }
}
