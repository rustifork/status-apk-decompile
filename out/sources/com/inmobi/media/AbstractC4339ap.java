package com.inmobi.media;

import android.media.MediaPlayer;
import android.webkit.URLUtil;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.MediaSource;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: renamed from: com.inmobi.media.ap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4339ap {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0082 -> B:25:0x0086). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(MediaPlayer mediaPlayer, ArrayList arrayList, Z9 z9, ContinuationImpl continuationImpl) {
        To to;
        Iterator it;
        Y9 y9;
        if (continuationImpl instanceof To) {
            to = (To) continuationImpl;
            int i = to.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                to.f = i - Integer.MIN_VALUE;
            } else {
                to = new To(continuationImpl);
            }
        }
        Object obj = to.e;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = to.f;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            a(mediaPlayer, z9);
            it = arrayList.iterator();
            y9 = z9;
            while (it.hasNext()) {
            }
            return No.f6063a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = to.d;
        it = to.c;
        Y9 y92 = to.b;
        MediaPlayer mediaPlayer2 = to.f6193a;
        ResultKt.throwOnFailure(obj);
        Y9 y93 = y92;
        if (!((Boolean) obj).booleanValue()) {
            return new Ro(str);
        }
        mediaPlayer = mediaPlayer2;
        y9 = y93;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (URLUtil.isNetworkUrl(str2)) {
                if (y9 != null) {
                    ((Z9) y9).a("VideoLoaderHelper", "Video Loading for URL: " + str2);
                }
                mediaPlayer.reset();
                to.f6193a = mediaPlayer;
                to.b = y9;
                to.c = it;
                to.d = str2;
                to.f = 1;
                Object objA = a(mediaPlayer, str2, y9, to);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mediaPlayer2 = mediaPlayer;
                str = str2;
                obj = objA;
                y93 = y9;
                if (!((Boolean) obj).booleanValue()) {
                }
            }
        }
        return No.f6063a;
    }

    public static final void a(MediaPlayer mediaPlayer, final Z9 z9) {
        mediaPlayer.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { // from class: com.inmobi.media.ap$$ExternalSyntheticLambda0
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer2, int i) {
                AbstractC4339ap.a(z9, mediaPlayer2, i);
            }
        });
    }

    public static final void a(Y9 y9, MediaPlayer mediaPlayer, int i) {
        if (y9 != null) {
            ((Z9) y9).a("VideoLoaderHelper", "Buffering Percentage: " + i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x013d -> B:58:0x0142). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ExoPlayer exoPlayer, ArrayList arrayList, Y9 y9, C4543i3 c4543i3, boolean z, ContinuationImpl continuationImpl) {
        Uo uo;
        Iterator it;
        ExoPlayer exoPlayer2;
        Y9 y92;
        C4543i3 c4543i32;
        boolean z2;
        Uo uo2;
        int i;
        Object objM15024constructorimpl;
        if (continuationImpl instanceof Uo) {
            uo = (Uo) continuationImpl;
            int i2 = uo.j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uo.j = i2 - Integer.MIN_VALUE;
            } else {
                uo = new Uo(continuationImpl);
            }
        }
        Object obj = uo.i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = uo.j;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (arrayList.isEmpty()) {
                if (y9 != null) {
                    ((Z9) y9).b("VideoLoaderHelper", "No URLs provided to load media");
                }
                return new I8(Oo.e);
            }
            List listDistinct = CollectionsKt.distinct(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listDistinct.iterator();
            while (true) {
                boolean zM15031isSuccessimpl = false;
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                String str = (String) next;
                if (!StringsKt.isBlank(str) && URLUtil.isNetworkUrl(str)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM15024constructorimpl = Result.m15024constructorimpl(new URI(str));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                    }
                    zM15031isSuccessimpl = Result.m15031isSuccessimpl(objM15024constructorimpl);
                }
                if (zM15031isSuccessimpl) {
                    arrayList2.add(next);
                }
            }
            if (arrayList2.size() != arrayList.size() && y9 != null) {
                ((Z9) y9).a("VideoLoaderHelper", "Filtered invalid or duplicate URLs. Valid set: " + arrayList2);
            }
            if (arrayList2.isEmpty()) {
                if (y9 != null) {
                    ((Z9) y9).b("VideoLoaderHelper", "All provided URLs were invalid or non-network");
                }
                return new I8(Oo.c);
            }
            if (y9 != null) {
                ((Z9) y9).a("VideoLoaderHelper", "Attempting to load media from URLs: " + arrayList2);
            }
            it = arrayList2.iterator();
            exoPlayer2 = exoPlayer;
            y92 = y9;
            c4543i32 = c4543i3;
            z2 = z;
            uo2 = uo;
            i = 0;
            if (!it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = uo.h;
            int i4 = uo.g;
            boolean z3 = uo.f;
            String str2 = uo.e;
            Iterator it3 = uo.d;
            c4543i32 = uo.c;
            Y9 y93 = uo.b;
            ExoPlayer exoPlayer3 = uo.f6215a;
            ResultKt.throwOnFailure(obj);
            uo2 = uo;
            boolean z4 = z3;
            exoPlayer2 = exoPlayer3;
            K8 k8 = (K8) obj;
            if (k8 instanceof L8) {
                if (y93 != null) {
                    ((Z9) y93).b("VideoLoaderHelper", "Failed to load media from URL (" + i + "): " + str2);
                }
                i = i4;
                it = it3;
                y92 = y93;
                z2 = z4;
                if (!it.hasNext()) {
                    Object next2 = it.next();
                    i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    str2 = (String) next2;
                    uo2.f6215a = exoPlayer2;
                    uo2.b = y92;
                    uo2.c = c4543i32;
                    uo2.d = it;
                    uo2.e = str2;
                    uo2.f = z2;
                    uo2.g = i4;
                    uo2.h = i;
                    uo2.j = 1;
                    Object objA = a(exoPlayer2, str2, y92, c4543i32, z2, uo2);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Y9 y94 = y92;
                    it3 = it;
                    obj = objA;
                    z4 = z2;
                    y93 = y94;
                    K8 k82 = (K8) obj;
                    if (k82 instanceof L8) {
                        if (y93 != null) {
                            ((Z9) y93).a("VideoLoaderHelper", "Successfully loaded media from URL: " + str2);
                        }
                        return k82;
                    }
                } else {
                    if (y92 != null) {
                        ((Z9) y92).b("VideoLoaderHelper", "All URLs failed to load");
                    }
                    return new I8(Oo.d);
                }
            }
        }
    }

    public static final Object a(MediaPlayer mediaPlayer, String str, Y9 y9, To to) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(to), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new Vo(mediaPlayer));
        try {
            mediaPlayer.setOnPreparedListener(new Wo(y9, str, cancellableContinuationImpl));
            mediaPlayer.setOnErrorListener(new Xo(y9, str, cancellableContinuationImpl));
            mediaPlayer.setDataSource(str);
            mediaPlayer.prepareAsync();
        } catch (IOException e) {
            if (y9 != null) {
                ((Z9) y9).b("VideoLoaderHelper", "Video Load Exception: " + e.getMessage());
            }
            AbstractC4772q5.a(cancellableContinuationImpl, Boxing.boxBoolean(false));
        } catch (IllegalStateException e2) {
            if (y9 != null) {
                ((Z9) y9).b("VideoLoaderHelper", "Video Load Exception: " + e2.getMessage());
            }
            AbstractC4772q5.a(cancellableContinuationImpl, Boxing.boxBoolean(false));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(to);
        }
        return result;
    }

    public static final Object a(ExoPlayer exoPlayer, String str, Y9 y9, C4543i3 c4543i3, boolean z, Uo uo) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uo), 1);
        cancellableContinuationImpl.initCancellability();
        Zo zo = new Zo(cancellableContinuationImpl, c4543i3, str, y9, exoPlayer);
        cancellableContinuationImpl.invokeOnCancellation(new Yo(exoPlayer, zo));
        if (y9 != null) {
            try {
                ((Z9) y9).a("VideoLoaderHelper", "Trying URL with cache " + z + ": " + str);
            } catch (Exception e) {
                if (y9 != null) {
                    ((Z9) y9).b("VideoLoaderHelper", "Exception during media source preparation for URL (" + str + "): " + e.getMessage());
                }
                exoPlayer.removeListener(zo);
                if (cancellableContinuationImpl.isActive()) {
                    AbstractC4772q5.a(cancellableContinuationImpl, new I8(Oo.b));
                }
                exoPlayer.stop();
                exoPlayer.clearMediaItems();
            }
        }
        MediaSource mediaSourceA = c4543i3.a(str, z);
        exoPlayer.addListener(zo);
        exoPlayer.setMediaSource(mediaSourceA);
        exoPlayer.prepare();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(uo);
        }
        return result;
    }
}
