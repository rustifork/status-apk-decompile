package io.bidmachine;

import android.util.Pair;
import io.bidmachine.internal.InterfaceC6206a;
import io.bidmachine.internal.InterfaceC6214i;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lio/bidmachine/AdResponseCacheParamsAdapter;", "Lio/bidmachine/internal/i;", "Lio/bidmachine/AdResponse;", "Lio/bidmachine/internal/a;", "cacheParamsAccessor", "<init>", "(Lio/bidmachine/internal/a;)V", "input", "", "", "", "getCacheParams", "(Lio/bidmachine/AdResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/bidmachine/internal/a;", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdResponseCacheParamsAdapter implements InterfaceC6214i {
    private final InterfaceC6206a cacheParamsAccessor;

    public AdResponseCacheParamsAdapter(InterfaceC6206a cacheParamsAccessor) {
        Intrinsics.checkNotNullParameter(cacheParamsAccessor, "cacheParamsAccessor");
        this.cacheParamsAccessor = cacheParamsAccessor;
    }

    @Override // io.bidmachine.internal.InterfaceC6214i
    public /* bridge */ /* synthetic */ Object getCacheParams(Object obj, Continuation continuation) {
        return getCacheParams((AdResponse) obj, (Continuation<? super Map<String, ? extends Object>>) continuation);
    }

    public Object getCacheParams(AdResponse adResponse, Continuation<? super Map<String, ? extends Object>> continuation) {
        try {
            InterfaceC6206a interfaceC6206a = this.cacheParamsAccessor;
            AdRequestParameters adRequestParameters = adResponse.getAdRequestParameters();
            Intrinsics.checkNotNullExpressionValue(adRequestParameters, "adRequestParameters");
            List<Pair> listA = interfaceC6206a.a(adRequestParameters);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
            for (Pair pair : listA) {
                arrayList.add(MapsKt.mapOf(TuplesKt.to("price", pair.first), TuplesKt.to("request_id", pair.second)));
            }
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            String responseId = adResponse.responseId;
            Intrinsics.checkNotNullExpressionValue(responseId, "responseId");
            mapCreateMapBuilder.put("request_id", responseId);
            mapCreateMapBuilder.put("is_bid_cached", Boxing.boxBoolean(adResponse.isCached()));
            mapCreateMapBuilder.put("price", Boxing.boxDouble(adResponse.getPrice()));
            if (!arrayList.isEmpty()) {
                mapCreateMapBuilder.put("cache", arrayList);
            }
            return MapsKt.mapOf(TuplesKt.to("ad_response_cache", MapsKt.build(mapCreateMapBuilder)));
        } catch (Exception unused) {
            return MapsKt.emptyMap();
        }
    }
}
