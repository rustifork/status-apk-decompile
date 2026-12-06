package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.Image;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: renamed from: com.inmobi.media.ll, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4647ll implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6559a;

    public C4647ll(int i) {
        this.f6559a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(((Image) obj).getWidth() - this.f6559a)), Integer.valueOf(Math.abs(((Image) obj2).getWidth() - this.f6559a)));
    }
}
