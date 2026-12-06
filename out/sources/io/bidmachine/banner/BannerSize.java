package io.bidmachine.banner;

import androidx.recyclerview.widget.ItemTouchHelper;
import io.bidmachine.BannerAdSize;
import org.bouncycastle.pqc.crypto.crystals.dilithium.DilithiumEngine;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated(since = "3.5.0")
public enum BannerSize {
    Size_320x50(DilithiumEngine.DilithiumPolyT1PackedBytes, 50),
    Size_300x250(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION),
    Size_728x90(728, 90);

    public final int height;
    public final int width;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10569a;

        static {
            int[] iArr = new int[BannerSize.values().length];
            f10569a = iArr;
            try {
                iArr[BannerSize.Size_300x250.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10569a[BannerSize.Size_728x90.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    BannerSize(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public static BannerSize fromBannerAdSize(BannerAdSize bannerAdSize) {
        return bannerAdSize.equals(BannerAdSize.Leaderboard) ? Size_728x90 : bannerAdSize.equals(BannerAdSize.MediumRectangle) ? Size_300x250 : Size_320x50;
    }

    public static BannerAdSize toBannerAdSize(BannerSize bannerSize) {
        int i = a.f10569a[bannerSize.ordinal()];
        return i != 1 ? i != 2 ? BannerAdSize.Banner : BannerAdSize.Leaderboard : BannerAdSize.MediumRectangle;
    }
}
