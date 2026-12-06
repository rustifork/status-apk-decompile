package com.posthog.internal.replay;

import io.bidmachine.iab.vast.tags.VastAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RRMousePosition.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/posthog/internal/replay/RRMousePosition;", "", VastAttributes.HORIZONTAL_POSITION, "", VastAttributes.VERTICAL_POSITION, "id", "timeOffset", "", "<init>", "(IIILjava/lang/Long;)V", "getX", "()I", "getY", "getId", "getTimeOffset", "()Ljava/lang/Long;", "Ljava/lang/Long;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RRMousePosition {
    private final int id;
    private final Long timeOffset;
    private final int x;
    private final int y;

    public RRMousePosition(int i, int i2, int i3, Long l) {
        this.x = i;
        this.y = i2;
        this.id = i3;
        this.timeOffset = l;
    }

    public /* synthetic */ RRMousePosition(int i, int i2, int i3, Long l, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, (i4 & 8) != 0 ? null : l);
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final int getId() {
        return this.id;
    }

    public final Long getTimeOffset() {
        return this.timeOffset;
    }
}
