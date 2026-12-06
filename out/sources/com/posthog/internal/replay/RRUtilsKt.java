package com.posthog.internal.replay;

import com.posthog.PostHog;
import com.posthog.PostHogEventName;
import com.posthog.PostHogInterface;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RRUtils.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\u0006"}, d2 = {"capture", "", "", "Lcom/posthog/internal/replay/RREvent;", "postHog", "Lcom/posthog/PostHogInterface;", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RRUtilsKt {
    public static final void capture(List<? extends RREvent> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        PostHogInterface.DefaultImpls.capture$default(PostHog.INSTANCE, PostHogEventName.SNAPSHOT.getEvent(), null, MapsKt.mutableMapOf(TuplesKt.to("$snapshot_data", list), TuplesKt.to("$snapshot_source", "mobile")), null, null, null, null, 122, null);
    }

    public static /* synthetic */ void capture$default(List list, PostHogInterface postHogInterface, int i, Object obj) {
        if ((i & 1) != 0) {
            postHogInterface = null;
        }
        capture(list, postHogInterface);
    }

    public static final void capture(List<? extends RREvent> list, PostHogInterface postHogInterface) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("$snapshot_data", list), TuplesKt.to("$snapshot_source", "mobile"));
        if (postHogInterface != null) {
            PostHogInterface.DefaultImpls.capture$default(postHogInterface, PostHogEventName.SNAPSHOT.getEvent(), null, mapMutableMapOf, null, null, null, null, 122, null);
        } else {
            capture(list);
        }
    }
}
