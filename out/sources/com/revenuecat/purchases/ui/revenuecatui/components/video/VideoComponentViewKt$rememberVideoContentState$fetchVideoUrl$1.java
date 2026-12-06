package com.revenuecat.purchases.ui.revenuecatui.components.video;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VideoComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.components.video.VideoComponentViewKt", f = "VideoComponentView.kt", i = {0, 0}, l = {171}, m = "rememberVideoContentState$fetchVideoUrl", n = {"$videoUrls", "videoUrl$delegate"}, s = {"L$0", "L$1"})
final class VideoComponentViewKt$rememberVideoContentState$fetchVideoUrl$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    VideoComponentViewKt$rememberVideoContentState$fetchVideoUrl$1(Continuation<? super VideoComponentViewKt$rememberVideoContentState$fetchVideoUrl$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return VideoComponentViewKt.rememberVideoContentState$fetchVideoUrl(null, null, null, false, this);
    }
}
