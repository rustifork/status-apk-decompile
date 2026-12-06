package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.AppLovinVideoView;
import com.applovin.impl.c1;
import com.applovin.impl.f6;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class c2 extends y1 implements AppLovinCommunicatorSubscriber {
    private final d2 M;
    private MediaPlayer N;
    private final View O;
    protected final AppLovinVideoView P;
    protected final com.applovin.impl.a Q;
    protected final com.applovin.impl.adview.g R;
    protected k0 S;
    protected final ImageView T;
    protected final ProgressBar U;
    protected ProgressBar V;
    protected ImageView W;
    private final d X;
    private final Handler Y;
    private final Handler Z;
    protected final c1 a0;
    protected final c1 b0;
    private final boolean c0;
    protected boolean d0;
    protected long e0;
    private int f0;
    private int g0;
    protected boolean h0;
    private boolean i0;
    private final AtomicBoolean j0;
    private final AtomicBoolean k0;
    private long l0;
    private long m0;

    class a implements c1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4702a;

        a(int i) {
            this.f4702a = i;
        }

        @Override // com.applovin.impl.c1.b
        public void a() {
            if (c2.this.S != null) {
                long seconds = ((long) this.f4702a) - TimeUnit.MILLISECONDS.toSeconds(r0.P.getCurrentPosition());
                if (seconds <= 0) {
                    c2.this.v = true;
                } else if (c2.this.P()) {
                    c2.this.S.setProgress((int) seconds);
                }
            }
        }

        @Override // com.applovin.impl.c1.b
        public boolean b() {
            return c2.this.P();
        }
    }

    class b implements c1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f4703a;

        b(Integer num) {
            this.f4703a = num;
        }

        @Override // com.applovin.impl.c1.b
        public void a() {
            c2 c2Var = c2.this;
            if (c2Var.h0) {
                c2Var.U.setVisibility(8);
            } else {
                c2.this.U.setProgress((int) ((c2Var.P.getCurrentPosition() / c2.this.e0) * this.f4703a.intValue()));
            }
        }

        @Override // com.applovin.impl.c1.b
        public boolean b() {
            return !c2.this.h0;
        }
    }

    class c implements c1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f4704a;
        final /* synthetic */ Integer b;
        final /* synthetic */ Long c;

        c(long j, Integer num, Long l) {
            this.f4704a = j;
            this.b = num;
            this.c = l;
        }

        @Override // com.applovin.impl.c1.b
        public void a() {
            c2.this.V.setProgress((int) ((c2.this.r / this.f4704a) * this.b.intValue()));
            c2.this.r += this.c.longValue();
        }

        @Override // com.applovin.impl.c1.b
        public boolean b() {
            return c2.this.r < this.f4704a;
        }
    }

    private class d implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnCompletionListener, AppLovinTouchToClickListener.OnClickListener {
        private d() {
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            c2.this.a(motionEvent);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            com.applovin.impl.sdk.p pVar = c2.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                c2.this.c.a("AppLovinFullscreenActivity", "Video completed");
            }
            c2.this.i0 = true;
            c2 c2Var = c2.this;
            if (!c2Var.t) {
                c2Var.R();
            } else if (c2Var.h()) {
                c2.this.A();
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            c2.this.g("Video view error (" + i + com.amazon.a.a.o.b.f.f4369a + i2 + ")");
            c2.this.P.start();
            return true;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            com.applovin.impl.sdk.p pVar = c2.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                c2.this.c.a("AppLovinFullscreenActivity", "MediaPlayer Info: (" + i + ", " + i2 + ")");
            }
            if (i == 701) {
                c2.this.Q();
                return false;
            }
            if (i != 3) {
                if (i != 702) {
                    return false;
                }
                c2.this.E();
                return false;
            }
            c2.this.a0.b();
            c2 c2Var = c2.this;
            if (c2Var.R != null) {
                c2Var.O();
            }
            c2.this.E();
            return false;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            c2.this.N = mediaPlayer;
            mediaPlayer.setOnInfoListener(c2.this.X);
            mediaPlayer.setOnErrorListener(c2.this.X);
            float f = !c2.this.d0 ? 1 : 0;
            mediaPlayer.setVolume(f, f);
            c2.this.u = (int) TimeUnit.MILLISECONDS.toSeconds(mediaPlayer.getDuration());
            c2.this.d(mediaPlayer.getDuration());
            c2.this.N();
            com.applovin.impl.sdk.p pVar = c2.this.c;
            if (com.applovin.impl.sdk.p.a()) {
                c2.this.c.a("AppLovinFullscreenActivity", "MediaPlayer prepared: " + c2.this.N);
            }
        }

        /* synthetic */ d(c2 c2Var, a aVar) {
            this();
        }
    }

    private class e implements View.OnClickListener {
        private e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c2 c2Var = c2.this;
            if (view == c2Var.R) {
                c2Var.S();
                return;
            }
            if (view == c2Var.T) {
                c2Var.T();
                return;
            }
            com.applovin.impl.sdk.p pVar = c2Var.c;
            if (com.applovin.impl.sdk.p.a()) {
                c2.this.c.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }

        /* synthetic */ e(c2 c2Var, a aVar) {
            this();
        }
    }

    public c2(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.l lVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, lVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.M = new d2(this.f5129a, this.d, this.b);
        a aVar = null;
        this.W = null;
        d dVar = new d(this, aVar);
        this.X = dVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.Y = handler;
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.Z = handler2;
        c1 c1Var = new c1(handler, this.b);
        this.a0 = c1Var;
        this.b0 = new c1(handler2, this.b);
        boolean zY0 = this.f5129a.y0();
        this.c0 = zY0;
        this.d0 = q7.e(this.b);
        this.g0 = -1;
        this.j0 = new AtomicBoolean();
        this.k0 = new AtomicBoolean();
        this.l0 = -2L;
        this.m0 = 0L;
        if (!bVar.hasVideoUrl()) {
            throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
        }
        AppLovinVideoView appLovinVideoView = new AppLovinVideoView(activity);
        this.P = appLovinVideoView;
        appLovinVideoView.setOnPreparedListener(dVar);
        appLovinVideoView.setOnCompletionListener(dVar);
        appLovinVideoView.setOnErrorListener(dVar);
        bVar.h().putString("video_view_address", g8.a(appLovinVideoView));
        View view = new View(activity);
        this.O = view;
        boolean z = false;
        view.setBackgroundColor(Color.argb(254, 0, 0, 0));
        if (((Boolean) lVar.a(z4.o1)).booleanValue()) {
            view.setOnTouchListener(new AppLovinTouchToClickListener(lVar, z4.e0, activity, dVar));
        } else {
            appLovinVideoView.setOnTouchListener(new AppLovinTouchToClickListener(lVar, z4.e0, activity, dVar));
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.applovin.impl.c2$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return c2.a(view2, motionEvent);
                }
            });
        }
        e eVar = new e(this, aVar);
        if (bVar.a0() >= 0) {
            com.applovin.impl.adview.g gVar = new com.applovin.impl.adview.g(bVar.U(), activity);
            this.R = gVar;
            gVar.setVisibility(8);
            gVar.setOnClickListener(eVar);
        } else {
            this.R = null;
        }
        if (a(this.d0, lVar)) {
            ImageView imageView = new ImageView(activity);
            this.T = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener(eVar);
            e(this.d0);
        } else {
            this.T = null;
        }
        if (zY0) {
            com.applovin.impl.a aVar2 = new com.applovin.impl.a(activity, ((Integer) lVar.a(z4.m2)).intValue(), R.attr.progressBarStyleLarge);
            this.Q = aVar2;
            aVar2.setColor(Color.parseColor("#75FFFFFF"));
            aVar2.setBackgroundColor(Color.parseColor("#00000000"));
            aVar2.setVisibility(8);
            AppLovinCommunicator.getInstance(activity).subscribe(this, "video_caching_failed");
        } else {
            this.Q = null;
        }
        int iC = c();
        if (((Boolean) lVar.a(z4.W1)).booleanValue() && iC > 0) {
            z = true;
        }
        if (this.S == null && z) {
            this.S = new k0(activity);
            int iS = bVar.s();
            this.S.setTextColor(iS);
            this.S.setTextSize(((Integer) lVar.a(z4.V1)).intValue());
            this.S.setFinishedStrokeColor(iS);
            this.S.setFinishedStrokeWidth(((Integer) lVar.a(z4.U1)).intValue());
            this.S.setMax(iC);
            this.S.setProgress(iC);
            c1Var.a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new a(iC));
        }
        if (!bVar.h0()) {
            this.U = null;
            return;
        }
        Long l = (Long) lVar.a(z4.j2);
        Integer num = (Integer) lVar.a(z4.k2);
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
        this.U = progressBar;
        a(progressBar, bVar.g0(), num.intValue());
        c1Var.a("PROGRESS_BAR", l.longValue(), new b(num));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H() {
        com.applovin.impl.a aVar = this.Q;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        com.applovin.impl.a aVar = this.Q;
        if (aVar != null) {
            aVar.a();
            final com.applovin.impl.a aVar2 = this.Q;
            Objects.requireNonNull(aVar2);
            a(new Runnable() { // from class: com.applovin.impl.c2$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    aVar2.b();
                }
            }, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        this.l0 = -1L;
        this.m0 = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        com.applovin.impl.a aVar = this.Q;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        this.q = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        if (this.h0) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.k("AppLovinFullscreenActivity", "Skip video resume - postitial shown");
                return;
            }
            return;
        }
        if (this.b.o0().isApplicationPaused()) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.k("AppLovinFullscreenActivity", "Skip video resume - app paused");
            }
        } else {
            if (this.g0 < 0) {
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.a("AppLovinFullscreenActivity", "Invalid last video position");
                    return;
                }
                return;
            }
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a("AppLovinFullscreenActivity", "Resuming video at position " + this.g0 + "ms for MediaPlayer: " + this.N);
            }
            this.P.seekTo(this.g0);
            this.P.start();
            this.a0.b();
            this.g0 = -1;
            a(new Runnable() { // from class: com.applovin.impl.c2$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.I();
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        if (this.k0.compareAndSet(false, true)) {
            a(this.R, this.f5129a.a0(), new Runnable() { // from class: com.applovin.impl.c2$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.J();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    private void e(boolean z) {
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.d.getDrawable(z ? com.applovin.sdk.R.drawable.applovin_ic_unmute_to_mute : com.applovin.sdk.R.drawable.applovin_ic_mute_to_unmute);
        if (animatedVectorDrawable == null) {
            ImageViewUtils.setImageUri(this.T, z ? this.f5129a.G() : this.f5129a.Y(), this.b);
            return;
        }
        this.T.setScaleType(ImageView.ScaleType.FIT_XY);
        this.T.setImageDrawable(animatedVectorDrawable);
        animatedVectorDrawable.start();
    }

    private void f(boolean z) {
        this.f0 = C();
        if (z) {
            this.P.pause();
        } else {
            this.P.stopPlayback();
        }
    }

    @Override // com.applovin.impl.y1
    protected void A() {
        this.M.a(this.l);
        this.q = SystemClock.elapsedRealtime();
    }

    protected int C() {
        long currentPosition = this.P.getCurrentPosition();
        if (this.i0) {
            return 100;
        }
        return currentPosition > 0 ? (int) ((currentPosition / this.e0) * 100.0f) : this.f0;
    }

    public void D() {
        this.y++;
        if (this.f5129a.u()) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a("AppLovinFullscreenActivity", "Dismissing ad on video skip...");
            }
            a("video_skip");
        } else {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a("AppLovinFullscreenActivity", "Skipping video...");
            }
            R();
        }
    }

    protected void E() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.c2$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.H();
            }
        });
    }

    protected boolean F() {
        if (this.J && this.f5129a.U0()) {
            return true;
        }
        return G();
    }

    protected boolean G() {
        return C() >= this.f5129a.c0();
    }

    protected void N() {
        long jP;
        long millis;
        if (this.f5129a.O() >= 0 || this.f5129a.P() >= 0) {
            if (this.f5129a.O() >= 0) {
                jP = this.f5129a.O();
            } else {
                com.applovin.impl.sdk.ad.a aVar = (com.applovin.impl.sdk.ad.a) this.f5129a;
                long j = this.e0;
                long j2 = j > 0 ? j : 0L;
                if (aVar.Q0()) {
                    int iB1 = (int) ((com.applovin.impl.sdk.ad.a) this.f5129a).b1();
                    if (iB1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis(iB1);
                    } else {
                        int iR = (int) aVar.r();
                        if (iR > 0) {
                            millis = TimeUnit.SECONDS.toMillis(iR);
                        }
                    }
                    j2 += millis;
                }
                jP = (long) (j2 * (((double) this.f5129a.P()) / 100.0d));
            }
            c(jP);
        }
    }

    protected boolean P() {
        return (this.v || this.h0 || !this.P.isPlaying()) ? false : true;
    }

    protected void Q() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.c2$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.K();
            }
        });
    }

    public void R() {
        c2 c2Var;
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a("AppLovinFullscreenActivity", "Showing postitial...");
        }
        f(this.f5129a.X0());
        long jM = this.f5129a.M();
        if (jM > 0) {
            this.r = 0L;
            Long l = (Long) this.b.a(z4.r2);
            Integer num = (Integer) this.b.a(z4.u2);
            ProgressBar progressBar = new ProgressBar(this.d, null, R.attr.progressBarStyleHorizontal);
            this.V = progressBar;
            a(progressBar, this.f5129a.L(), num.intValue());
            c2Var = this;
            this.b0.a("POSTITIAL_PROGRESS_BAR", l.longValue(), c2Var.new c(jM, num, l));
            c2Var.b0.b();
        } else {
            c2Var = this;
        }
        c2Var.M.a(c2Var.k, c2Var.j, b(), c2Var.V);
        a("javascript:al_onPoststitialShow(" + c2Var.y + com.amazon.a.a.o.b.f.f4369a + c2Var.z + ");", c2Var.f5129a.x());
        if (c2Var.k != null) {
            if (c2Var.f5129a.r() >= 0) {
                a(c2Var.k, c2Var.f5129a.r(), new Runnable() { // from class: com.applovin.impl.c2$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.L();
                    }
                });
            } else {
                c2Var.k.setVisibility(0);
            }
        }
        ArrayList arrayList = new ArrayList();
        com.applovin.impl.adview.g gVar = c2Var.k;
        if (gVar != null) {
            arrayList.add(new j4(gVar, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        com.applovin.impl.adview.k kVar = c2Var.j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = c2Var.j;
            arrayList.add(new j4(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        ProgressBar progressBar2 = c2Var.V;
        if (progressBar2 != null) {
            arrayList.add(new j4(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        c2Var.f5129a.getAdEventTracker().b(b(), arrayList);
        p();
        c2Var.h0 = true;
    }

    public void S() {
        this.l0 = SystemClock.elapsedRealtime() - this.m0;
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a("AppLovinFullscreenActivity", "Attempting to skip video with skip time: " + this.l0 + "ms");
        }
        D();
    }

    protected void T() {
        MediaPlayer mediaPlayer = this.N;
        if (mediaPlayer == null) {
            return;
        }
        try {
            float f = this.d0 ? 1.0f : 0.0f;
            mediaPlayer.setVolume(f, f);
            boolean z = !this.d0;
            this.d0 = z;
            e(z);
            a(this.d0, 0L);
        } catch (Throwable unused) {
        }
    }

    protected void d(long j) {
        this.e0 = j;
    }

    protected void g(String str) {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.b("AppLovinFullscreenActivity", "Encountered media error: " + str + " for ad: " + this.f5129a);
        }
        if (this.j0.compareAndSet(false, true)) {
            if (((Boolean) this.b.a(z4.P0)).booleanValue()) {
                this.b.I().d(this.f5129a, com.applovin.impl.sdk.l.p());
            }
            AppLovinAdDisplayListener appLovinAdDisplayListener = this.F;
            if (appLovinAdDisplayListener instanceof n2) {
                ((n2) appLovinAdDisplayListener).onAdDisplayFailed(str);
            }
            String str2 = this.f5129a instanceof r7 ? "handleVastVideoError" : "handleVideoError";
            this.b.E().a(str2, str, this.f5129a);
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("source", str2);
            CollectionUtils.putStringIfValid("error_message", str, mapHashMap);
            this.b.g().a(f2.F, this.f5129a, mapHashMap);
            a("media_error");
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "FullscreenVideoAdPresenter";
    }

    @Override // com.applovin.impl.y1
    protected void m() {
        super.a(C(), this.c0, F(), this.l0);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong("ad_id") == this.f5129a.getAdIdNumber() && this.c0) {
                int i = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string == null && !s0.a(i)) || this.i0 || this.P.isPlaying()) {
                    return;
                }
                g("Video cache error during stream. ResponseCode=" + i + ", exception=" + string);
            }
        }
    }

    @Override // com.applovin.impl.y1
    public void r() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d("AppLovinFullscreenActivity", "Destroying video components");
        }
        try {
            if (this.c0) {
                AppLovinCommunicator.getInstance(this.d).unsubscribe(this, "video_caching_failed");
            }
            AppLovinVideoView appLovinVideoView = this.P;
            if (appLovinVideoView != null) {
                appLovinVideoView.pause();
                this.P.stopPlayback();
            }
            MediaPlayer mediaPlayer = this.N;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable th) {
            com.applovin.impl.sdk.p.c("AppLovinFullscreenActivity", "Unable to destroy presenter", th);
        }
        super.r();
    }

    @Override // com.applovin.impl.y1
    public void v() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a("AppLovinFullscreenActivity", "Pausing video");
        }
        this.g0 = this.P.getCurrentPosition();
        this.P.pause();
        this.a0.c();
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a("AppLovinFullscreenActivity", "Paused video at position " + this.g0 + "ms");
        }
    }

    @Override // com.applovin.impl.y1
    public void w() {
        a((ViewGroup) null);
    }

    @Override // com.applovin.impl.y1
    public void b(boolean z) {
        super.b(z);
        if (z) {
            b(0L);
            if (this.h0) {
                this.b0.b();
                return;
            }
            return;
        }
        if (this.h0) {
            this.b0.c();
        } else {
            v();
        }
    }

    @Override // com.applovin.impl.y1
    public void a(ViewGroup viewGroup) {
        String str;
        this.M.a(this.T, this.R, this.Q, this.U, this.S, this.P, this.O, b(), this.j, this.W, viewGroup);
        if (p0.e() && (str = this.b.p0().getExtraParameters().get("audio_focus_request")) != null) {
            this.P.setAudioFocusRequest(Integer.parseInt(str));
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (((Boolean) this.b.a(z4.b6)).booleanValue() || !a(!this.c0)) {
            this.P.setVideoURI(this.f5129a.i0());
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            com.applovin.impl.adview.k kVar = this.j;
            if (kVar != null) {
                kVar.b();
            }
            this.P.start();
            if (this.c0) {
                Q();
            }
            b().renderAd(this.f5129a);
            if (this.R != null) {
                this.b.s0().a(new u6(this.b, "scheduleSkipButton", new Runnable() { // from class: com.applovin.impl.c2$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.O();
                    }
                }), f6.b.TIMEOUT, this.f5129a.b0(), true);
            }
            super.c(this.d0);
        }
    }

    @Override // com.applovin.impl.y1
    public void f() {
        super.f();
        this.M.a((View) this.R);
        if (!h() || this.h0) {
            A();
        }
    }

    @Override // com.applovin.impl.y1
    public void e() {
        super.e();
        A();
    }

    @Override // com.applovin.impl.y1
    public void b(long j) {
        a(new Runnable() { // from class: com.applovin.impl.c2$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.M();
            }
        }, j);
    }

    @Override // com.applovin.impl.y1
    protected void a(String str, long j) {
        super.a(str, j);
    }

    private void a(ProgressBar progressBar, int i, int i2) {
        progressBar.setMax(i2);
        progressBar.setPadding(0, 0, 0, 0);
        progressBar.setProgressTintList(ColorStateList.valueOf(i));
    }

    @Override // com.applovin.impl.y1
    public void a(String str) {
        this.a0.a();
        this.b0.a();
        this.Y.removeCallbacksAndMessages(null);
        this.Z.removeCallbacksAndMessages(null);
        if (!((Boolean) this.b.a(z4.R6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar = this.f5129a;
            if (bVar != null) {
                bVar.a(str);
            }
            m();
        }
        super.a(str);
    }

    protected void a(MotionEvent motionEvent) {
        Context context;
        if (this.f5129a.x0()) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a("AppLovinFullscreenActivity", "Clicking through video");
            }
            Uri uriZ = this.f5129a.Z();
            if (uriZ != null) {
                if (!((Boolean) this.b.a(z4.w)).booleanValue() || (context = this.d) == null) {
                    context = b() != null ? b().getContext() : com.applovin.impl.sdk.l.p();
                }
                this.b.l().trackAndLaunchVideoClick(this.f5129a, uriZ, motionEvent, this, context);
                v2.a(this.E, this.f5129a);
                this.z++;
            }
        }
    }

    private static boolean a(boolean z, com.applovin.impl.sdk.l lVar) {
        if (!((Boolean) lVar.a(z4.b2)).booleanValue()) {
            return false;
        }
        if (!((Boolean) lVar.a(z4.c2)).booleanValue() || z) {
            return true;
        }
        return ((Boolean) lVar.a(z4.e2)).booleanValue();
    }
}
