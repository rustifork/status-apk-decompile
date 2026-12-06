package com.posthog.internal.replay;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RRIncrementalMutationData.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/posthog/internal/replay/RRIncrementalMutationData;", "", "adds", "", "Lcom/posthog/internal/replay/RRMutatedNode;", "removes", "Lcom/posthog/internal/replay/RRRemovedNode;", "updates", "source", "Lcom/posthog/internal/replay/RRIncrementalSource;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/posthog/internal/replay/RRIncrementalSource;)V", "getAdds", "()Ljava/util/List;", "getRemoves", "getUpdates", "getSource", "()Lcom/posthog/internal/replay/RRIncrementalSource;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RRIncrementalMutationData {
    private final List<RRMutatedNode> adds;
    private final List<RRRemovedNode> removes;
    private final RRIncrementalSource source;
    private final List<RRMutatedNode> updates;

    public RRIncrementalMutationData() {
        this(null, null, null, null, 15, null);
    }

    public RRIncrementalMutationData(List<RRMutatedNode> list, List<RRRemovedNode> list2, List<RRMutatedNode> list3, RRIncrementalSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.adds = list;
        this.removes = list2;
        this.updates = list3;
        this.source = source;
    }

    public final List<RRMutatedNode> getAdds() {
        return this.adds;
    }

    public final List<RRRemovedNode> getRemoves() {
        return this.removes;
    }

    public final List<RRMutatedNode> getUpdates() {
        return this.updates;
    }

    public /* synthetic */ RRIncrementalMutationData(List list, List list2, List list3, RRIncrementalSource rRIncrementalSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : list3, (i & 8) != 0 ? RRIncrementalSource.Mutation : rRIncrementalSource);
    }

    public final RRIncrementalSource getSource() {
        return this.source;
    }
}
