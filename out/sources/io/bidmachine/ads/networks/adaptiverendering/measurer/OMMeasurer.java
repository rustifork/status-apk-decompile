package io.bidmachine.ads.networks.adaptiverendering.measurer;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.appodeal.adsession.AdEvents;
import com.iab.omid.library.appodeal.adsession.AdSession;
import com.iab.omid.library.appodeal.adsession.AdSessionConfiguration;
import com.iab.omid.library.appodeal.adsession.AdSessionContext;
import com.iab.omid.library.appodeal.adsession.ErrorType;
import com.iab.omid.library.appodeal.adsession.media.InteractionType;
import com.iab.omid.library.appodeal.adsession.media.MediaEvents;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.rendering.measurer.Measurer;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.utils.Tag;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public abstract class OMMeasurer<AdView extends View> implements Measurer<AdView> {
    private AdEvents adEvents;
    private AdSession adSession;
    protected MediaEvents mediaEvents;
    private final Tag tag = new Tag("OMMeasurer");
    private final AtomicBoolean isLoadedTracked = new AtomicBoolean(false);
    private final AtomicBoolean isShownTracked = new AtomicBoolean(false);

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!OMMeasurer.this.isSessionPrepared() || OMMeasurer.this.adEvents == null) {
                    return;
                }
                OMMeasurer.this.adEvents.impressionOccurred();
                OMMeasurer.this.log("onAdShown");
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MediaEvents mediaEvents = OMMeasurer.this.mediaEvents;
                if (mediaEvents != null) {
                    mediaEvents.adUserInteraction(InteractionType.CLICK);
                    OMMeasurer.this.log("onAdClicked");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f9996a;
        final /* synthetic */ Handler b;

        c(Runnable runnable, Handler handler) {
            this.f9996a = runnable;
            this.b = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                OMMeasurer oMMeasurer = OMMeasurer.this;
                oMMeasurer.mediaEvents = null;
                oMMeasurer.adEvents = null;
                if (OMMeasurer.this.adSession != null) {
                    OMMeasurer.this.adSession.finish();
                }
                OMMeasurer.this.log("destroy");
                Runnable runnable = this.f9996a;
                if (runnable != null) {
                    this.b.postDelayed(runnable, OMMeasurer.this.getDestroyDelayMs());
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!OMMeasurer.this.isSessionPrepared() || OMMeasurer.this.adEvents == null) {
                    return;
                }
                OMMeasurer oMMeasurer = OMMeasurer.this;
                oMMeasurer.onAdLoaded(oMMeasurer.adEvents);
                OMMeasurer.this.log("onAdLoaded");
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ErrorType f9998a;
        final /* synthetic */ String b;

        e(ErrorType errorType, String str) {
            this.f9998a = errorType;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMMeasurer.this.adSession != null) {
                    OMMeasurer.this.adSession.error(this.f9998a, this.b);
                    OMMeasurer.this.log("error");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f9999a;

        f(View view) {
            this.f9999a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OMMeasurer.this.adSession != null) {
                    OMMeasurer.this.adSession.registerAdView(this.f9999a);
                    OMMeasurer.this.log("registerView");
                }
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void destroy(Runnable runnable) {
        Utils.onUiThread(new c(runnable, io.bidmachine.util.Utils.createHandlerWithMyOrMainLooper()));
    }

    protected long getDestroyDelayMs() {
        return 0L;
    }

    protected boolean isSessionPrepared() {
        return this.adSession != null;
    }

    protected void log(String str) {
        Logger.d(this.tag, str);
    }

    protected abstract void onAdLoaded(AdEvents adEvents) throws Throwable;

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onClicked() {
        Utils.onUiThread(new b());
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onError(Error error) {
        trackError(error.getMessage());
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onShown() {
        if (this.isShownTracked.compareAndSet(false, true)) {
            Utils.onUiThread(new a());
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onViewAddedToContainer(AdView adview, ViewGroup viewGroup) {
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onViewCreated(AdView adview) {
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onViewReady(AdView adview) {
    }

    protected void prepareAdSession(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        try {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(adSessionConfiguration, adSessionContext);
            this.adSession = adSessionCreateAdSession;
            this.adEvents = AdEvents.createAdEvents(adSessionCreateAdSession);
            if (adSessionConfiguration.isNativeMediaEventsOwner()) {
                this.mediaEvents = MediaEvents.createMediaEvents(this.adSession);
            }
            this.adSession.start();
            log("prepareAdSession");
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    protected void registerView(View view) {
        Utils.onUiThread(new f(view));
    }

    public void trackError(String str) {
        trackError(ErrorType.GENERIC, str);
    }

    protected void trackLoaded() {
        if (this.isLoadedTracked.compareAndSet(false, true)) {
            Utils.onUiThread(new d());
        }
    }

    public void trackVideoError(String str) {
        trackError(ErrorType.VIDEO, str);
    }

    private void trackError(ErrorType errorType, String str) {
        Utils.onUiThread(new e(errorType, str));
    }
}
