package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import net.pubnative.lite.sdk.vpaid.PlayerInfo;
import net.pubnative.lite.sdk.vpaid.VideoAdListener;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ⅼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1144 extends VideoAdListener implements InterfaceC0685 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1023 f3379;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0765 f3380;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final VideoAdListener f3381;

    public C1144(C1023 c1023, VideoAdListener videoAdListener, C0765 c0765) {
        this.f3379 = c1023;
        this.f3381 = videoAdListener;
        this.f3380 = c0765;
    }

    public final void onAdClicked() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("Zf85h+DSdAJa5SmH4fZiYFz4HIbM/3ktWPM5\n", "M5Zd4o+TEE4=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onAdClicked();
        }
    }

    public final void onAdCustomEndCardFound() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("koy+aepC/6ytlq5p62bpzquLm2jGduiUq4ifYuFA+pKgo7V562c=\n", "xOXaDIUDm+A=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onAdCustomEndCardFound();
        }
    }

    public final void onAdDidReachEnd() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("R8vLw0ivHCN40dvDSYsKQX7M7sJjhxw9dMPMzmKAHA==\n", "EaKvpifueG8=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onAdDidReachEnd();
        }
    }

    public final void onAdDismissed() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("07JajBQGmlnsqEqMFSKMO+q1f40/Lo147KhNjB8=\n", "hds+6XtH/hU=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onAdDismissed();
        }
    }

    public final void onAdExpired() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("w4l8GJcgMr38k2wYlgQk3/qOWRm9GSaY54V8\n", "leAYffhhVvE=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onAdExpired();
        }
    }

    public final void onAdLoadFail(PlayerInfo playerInfo) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("I1I5gZj0uTAcSCmBmdCvUhpVHIC72rwYM1o0iA==\n", "dTtd5Pe13Xw=\n"), playerInfo);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onAdLoadFail(playerInfo);
        }
    }

    public final void onAdLoadSuccess() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("AJYe5T9mbrQ/jA7lPkJ41jmRO+QcSGucBYoZ4zVUeQ==\n", "Vv96gFAnCvg=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onAdLoadSuccess();
        }
    }

    public final void onAdSkipped() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("iB/bD7eNFli3BcsPtqkAOrEY/g6LpxtkrhPb\n", "3na/atjMchQ=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onAdSkipped();
        }
    }

    public final void onAdStarted() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("2Nu7SLQWcvfnwatItTJkleHcnkmII3fJ+te7\n", "jrLfLdtXFrs=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onAdStarted();
        }
    }

    public final void onCustomCTACLick(boolean z) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("28KXDz1ekC/k2IcPPHqGTeLFsB8ha5sOzv+yKR52lwg=\n", "javzalIf9GM=\n"), Boolean.valueOf(z));
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onCustomCTACLick(z);
        }
    }

    public final void onCustomCTALoadFail() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("iDUyjc6DfOu3LyKNz6dqibEyFZ3StnfKnQgXpM6jfOG/NTo=\n", "3lxW6KHCGKc=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onCustomCTALoadFail();
        }
    }

    public final void onCustomCTAShow() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("3SCFzeSpeLTiOpXN5Y1u1uQnot34nHOVyB2g++OHaw==\n", "i0nhqIvoHPg=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onCustomCTAShow();
        }
    }

    public final void onCustomEndCardClick(String str) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("I0GJfxdbmLQcW5l/Fn+O1hpGrm8LbpOVMEaJWRlomLsZQY5x\n", "dSjtGnga/Pg=\n"), str);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onCustomEndCardClick(str);
        }
    }

    public final void onCustomEndCardShow(String str) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("BNPpb0Z0Ayo7yflvR1AVSD3Uzn9aQQgLF9TpSUhHAzU61fo=\n", "UrqNCik1Z2Y=\n"), str);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onCustomEndCardShow(str);
        }
    }

    public final void onDefaultEndCardClick(String str) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("kGfw96eTw7uvfeD3prfV2alg0Peus9Kbskv69ouz1ZOFYv3xow==\n", "xg6UksjSp/c=\n"), str);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onDefaultEndCardClick(str);
        }
    }

    public final void onDefaultEndCardShow(String str) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("WLZGA42ZGKxnrFYDjL0OzmGxZgOEuQmMeppMAqG5DoRdt00R\n", "Dt8iZuLYfOA=\n"), str);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onDefaultEndCardShow(str);
        }
    }

    public final void onEndCardClosed(Boolean bool) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("5Mj3zZPMD9jb0ufNkugZut3P1saYzgrm1uL/x4/oDw==\n", "sqGTqPyNa5Q=\n"), bool);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onEndCardClosed(bool);
        }
    }

    public final void onEndCardLoadFail(Boolean bool) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("lTYBddHD+JmqLBF10Ofu+6wxIH7awf2npxMKcdrE/byv\n", "w19lEL6CnNU=\n"), bool);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onEndCardLoadFail(bool);
        }
    }

    public final void onEndCardLoadSuccess(Boolean bool) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("VvaUeBYv0VBp7IR4FwvHMm/xtXMdLdRuZNOffB09wH9j+oNu\n", "AJ/wHXlutRw=\n"), bool);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onEndCardLoadSuccess(bool);
        }
    }

    public final void onEndCardSkipped(Boolean bool) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("x0Ss6msln6f4XrzqagGJxf5DjeFgJ5qZ9X6j5nQUno8=\n", "kS3IjwRk++s=\n"), bool);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onEndCardSkipped(bool);
        }
    }

    public final void onLeaveApp() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("NFxEeAHk9OELRlR4AMDigw1bbHgP0/XsEkU=\n", "YjUgHW6lkK0=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onLeaveApp();
        }
    }

    public final void onReplay() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("o7RwD1tV8eecrmAPWnHnhZqzRg9EePTS\n", "9d0UajQUlas=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onReplay();
        }
    }

    public final void onReplayFinish() {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("jykh/8xk5AWwMzH/zUDyZ7YuF//TSeEwnykr89BN\n", "2UBFmqMlgEk=\n"), new Object[0]);
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onReplayFinish();
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0685
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10773() {
        return this.f3381;
    }

    public final void onAdDismissed(int i) {
        this.f3379.m10932(this, this.f3380, StringFog.decrypt("4q5AgLd2sArdtFCAtlKmaNupZYGcXqcr3bRXgLxgvTLcl1aKv0WxNcc=\n", "tMck5dg31EY=\n"), Integer.valueOf(i));
        VideoAdListener videoAdListener = this.f3381;
        if (videoAdListener != null) {
            videoAdListener.onAdDismissed(i);
        }
    }
}
