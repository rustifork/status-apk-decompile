package io.bidmachine.rendering.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/bidmachine/rendering/model/Resource;", "", "Lio/bidmachine/rendering/model/ResourceSource;", "source", "<init>", "(Lio/bidmachine/rendering/model/ResourceSource;)V", "a", "Lio/bidmachine/rendering/model/ResourceSource;", "getSource", "()Lio/bidmachine/rendering/model/ResourceSource;", "bidmachine-android-sdk_bb_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Resource {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ResourceSource source;

    public Resource(ResourceSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
    }

    public final ResourceSource getSource() {
        return this.source;
    }
}
