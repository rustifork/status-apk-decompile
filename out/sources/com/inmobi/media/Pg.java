package com.inmobi.media;

import android.graphics.Bitmap;
import com.squareup.picasso.Transformation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Pg implements Transformation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap.Config f6098a;

    public Pg(Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f6098a = config;
    }

    @Override // com.squareup.picasso.Transformation
    public final String key() {
        return "config(" + this.f6098a + ")";
    }

    @Override // com.squareup.picasso.Transformation
    public final Bitmap transform(Bitmap source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Bitmap bitmapCopy = source.copy(this.f6098a, false);
        source.recycle();
        Intrinsics.checkNotNull(bitmapCopy);
        return bitmapCopy;
    }
}
