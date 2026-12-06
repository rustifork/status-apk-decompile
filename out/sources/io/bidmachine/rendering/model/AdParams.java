package io.bidmachine.rendering.model;

import com.facebook.react.modules.appstate.AppStateModule;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.bidmachine.rendering.internal.g;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.viewabilitytracker.model.ViewabilityTrackerParams;
import io.bidmachine.util.visibilitytracking.VisibilityParams;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b,\u0018\u00002\u00020\u0001:\u0001>Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lio/bidmachine/rendering/model/AdParams;", "", "Lio/bidmachine/rendering/model/CacheType;", "cacheType", "Ljava/util/Queue;", "Lio/bidmachine/rendering/model/AdPhaseParams;", "adPhaseParamsQueue", "Lio/bidmachine/util/viewabilitytracker/model/ViewabilityTrackerParams;", "viewabilityTrackerParams", "Lio/bidmachine/util/visibilitytracking/VisibilityParams;", "visibilityParams", "placeholderParams", "Lio/bidmachine/rendering/model/Orientation;", "orientation", "Lio/bidmachine/rendering/model/Background;", AppStateModule.APP_STATE_BACKGROUND, "Lio/bidmachine/rendering/model/WatermarkParams;", "watermarkParams", "", "", "customParams", "<init>", "(Lio/bidmachine/rendering/model/CacheType;Ljava/util/Queue;Lio/bidmachine/util/viewabilitytracker/model/ViewabilityTrackerParams;Lio/bidmachine/util/visibilitytracking/VisibilityParams;Lio/bidmachine/rendering/model/AdPhaseParams;Lio/bidmachine/rendering/model/Orientation;Lio/bidmachine/rendering/model/Background;Lio/bidmachine/rendering/model/WatermarkParams;Ljava/util/Map;)V", "key", "getCustomParam", "(Ljava/lang/String;)Ljava/lang/String;", "a", "Lio/bidmachine/rendering/model/CacheType;", "getCacheType", "()Lio/bidmachine/rendering/model/CacheType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Queue;", "getAdPhaseParamsQueue", "()Ljava/util/Queue;", "c", "Lio/bidmachine/util/viewabilitytracker/model/ViewabilityTrackerParams;", "getViewabilityTrackerParams", "()Lio/bidmachine/util/viewabilitytracker/model/ViewabilityTrackerParams;", "d", "Lio/bidmachine/util/visibilitytracking/VisibilityParams;", "getVisibilityParams", "()Lio/bidmachine/util/visibilitytracking/VisibilityParams;", "e", "Lio/bidmachine/rendering/model/AdPhaseParams;", "getPlaceholderParams", "()Lio/bidmachine/rendering/model/AdPhaseParams;", "f", "Lio/bidmachine/rendering/model/Orientation;", "getOrientation", "()Lio/bidmachine/rendering/model/Orientation;", "g", "Lio/bidmachine/rendering/model/Background;", "getBackground", "()Lio/bidmachine/rendering/model/Background;", "h", "Lio/bidmachine/rendering/model/WatermarkParams;", "getWatermarkParams", "()Lio/bidmachine/rendering/model/WatermarkParams;", "i", "Ljava/util/Map;", "getCustomParams", "()Ljava/util/Map;", "Builder", "bidmachine-android-sdk_bb_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CacheType cacheType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Queue adPhaseParamsQueue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ViewabilityTrackerParams viewabilityTrackerParams;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final VisibilityParams visibilityParams;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AdPhaseParams placeholderParams;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Orientation orientation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Background background;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final WatermarkParams watermarkParams;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Map customParams;

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u001b\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\r\u0010*\u001a\u00020)¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lio/bidmachine/rendering/model/AdParams$Builder;", "", "Lio/bidmachine/util/viewabilitytracker/model/ViewabilityTrackerParams;", "viewabilityTrackerParams", "<init>", "(Lio/bidmachine/util/viewabilitytracker/model/ViewabilityTrackerParams;)V", "Ljava/util/Queue;", "Lio/bidmachine/rendering/model/AdPhaseParams;", "adPhaseParamsQueue", "setAdPhaseParamsQueue", "(Ljava/util/Queue;)Lio/bidmachine/rendering/model/AdParams$Builder;", "adPhaseParams", "addAdPhaseParams", "(Lio/bidmachine/rendering/model/AdPhaseParams;)Lio/bidmachine/rendering/model/AdParams$Builder;", "", "", "customParams", "setCustomParams", "(Ljava/util/Map;)Lio/bidmachine/rendering/model/AdParams$Builder;", "Lio/bidmachine/rendering/model/CacheType;", "cacheType", "setCacheType", "(Lio/bidmachine/rendering/model/CacheType;)Lio/bidmachine/rendering/model/AdParams$Builder;", "placeholderParams", "setPlaceholderParams", "Lio/bidmachine/util/visibilitytracking/VisibilityParams;", "visibilityParams", "setVisibilityParams", "(Lio/bidmachine/util/visibilitytracking/VisibilityParams;)Lio/bidmachine/rendering/model/AdParams$Builder;", "Lio/bidmachine/rendering/model/Orientation;", "orientation", "setOrientation", "(Lio/bidmachine/rendering/model/Orientation;)Lio/bidmachine/rendering/model/AdParams$Builder;", "Lio/bidmachine/rendering/model/Background;", AppStateModule.APP_STATE_BACKGROUND, "setBackground", "(Lio/bidmachine/rendering/model/Background;)Lio/bidmachine/rendering/model/AdParams$Builder;", "Lio/bidmachine/rendering/model/WatermarkParams;", "watermarkParams", "setWatermarkParams", "(Lio/bidmachine/rendering/model/WatermarkParams;)Lio/bidmachine/rendering/model/AdParams$Builder;", "Lio/bidmachine/rendering/model/AdParams;", "build", "()Lio/bidmachine/rendering/model/AdParams;", "a", "Lio/bidmachine/util/viewabilitytracker/model/ViewabilityTrackerParams;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Queue;", "", "c", "Ljava/util/Map;", "d", "Lio/bidmachine/rendering/model/CacheType;", "e", "Lio/bidmachine/rendering/model/AdPhaseParams;", "f", "Lio/bidmachine/util/visibilitytracking/VisibilityParams;", "g", "Lio/bidmachine/rendering/model/Orientation;", "h", "Lio/bidmachine/rendering/model/Background;", "i", "Lio/bidmachine/rendering/model/WatermarkParams;", "bidmachine-android-sdk_bb_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ViewabilityTrackerParams viewabilityTrackerParams;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Queue adPhaseParamsQueue;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Map customParams;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private CacheType cacheType;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private AdPhaseParams placeholderParams;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private VisibilityParams visibilityParams;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private Orientation orientation;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private Background background;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private WatermarkParams watermarkParams;

        public Builder(ViewabilityTrackerParams viewabilityTrackerParams) {
            Intrinsics.checkNotNullParameter(viewabilityTrackerParams, "viewabilityTrackerParams");
            this.viewabilityTrackerParams = viewabilityTrackerParams;
            this.adPhaseParamsQueue = new LinkedList();
            this.customParams = new HashMap();
        }

        public final Builder addAdPhaseParams(AdPhaseParams adPhaseParams) {
            Intrinsics.checkNotNullParameter(adPhaseParams, "adPhaseParams");
            this.adPhaseParamsQueue.add(adPhaseParams);
            return this;
        }

        public final AdParams build() {
            Background background = this.background;
            CacheType cacheTypeB = this.cacheType;
            if (cacheTypeB == null) {
                cacheTypeB = g.f11056a.b();
            }
            CacheType cacheType = cacheTypeB;
            Queue queue = this.adPhaseParamsQueue;
            ViewabilityTrackerParams viewabilityTrackerParams = this.viewabilityTrackerParams;
            VisibilityParams visibilityParams = this.visibilityParams;
            if (visibilityParams == null) {
                visibilityParams = VisibilityParams.INSTANCE.getDefault();
            }
            return new AdParams(cacheType, queue, viewabilityTrackerParams, visibilityParams, this.placeholderParams, this.orientation, background, this.watermarkParams, this.customParams);
        }

        public final Builder setAdPhaseParamsQueue(Queue<AdPhaseParams> adPhaseParamsQueue) {
            UtilsKt.setSafely(this.adPhaseParamsQueue, adPhaseParamsQueue);
            return this;
        }

        public final Builder setBackground(Background background) {
            this.background = background;
            return this;
        }

        public final Builder setCacheType(CacheType cacheType) {
            Intrinsics.checkNotNullParameter(cacheType, "cacheType");
            this.cacheType = cacheType;
            return this;
        }

        public final Builder setCustomParams(Map<String, String> customParams) {
            UtilsKt.setSafely(this.customParams, customParams);
            return this;
        }

        public final Builder setOrientation(Orientation orientation) {
            this.orientation = orientation;
            return this;
        }

        public final Builder setPlaceholderParams(AdPhaseParams placeholderParams) {
            this.placeholderParams = placeholderParams;
            return this;
        }

        public final Builder setVisibilityParams(VisibilityParams visibilityParams) {
            this.visibilityParams = visibilityParams;
            return this;
        }

        public final Builder setWatermarkParams(WatermarkParams watermarkParams) {
            this.watermarkParams = watermarkParams;
            return this;
        }
    }

    public AdParams(CacheType cacheType, Queue<AdPhaseParams> adPhaseParamsQueue, ViewabilityTrackerParams viewabilityTrackerParams, VisibilityParams visibilityParams, AdPhaseParams adPhaseParams, Orientation orientation, Background background, WatermarkParams watermarkParams, Map<String, String> customParams) {
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(adPhaseParamsQueue, "adPhaseParamsQueue");
        Intrinsics.checkNotNullParameter(viewabilityTrackerParams, "viewabilityTrackerParams");
        Intrinsics.checkNotNullParameter(visibilityParams, "visibilityParams");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        this.cacheType = cacheType;
        this.adPhaseParamsQueue = adPhaseParamsQueue;
        this.viewabilityTrackerParams = viewabilityTrackerParams;
        this.visibilityParams = visibilityParams;
        this.placeholderParams = adPhaseParams;
        this.orientation = orientation;
        this.background = background;
        this.watermarkParams = watermarkParams;
        this.customParams = customParams;
    }

    public final Queue<AdPhaseParams> getAdPhaseParamsQueue() {
        return this.adPhaseParamsQueue;
    }

    public final Background getBackground() {
        return this.background;
    }

    public final CacheType getCacheType() {
        return this.cacheType;
    }

    public final String getCustomParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) this.customParams.get(key);
    }

    public final Map<String, String> getCustomParams() {
        return this.customParams;
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final AdPhaseParams getPlaceholderParams() {
        return this.placeholderParams;
    }

    public final ViewabilityTrackerParams getViewabilityTrackerParams() {
        return this.viewabilityTrackerParams;
    }

    public final VisibilityParams getVisibilityParams() {
        return this.visibilityParams;
    }

    public final WatermarkParams getWatermarkParams() {
        return this.watermarkParams;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AdParams(CacheType cacheType, Queue queue, ViewabilityTrackerParams viewabilityTrackerParams, VisibilityParams visibilityParams, AdPhaseParams adPhaseParams, Orientation orientation, Background background, WatermarkParams watermarkParams, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Map map2;
        WatermarkParams watermarkParams2;
        adPhaseParams = (i & 16) != 0 ? null : adPhaseParams;
        orientation = (i & 32) != 0 ? null : orientation;
        background = (i & 64) != 0 ? null : background;
        if ((i & 128) != 0) {
            map2 = map;
            watermarkParams2 = null;
        } else {
            map2 = map;
            watermarkParams2 = watermarkParams;
        }
        this(cacheType, queue, viewabilityTrackerParams, visibilityParams, adPhaseParams, orientation, background, watermarkParams2, map2);
    }
}
