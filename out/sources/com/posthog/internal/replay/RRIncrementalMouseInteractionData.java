package com.posthog.internal.replay;

import io.bidmachine.iab.vast.tags.VastAttributes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RRIncrementalMouseInteractionData.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/posthog/internal/replay/RRIncrementalMouseInteractionData;", "", "id", "", "type", "Lcom/posthog/internal/replay/RRMouseInteraction;", VastAttributes.HORIZONTAL_POSITION, VastAttributes.VERTICAL_POSITION, "source", "Lcom/posthog/internal/replay/RRIncrementalSource;", "pointerType", "positions", "", "Lcom/posthog/internal/replay/RRMousePosition;", "<init>", "(ILcom/posthog/internal/replay/RRMouseInteraction;IILcom/posthog/internal/replay/RRIncrementalSource;ILjava/util/List;)V", "getId", "()I", "getType", "()Lcom/posthog/internal/replay/RRMouseInteraction;", "getX", "getY", "getSource", "()Lcom/posthog/internal/replay/RRIncrementalSource;", "getPointerType", "getPositions", "()Ljava/util/List;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RRIncrementalMouseInteractionData {
    private final int id;
    private final int pointerType;
    private final List<RRMousePosition> positions;
    private final RRIncrementalSource source;
    private final RRMouseInteraction type;
    private final int x;
    private final int y;

    public RRIncrementalMouseInteractionData(int i, RRMouseInteraction type, int i2, int i3, RRIncrementalSource source, int i4, List<RRMousePosition> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(source, "source");
        this.id = i;
        this.type = type;
        this.x = i2;
        this.y = i3;
        this.source = source;
        this.pointerType = i4;
        this.positions = list;
    }

    public final int getId() {
        return this.id;
    }

    public final RRMouseInteraction getType() {
        return this.type;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public /* synthetic */ RRIncrementalMouseInteractionData(int i, RRMouseInteraction rRMouseInteraction, int i2, int i3, RRIncrementalSource rRIncrementalSource, int i4, List list, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, rRMouseInteraction, i2, i3, (i5 & 16) != 0 ? RRIncrementalSource.MouseInteraction : rRIncrementalSource, (i5 & 32) != 0 ? 2 : i4, (i5 & 64) != 0 ? null : list);
    }

    public final RRIncrementalSource getSource() {
        return this.source;
    }

    public final int getPointerType() {
        return this.pointerType;
    }

    public final List<RRMousePosition> getPositions() {
        return this.positions;
    }
}
