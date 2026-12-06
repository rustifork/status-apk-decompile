package io.bidmachine;

import com.explorestack.protobuf.openrtb.Response;
import io.bidmachine.ApiRequest;
import io.bidmachine.B;
import io.bidmachine.core.Logger;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.Tag;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.bidmachine.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
class C6198b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Tag f10566a = new Tag("AdResponseLoader");
    private final String b;
    private a c;
    private C1799b d;

    /* JADX INFO: renamed from: io.bidmachine.b$a */
    interface a {
        void a();

        void a(AdResponse adResponse);

        void a(BMError bMError);
    }

    /* JADX INFO: renamed from: io.bidmachine.b$b, reason: collision with other inner class name */
    static class C1799b implements NetworkRequest.Callback, NetworkRequest.CancelCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10567a;
        private final String b;
        private final AdRequestParameters c;
        private final NetworkAdUnitManager d;
        private final WeakReference e;
        private final AtomicBoolean f = new AtomicBoolean(false);
        private final AtomicBoolean g = new AtomicBoolean(false);

        public C1799b(String str, String str2, AdRequestParameters adRequestParameters, NetworkAdUnitManager networkAdUnitManager, a aVar) {
            this.f10567a = str;
            this.b = str2;
            this.c = adRequestParameters;
            this.d = networkAdUnitManager;
            this.e = new WeakReference(aVar);
        }

        private a c() {
            if (a()) {
                return null;
            }
            this.f.set(true);
            return (a) this.e.get();
        }

        private void d() {
            a aVarC = c();
            if (aVarC != null) {
                aVarC.a();
            }
            b();
        }

        @Override // io.bidmachine.core.NetworkRequest.CancelCallback
        public void onCanceled() {
            z.a().a(this.f10567a);
            this.d.notifyNetworkClearAuction();
            d();
        }

        public void b() {
            this.g.set(true);
            this.e.clear();
        }

        @Override // io.bidmachine.core.NetworkRequest.Callback
        public void onFail(BMError bMError) {
            z.a().a(this.f10567a);
            this.d.notifyNetworkAuctionResult(null);
            this.d.notifyNetworkClearAuction();
            AdResponse adResponseF = C6199c.a().f(this.c);
            if (adResponseF != null) {
                a(adResponseF);
            } else {
                a(bMError);
            }
        }

        @Override // io.bidmachine.core.NetworkRequest.Callback
        public void onSuccess(Response response) {
            z.a().a(this.f10567a);
            UrlProvider.setAuctionUrlFromSuccessRequest(this.b);
            B.a(this.c, this.d, response, new a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a() {
            return this.g.get() || this.f.get() || this.e.get() == null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(AdResponse adResponse) {
            a aVarC = c();
            if (aVarC != null) {
                aVarC.a(adResponse);
            } else {
                adResponse.setStatus(d.Idle);
            }
            b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(BMError bMError) {
            a aVarC = c();
            if (aVarC != null) {
                aVarC.a(bMError);
            }
            b();
        }

        /* JADX INFO: renamed from: io.bidmachine.b$b$a */
        class a implements B.a {
            a() {
            }

            @Override // io.bidmachine.B.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(AdResponse adResponse) {
                boolean zA = C1799b.this.a();
                adResponse.setStatus(zA ? d.Idle : d.Busy);
                C6199c.a().f(adResponse);
                if (zA) {
                    adResponse.release();
                } else {
                    C1799b.this.d.notifyNetworkAuctionResult(adResponse.getWinnerNetworkAdUnit());
                    C1799b.this.a(adResponse);
                }
            }

            @Override // io.bidmachine.B.a
            public void a(BMError bMError) {
                C1799b.this.d.notifyNetworkAuctionResult(null);
                C1799b.this.d.notifyNetworkClearAuction();
                C1799b.this.a(bMError);
            }
        }
    }

    public C6198b(String str) {
        this.b = str;
    }

    public void a(AdRequestParameters adRequestParameters, NetworkAdUnitManager networkAdUnitManager, ApiRequest.Builder builder, a aVar) {
        Logger.d(this.f10566a, "load");
        C1799b c1799b = this.d;
        if (c1799b != null) {
            c1799b.b();
        }
        this.c = aVar;
        C1799b c1799b2 = new C1799b(this.b, builder.getUrl(), adRequestParameters, networkAdUnitManager, aVar);
        this.d = c1799b2;
        builder.setCallback(c1799b2);
        builder.setCancelCallback(this.d);
        z.a().a(this.b, builder.request());
    }

    public void a() {
        Logger.d(this.f10566a, "cancel");
        this.c = null;
        C1799b c1799b = this.d;
        if (c1799b != null) {
            c1799b.b();
            this.d = null;
        }
    }
}
