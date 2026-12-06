package com.inmobi.media;

import android.content.Context;
import android.os.Looper;
import android.transition.TransitionManager;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.ExoPlayer;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.videoPlayer.model.HtmlVideoFile;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlaybackState;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerConfig;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerRequest;
import com.inmobi.media.videoPlayer.model.VideoViewPosition;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: renamed from: com.inmobi.media.r8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4803r8 {
    public final C4747p8 A;
    public final C4575j8 B;
    public final MutableSharedFlow C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HtmlVideoPlayerRequest f6678a;
    public final Y9 b;
    public final CoroutineScope c;
    public final CoroutineScope d;
    public final HtmlVideoPlayerConfig e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;
    public final List i;
    public final AtomicReference j;
    public final MutableSharedFlow k;
    public final C8 l;
    public final ProgressBar m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ExoPlayer f6679n;
    public String o;
    public WeakReference p;
    public final List q;
    public Kh r;
    public long s;
    public Job t;
    public Mo u;
    public Mo v;
    public final C4543i3 w;
    public final V6 x;
    public final C4942w8 y;
    public final U8 z;

    public C4803r8(Context context, AdConfig.HybridNativeConfig hybridNativeConfig, CoroutineScope coroutineScope, HtmlVideoPlayerRequest htmlVideoPlayerRequest, Y9 y9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hybridNativeConfig, "hybridNativeConfig");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(htmlVideoPlayerRequest, "htmlVideoPlayerRequest");
        this.f6678a = htmlVideoPlayerRequest;
        this.b = y9;
        this.c = AbstractC4772q5.a(coroutineScope, new C4719o8(CoroutineExceptionHandler.INSTANCE, this));
        CoroutineScope coroutineScopeA = AbstractC4772q5.a(coroutineScope);
        this.d = coroutineScopeA;
        HtmlVideoPlayerConfig config = htmlVideoPlayerRequest.getConfig();
        this.e = config;
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.i = listSynchronizedList;
        Kh kh = Kh.f5987a;
        this.j = new AtomicReference(kh);
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.k = mutableSharedFlowMutableSharedFlow$default;
        C8 c8 = new C8(context);
        this.l = c8;
        this.m = new ProgressBar(context);
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(context).build();
        Intrinsics.checkNotNullExpressionValue(exoPlayerBuild, "build(...)");
        this.f6679n = exoPlayerBuild;
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList2, "synchronizedList(...)");
        this.q = listSynchronizedList2;
        this.r = kh;
        this.u = new Mo();
        this.v = new Mo();
        this.w = (C4543i3) C4543i3.g.getValue();
        this.x = new V6(exoPlayerBuild, hybridNativeConfig, coroutineScopeA, config.getPlaybackUpdateInterval(), mutableSharedFlowMutableSharedFlow$default, config.getTrackPercentages());
        Context context2 = c8.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.y = new C4942w8(context2, coroutineScopeA, exoPlayerBuild, config.getMuted(), mutableSharedFlowMutableSharedFlow$default);
        U8 u8 = new U8(coroutineScopeA, exoPlayerBuild, c8, y9);
        C4407d8 c4407d8 = new C4407d8(this);
        C4859t8 c4859t8 = u8.d;
        c4859t8.f = c4407d8;
        c4859t8.f6724a.setOnPositionChangeListener(c4407d8);
        this.z = u8;
        this.A = new C4747p8(this);
        this.B = new C4575j8(this);
        this.C = mutableSharedFlowMutableSharedFlow$default;
    }

    public final void a(AbstractC4451eo abstractC4451eo) {
        BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new C4603k8(this, abstractC4451eo, null), 3, null);
    }

    public final HtmlVideoPlaybackState b() {
        String str;
        HtmlVideoPlaybackState htmlVideoPlaybackState = new HtmlVideoPlaybackState();
        int iOrdinal = c().ordinal();
        if (iOrdinal == 2) {
            P8[] p8Arr = P8.f6091a;
            str = "ready";
        } else if (iOrdinal == 3) {
            P8[] p8Arr2 = P8.f6091a;
            str = "playing";
        } else if (iOrdinal == 4) {
            P8[] p8Arr3 = P8.f6091a;
            str = "paused";
        } else if (iOrdinal == 5) {
            P8[] p8Arr4 = P8.f6091a;
            str = "stopped";
        } else if (iOrdinal != 6) {
            P8[] p8Arr5 = P8.f6091a;
            str = "loading";
        } else {
            P8[] p8Arr6 = P8.f6091a;
            str = "failed";
        }
        htmlVideoPlaybackState.setState(str);
        htmlVideoPlaybackState.setDuration(this.f6679n.getDuration() / 1000.0f);
        htmlVideoPlaybackState.setTime(this.f6679n.getCurrentPosition() / 1000.0f);
        htmlVideoPlaybackState.setMuted(this.y.e);
        return htmlVideoPlaybackState;
    }

    public final Kh c() {
        Object obj = this.j.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Kh) obj;
    }

    public final void d() {
        if (!this.h.get() && c() == Kh.d) {
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new C4519h8(null, this), 3, null);
                return;
            }
            this.f6679n.pause();
            this.x.a();
            C4942w8 c4942w8 = this.y;
            c4942w8.b.setVolume(0.0f);
            c4942w8.d.a();
            this.j.set(Kh.e);
            a(new C4396cp(this.f6679n.getCurrentPosition()));
        }
    }

    public final void e() {
        if (this.h.get()) {
            return;
        }
        Y9 y9 = this.b;
        if (y9 != null) {
            ((Z9) y9).b("HtmlMediaPlayer", "playVideo called");
        }
        if (c() != Kh.e && c() != Kh.c && c() != Kh.f) {
            Y9 y92 = this.b;
            if (y92 != null) {
                ((Z9) y92).b("HtmlMediaPlayer", "playVideo: Player not in playable state");
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new C4548i8(null, this), 3, null);
            return;
        }
        if (c() == Kh.f) {
            this.f6679n.seekTo(0L);
            this.j.set(Kh.c);
        }
        C4942w8 c4942w8 = this.y;
        if (c4942w8.e) {
            c4942w8.a();
            c4942w8.d.a();
        } else {
            AbstractC4772q5.a(c4942w8.f6790a, new C4915v8(c4942w8, null));
        }
        V6 v6 = this.x;
        if (!v6.d.getAndSet(true)) {
            CoroutineScope coroutineScope = v6.b;
            long j = v6.k;
            T6 action = new T6(v6, null);
            Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
            Intrinsics.checkNotNullParameter(action, "action");
            v6.e = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C4403d4(j, null, action), 2, null);
            CoroutineScope coroutineScope2 = v6.b;
            long j2 = v6.l;
            U6 action2 = new U6(v6, null);
            Intrinsics.checkNotNullParameter(coroutineScope2, "<this>");
            Intrinsics.checkNotNullParameter(action2, "action");
            v6.f = BuildersKt__Builders_commonKt.launch$default(coroutineScope2, Dispatchers.getMain().getImmediate(), null, new C4403d4(j2, null, action2), 2, null);
        }
        this.f6679n.play();
        this.j.set(Kh.d);
        a(new C4932vp(this.f6679n.getCurrentPosition()));
    }

    public final void f() {
        if (this.h.get()) {
            return;
        }
        String str = this.o;
        if (str != null) {
            for (HtmlVideoFile htmlVideoFile : this.q) {
                if (Intrinsics.areEqual(htmlVideoFile.getUrl(), str)) {
                    break;
                }
            }
            htmlVideoFile = null;
        } else {
            htmlVideoFile = null;
        }
        if (htmlVideoFile == null) {
            Y9 y9 = this.b;
            if (y9 != null) {
                ((Z9) y9).b("HtmlMediaPlayer", "start() called before successful load – ignoring");
                return;
            }
            return;
        }
        if (!this.g.get()) {
            this.g.set(true);
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new X7(new C4322a8(this.C), null, this), 3, null);
            List activeJobs = this.i;
            Intrinsics.checkNotNullParameter(jobLaunch$default, "<this>");
            Intrinsics.checkNotNullParameter(activeJobs, "activeJobs");
            activeJobs.add(jobLaunch$default);
        }
        if (!this.f.get()) {
            this.f.set(true);
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                this.f6679n.addListener(this.B);
            } else {
                BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new V7(null, this), 3, null);
            }
        }
        if (this.e.getAutoplay()) {
            e();
        }
    }

    public final void g() {
        if (this.h.get()) {
            return;
        }
        if (c() == Kh.d) {
            d();
        }
        if (this.f.get()) {
            this.f.set(false);
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                this.f6679n.removeListener(this.B);
            } else {
                BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new C4662m8(null, this), 3, null);
            }
        }
        this.x.a();
        this.g.set(false);
        AbstractC4772q5.a(this.i);
    }

    public final void a(RelativeLayout parentView) {
        Y9 y9;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        if (this.h.get()) {
            return;
        }
        this.p = new WeakReference(parentView);
        U8 u8 = this.z;
        C4747p8 surfaceViewabilityListener = this.A;
        u8.getClass();
        Intrinsics.checkNotNullParameter(surfaceViewabilityListener, "surfaceViewabilityListener");
        AbstractC4772q5.a(u8.f6201a, new S8(u8, surfaceViewabilityListener, null));
        C8 c8 = this.l;
        VideoViewPosition videoViewPosition = new VideoViewPosition();
        VideoViewPosition videoViewPosition2 = this.e.getVideoViewPosition();
        if (this.e.getFullscreenEnabled()) {
            videoViewPosition.setX(0);
            videoViewPosition.setY(0);
            videoViewPosition.setWidth(-1);
            videoViewPosition.setHeight(-1);
        } else {
            videoViewPosition.setX(videoViewPosition2 != null ? (int) (AbstractC4601k6.b() * videoViewPosition2.getX()) : 0);
            videoViewPosition.setY(videoViewPosition2 != null ? (int) (AbstractC4601k6.b() * videoViewPosition2.getY()) : 0);
            videoViewPosition.setWidth(videoViewPosition2 != null ? (int) (AbstractC4601k6.b() * videoViewPosition2.getWidth()) : -2);
            videoViewPosition.setHeight(videoViewPosition2 != null ? (int) (AbstractC4601k6.b() * videoViewPosition2.getHeight()) : -2);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(videoViewPosition.getWidth(), videoViewPosition.getHeight());
        if (this.e.getFullscreenEnabled()) {
            layoutParams.addRule(13, -1);
        } else {
            layoutParams.setMargins(videoViewPosition.getX(), videoViewPosition.getY(), 0, 0);
        }
        c8.setLayoutParams(layoutParams);
        this.l.setOnPositionChangeListener(new C4463f8(this));
        ViewParent parent = this.m.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this.m);
        }
        ProgressBar progressBar = this.m;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(100, 100);
        layoutParams2.gravity = 17;
        progressBar.setLayoutParams(layoutParams2);
        progressBar.setVisibility(0);
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.l.addView(this.m, 0);
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new C4690n8(null, this), 3, null);
        }
        C8 c82 = this.l;
        if (ViewCompat.isAttachedToWindow(c82)) {
            Y9 y92 = this.b;
            if (y92 != null) {
                ((Z9) y92).a("HtmlMediaPlayer", "inflate: MediaPlayerLayout is attached to window");
            }
            a(W8.f6244a);
        } else {
            c82.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC4434e8(c82, this));
        }
        parentView.addView(this.l, 0);
        if (c() == Kh.c || (y9 = this.b) == null) {
            return;
        }
        ((Z9) y9).b("HtmlMediaPlayer", "inflate() called before successful load – waiting for load to complete");
    }

    public final void a(VideoViewPosition newVideoViewPosition) {
        Intrinsics.checkNotNullParameter(newVideoViewPosition, "newVideoViewPosition");
        if (this.h.get()) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new C4775q8(null, this, newVideoViewPosition), 3, null);
            return;
        }
        TransitionManager.beginDelayedTransition(this.l);
        this.e.setVideoViewPosition(newVideoViewPosition);
        int iB = (int) (AbstractC4601k6.b() * newVideoViewPosition.getWidth());
        int iB2 = (int) (AbstractC4601k6.b() * newVideoViewPosition.getHeight());
        C8 c8 = this.l;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iB, iB2);
        if (this.e.getVideoViewPosition() != null) {
            layoutParams.setMargins((int) (AbstractC4601k6.b() * newVideoViewPosition.getX()), (int) (AbstractC4601k6.b() * newVideoViewPosition.getY()), 0, 0);
        }
        c8.setLayoutParams(layoutParams);
        this.l.requestLayout();
    }

    public final void a(K8 k8) {
        Surface surface;
        if (k8 instanceof L8) {
            L8 l8 = (L8) k8;
            this.o = l8.f6004a;
            this.t = null;
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new C4379c8(null, this, l8), 3, null);
                return;
            }
            this.j.set(Kh.c);
            this.f6679n.seekTo(0L);
            U8 u8 = this.z;
            if (!u8.g && (surface = u8.e) != null) {
                u8.g = true;
                u8.b.setVideoSurface(surface);
            }
            HtmlVideoPlaybackState htmlVideoPlaybackState = new HtmlVideoPlaybackState();
            htmlVideoPlaybackState.setDuration(l8.b / 1000.0f);
            htmlVideoPlaybackState.setVideoUrl(l8.f6004a);
            htmlVideoPlaybackState.setLatency(Long.valueOf(System.currentTimeMillis() - this.s));
            htmlVideoPlaybackState.setMuted(this.y.e);
            P8[] p8Arr = P8.f6091a;
            htmlVideoPlaybackState.setState("ready");
            htmlVideoPlaybackState.setTime(this.f6679n.getCurrentPosition() / 1000.0f);
            a(new M8(htmlVideoPlaybackState, l8.c));
            return;
        }
        if (k8 instanceof I8) {
            this.j.set(Kh.g);
            this.t = null;
            a(new H8(this.f6678a, ((I8) k8).f5934a.f6081a.f5842a));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void a() {
        Mo mo = this.u;
        if (mo.c <= 0 || mo.d <= 0) {
            return;
        }
        Mo mo2 = this.v;
        if (mo2.c <= 0 || mo2.d <= 0) {
            return;
        }
        VideoViewPosition videoViewPosition = new VideoViewPosition();
        videoViewPosition.setX(AbstractC4487g4.a(this.u.f6039a + this.v.f6039a));
        videoViewPosition.setY(AbstractC4487g4.a(this.u.b + this.v.b));
        videoViewPosition.setWidth(AbstractC4487g4.a(this.v.c));
        videoViewPosition.setHeight(AbstractC4487g4.a(this.v.d));
        a(new Q8(videoViewPosition));
    }
}
