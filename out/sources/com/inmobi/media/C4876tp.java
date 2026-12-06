package com.inmobi.media;

import android.media.MediaPlayer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: com.inmobi.media.tp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4876tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaPlayer f6738a;
    public final CoroutineScope b;
    public final long c;
    public final MutableSharedFlow d;
    public final AtomicBoolean e;
    public Job f;
    public int g;

    public C4876tp(MediaPlayer mediaPlayer, CoroutineScope coroutineScope, long j, MutableSharedFlow progressEvents) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(progressEvents, "progressEvents");
        this.f6738a = mediaPlayer;
        this.b = coroutineScope;
        this.c = j;
        this.d = progressEvents;
        this.e = new AtomicBoolean(false);
        this.g = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C4876tp c4876tp, ContinuationImpl continuationImpl) {
        C4820rp c4820rp;
        boolean zIsPlaying;
        int currentPosition;
        Object objEmit;
        int i;
        Object objEmit2;
        int i2;
        Object objEmit3;
        c4876tp.getClass();
        if (continuationImpl instanceof C4820rp) {
            c4820rp = (C4820rp) continuationImpl;
            int i3 = c4820rp.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4820rp.e = i3 - Integer.MIN_VALUE;
            } else {
                c4820rp = new C4820rp(c4876tp, continuationImpl);
            }
        }
        Object obj = c4820rp.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c4820rp.e;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            MediaPlayer mediaPlayer = c4876tp.f6738a;
            Intrinsics.checkNotNullParameter(mediaPlayer, "<this>");
            try {
                zIsPlaying = mediaPlayer.isPlaying();
            } catch (IllegalStateException unused) {
                zIsPlaying = false;
            }
            if (zIsPlaying) {
                currentPosition = c4876tp.f6738a.getCurrentPosition();
                int duration = c4876tp.f6738a.getDuration();
                if (duration == -1) {
                    return Unit.INSTANCE;
                }
                int i5 = duration > 0 ? (currentPosition * 100) / duration : 0;
                if (c4876tp.g == 4 && i5 < 25) {
                    c4876tp.g = -1;
                }
                c4820rp.f6694a = currentPosition;
                c4820rp.b = i5;
                c4820rp.e = 1;
                if (c4876tp.g >= 0) {
                    objEmit = Unit.INSTANCE;
                } else {
                    c4876tp.g = 0;
                    objEmit = c4876tp.d.emit(new C5013yp("VideoProgressTracker", duration), c4820rp);
                    if (objEmit != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objEmit = Unit.INSTANCE;
                    }
                }
                if (objEmit == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = i5;
                c4820rp.f6694a = currentPosition;
                c4820rp.b = i;
                c4820rp.e = 2;
                if (!c4876tp.a(i, 25, 1)) {
                }
                if (objEmit2 != coroutine_suspended) {
                }
            }
            return Unit.INSTANCE;
        }
        if (i4 == 1) {
            i = c4820rp.b;
            int i6 = c4820rp.f6694a;
            ResultKt.throwOnFailure(obj);
            currentPosition = i6;
            c4820rp.f6694a = currentPosition;
            c4820rp.b = i;
            c4820rp.e = 2;
            if (!c4876tp.a(i, 25, 1)) {
                c4876tp.g = 1;
                objEmit2 = c4876tp.d.emit(Ko.f5993a, c4820rp);
                if (objEmit2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objEmit2 = Unit.INSTANCE;
                }
            } else if (c4876tp.a(i, 50, 2)) {
                c4876tp.g = 2;
                objEmit2 = c4876tp.d.emit(C4959wp.f6804a, c4820rp);
                if (objEmit2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objEmit2 = Unit.INSTANCE;
                }
            } else if (c4876tp.a(i, 75, 3)) {
                c4876tp.g = 3;
                objEmit2 = c4876tp.d.emit(Fp.f5879a, c4820rp);
                if (objEmit2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objEmit2 = Unit.INSTANCE;
                }
            } else {
                objEmit2 = Unit.INSTANCE;
            }
            if (objEmit2 != coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = currentPosition;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            i = c4820rp.b;
            i2 = c4820rp.f6694a;
            ResultKt.throwOnFailure(obj);
        }
        c4820rp.e = 3;
        if (c4876tp.g == 4 || (objEmit3 = c4876tp.d.emit(new C4651lp(i2, i), c4820rp)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objEmit3 = Unit.INSTANCE;
        }
        if (objEmit3 == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final void b() {
        if (this.e.getAndSet(true)) {
            return;
        }
        this.f = BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new C4848sp(this, null), 3, null);
        a();
    }

    public final void c() {
        if (this.e.getAndSet(false)) {
            this.f6738a.setOnCompletionListener(null);
            AbstractC4547i7.a(this.f);
            this.f = null;
        }
    }

    public final void a() {
        this.f6738a.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.inmobi.media.tp$$ExternalSyntheticLambda0
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                C4876tp.a(this.f$0, mediaPlayer);
            }
        });
    }

    public static final void a(C4876tp c4876tp, MediaPlayer mediaPlayer) {
        c4876tp.g = 4;
        BuildersKt__Builders_commonKt.launch$default(c4876tp.b, null, null, new C4792qp(c4876tp, null), 3, null);
    }

    public final boolean a(int i, int i2, int i3) {
        return i3 >= -1 && i3 <= 4 && i >= i2 && this.g == i3 - 1;
    }
}
