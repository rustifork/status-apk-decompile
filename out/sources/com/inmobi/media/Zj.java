package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.MainLink;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Zj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f6315a;
    public final MainLink b;
    public final List c;

    public Zj(LinkedHashMap assetIdToLinkMap, MainLink mainLink, List responseClickTrackers) {
        Intrinsics.checkNotNullParameter(assetIdToLinkMap, "assetIdToLinkMap");
        Intrinsics.checkNotNullParameter(responseClickTrackers, "responseClickTrackers");
        this.f6315a = assetIdToLinkMap;
        this.b = mainLink;
        this.c = responseClickTrackers;
    }
}
