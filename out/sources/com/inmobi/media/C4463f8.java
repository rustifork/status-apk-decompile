package com.inmobi.media;

import com.inmobi.media.videoPlayer.model.VideoViewPosition;

/* JADX INFO: renamed from: com.inmobi.media.f8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4463f8 implements Cg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4803r8 f6429a;

    public C4463f8(C4803r8 c4803r8) {
        this.f6429a = c4803r8;
    }

    @Override // com.inmobi.media.Cg
    public final void a(int i, int i2, int i3, int i4) {
        C4803r8 c4803r8 = this.f6429a;
        c4803r8.u = new Mo(i, i2, i3, i4);
        VideoViewPosition videoViewPosition = new VideoViewPosition();
        videoViewPosition.setX(AbstractC4487g4.a(c4803r8.u.f6039a));
        videoViewPosition.setY(AbstractC4487g4.a(c4803r8.u.b));
        videoViewPosition.setWidth(AbstractC4487g4.a(c4803r8.u.c));
        videoViewPosition.setHeight(AbstractC4487g4.a(c4803r8.u.d));
        c4803r8.a(new D8(videoViewPosition));
        c4803r8.a();
    }
}
