package io.bidmachine;

import android.util.Pair;
import io.bidmachine.core.Logger;
import io.bidmachine.internal.InterfaceC6206a;
import io.bidmachine.protobuf.AdCachePlacementControl;
import io.bidmachine.utils.lazy.LazyValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.bidmachine.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
class C6199c implements InterfaceC6206a {
    private static volatile C6199c c;
    private static final Map d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10570a = new Object();
    private final List b = new ArrayList();

    /* JADX INFO: renamed from: io.bidmachine.c$a */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AdResponse adResponse, AdResponse adResponse2) {
            return -Double.compare(adResponse.getPrice(), adResponse2.getPrice());
        }
    }

    C6199c() {
    }

    public static C6199c a() {
        C6199c c6199c;
        C6199c c6199c2 = c;
        if (c6199c2 != null) {
            return c6199c2;
        }
        synchronized (C6199c.class) {
            c6199c = c;
            if (c6199c == null) {
                c6199c = new C6199c();
                c = c6199c;
            }
        }
        return c6199c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String b(AdResponse adResponse) {
        return String.format("receive - %s", adResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String c(AdResponse adResponse) {
        return String.format("remove - %s", adResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String d(AdResponse adResponse) {
        return String.format("store - %s", adResponse);
    }

    List e(AdRequestParameters adRequestParameters) {
        synchronized (this.f10570a) {
            ArrayList arrayList = new ArrayList();
            for (AdResponse adResponse : this.b) {
                if (adResponse.getStatus() == d.Idle && adRequestParameters.isParametersMatched(adResponse.getAdRequestParameters())) {
                    arrayList.add(adResponse);
                }
            }
            if (arrayList.isEmpty()) {
                return arrayList;
            }
            Collections.sort(arrayList, new a());
            return arrayList.subList(0, Math.min(c(adRequestParameters), arrayList.size()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void f(final AdResponse adResponse) {
        if (adResponse.canCache()) {
            Logger.d("AdResponseManager", (LazyValue<String>) new LazyValue() { // from class: io.bidmachine.c$$ExternalSyntheticLambda1
                @Override // io.bidmachine.utils.lazy.LazyValue
                public final Object get() {
                    return C6199c.d(adResponse);
                }
            });
            synchronized (this.f10570a) {
                AdRequestParameters adRequestParameters = adResponse.getAdRequestParameters();
                AdResponse adResponse2 = null;
                int i = 0;
                int i2 = 0;
                AdResponse adResponse3 = null;
                for (AdResponse adResponse4 : this.b) {
                    if (adRequestParameters.isParametersMatched(adResponse4.getAdRequestParameters())) {
                        i2++;
                        if (adResponse4.getStatus() == d.Idle) {
                            if (adResponse3 == null || adResponse3.getPrice() > adResponse4.getPrice()) {
                                adResponse3 = adResponse4;
                            }
                        } else if (adResponse4.getStatus() == d.Busy) {
                            i++;
                            if (adResponse2 == null) {
                                adResponse2 = adResponse4;
                            }
                        }
                    }
                }
                if (adResponse.getStatus() != d.Busy || adResponse2 == null || i < c(adRequestParameters)) {
                    adResponse2 = adResponse3;
                } else {
                    adResponse2.setStatus(d.Idle);
                    if (adResponse3 != null && adResponse3.getPrice() <= adResponse2.getPrice()) {
                    }
                }
                if (i2 >= d(adRequestParameters) && adResponse2 != null) {
                    if (adResponse.getPrice() < adResponse2.getPrice()) {
                        return;
                    }
                    adResponse2.notifyExpired(true);
                    this.b.remove(adResponse2);
                }
                this.b.add(adResponse);
            }
        }
    }

    private AdCachePlacementControl b(AdRequestParameters adRequestParameters) {
        return (AdCachePlacementControl) d.get(adRequestParameters.getAdsType().getName());
    }

    int c(AdRequestParameters adRequestParameters) {
        AdCachePlacementControl adCachePlacementControlB = b(adRequestParameters);
        int maxRetainCount = adCachePlacementControlB != null ? adCachePlacementControlB.getMaxRetainCount() : 0;
        if (maxRetainCount > 0) {
            return maxRetainCount;
        }
        return 2;
    }

    int d(AdRequestParameters adRequestParameters) {
        AdCachePlacementControl adCachePlacementControlB = b(adRequestParameters);
        int maxCacheSize = adCachePlacementControlB != null ? adCachePlacementControlB.getMaxCacheSize() : 0;
        if (maxCacheSize > 0) {
            return maxCacheSize;
        }
        return 8;
    }

    boolean a(AdResponse adResponse) {
        boolean zContains;
        synchronized (this.f10570a) {
            zContains = this.b.contains(adResponse);
        }
        return zContains;
    }

    @Override // io.bidmachine.internal.InterfaceC6206a
    public final List a(AdRequestParameters adRequestParameters) {
        ArrayList arrayList;
        synchronized (this.f10570a) {
            arrayList = new ArrayList();
            for (AdResponse adResponse : this.b) {
                if (adRequestParameters.isParametersMatched(adResponse.getAdRequestParameters())) {
                    arrayList.add(new Pair(Double.valueOf(adResponse.getPrice()), adResponse.responseId));
                }
            }
        }
        return arrayList;
    }

    static void a(Map map) {
        Map map2 = d;
        map2.clear();
        if (map != null) {
            map2.putAll(map);
        }
    }

    void e(final AdResponse adResponse) {
        Logger.d("AdResponseManager", (LazyValue<String>) new LazyValue() { // from class: io.bidmachine.c$$ExternalSyntheticLambda0
            @Override // io.bidmachine.utils.lazy.LazyValue
            public final Object get() {
                return C6199c.c(adResponse);
            }
        });
        adResponse.setCached(false);
        synchronized (this.f10570a) {
            this.b.remove(adResponse);
        }
    }

    AdResponse f(AdRequestParameters adRequestParameters) {
        synchronized (this.f10570a) {
            int iC = c(adRequestParameters);
            int i = 0;
            final AdResponse adResponse = null;
            AdResponse adResponse2 = null;
            for (AdResponse adResponse3 : this.b) {
                if (!adResponse3.wasShown() && adRequestParameters.isParametersMatched(adResponse3.getAdRequestParameters())) {
                    d status = adResponse3.getStatus();
                    d dVar = d.Idle;
                    if (status == dVar) {
                        if (adResponse == null || adResponse3.getPrice() > adResponse.getPrice()) {
                            adResponse = adResponse3;
                        }
                    } else if (adResponse3.getStatus() == d.Busy) {
                        i++;
                        if (adResponse2 == null) {
                            adResponse2 = adResponse3;
                        }
                        if (i >= iC) {
                            adResponse2.expireAdRequests(null);
                            adResponse2.clearAdRequestList();
                            adResponse2.setStatus(dVar);
                            if (adResponse == null || adResponse2.getPrice() >= adResponse.getPrice()) {
                                adResponse = adResponse2;
                            }
                        }
                    }
                }
            }
            if (adResponse == null || !adRequestParameters.isPricePassedByPriceFloor(adResponse.getPrice())) {
                return null;
            }
            adResponse.setCached(true);
            adResponse.setStatus(d.Busy);
            Logger.d("AdResponseManager", (LazyValue<String>) new LazyValue() { // from class: io.bidmachine.c$$ExternalSyntheticLambda2
                @Override // io.bidmachine.utils.lazy.LazyValue
                public final Object get() {
                    return C6199c.b(adResponse);
                }
            });
            this.b.remove(adResponse);
            this.b.add(adResponse);
            return adResponse;
        }
    }
}
