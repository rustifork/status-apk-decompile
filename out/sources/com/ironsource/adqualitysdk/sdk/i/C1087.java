package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import com.chartboost.sdk.ChartboostDelegate;
import com.chartboost.sdk.Model.CBError;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ỳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1087 extends ChartboostDelegate implements InterfaceC0685 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1068 f3189;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0765 f3190;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ChartboostDelegate f3191;

    public C1087(C1068 c1068, ChartboostDelegate chartboostDelegate, C0765 c0765) {
        this.f3189 = c1068;
        this.f3191 = chartboostDelegate;
        this.f3190 = c0765;
    }

    public final void didCacheInPlay(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("IDWv98krUMoQKYrg0SxYxBc44OHULXzEADWrzNMZU8Qa\n", "Y13Ohb1JP6U=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didCacheInPlay(str);
        }
    }

    public final void didCacheInterstitial(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("CEi20R2MKjs4VJPGBYsiNT9F+ccAigY1KEiy6geaICY4VL7XAI8p\n", "SyDXo2nuRVQ=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didCacheInterstitial(str);
        }
    }

    public final void didCacheMoreApps(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("aVgKT7pMOalZRC9Yoksxp15VRVmnShWnSVgOcKFcM4daQBg=\n", "KjBrPc4uVsY=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didCacheMoreApps(str);
        }
    }

    public final void didCacheRewardedVideo(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("3L9ChK625u/so2eTtrHu4euyDZKzsMrh/L9GpL+j6PL7skegs7Ds7w==\n", "n9cj9trUiYA=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didCacheRewardedVideo(str);
        }
    }

    public final void didClickInterstitial(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("aqoUwNAlQ+FatjHXyCJL712nW9bNI2/iQKEe+8ozSfxathzGzSZA\n", "KcJ1sqRHLI4=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didClickInterstitial(str);
        }
    }

    public final void didClickMoreApps(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("TKWbil91Jg98ub6dR3IuAXuo1JxCcwoMZq6RtURlLCF/vYk=\n", "D836+CsXSWA=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didClickMoreApps(str);
        }
    }

    public final void didClickRewardedVideo(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("WqoXQpYnJvVqtjJVjiAu+22nWFSLIQr2cKEdYocyKOh9pxJmiyEs9Q==\n", "GcJ2MOJFSZo=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didClickRewardedVideo(str);
        }
    }

    public final void didCloseInterstitial(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("2XANl2GvaW3pbCiAeahhY+59QoF8qUVu9WsJrHu5Y3DpbAWRfKxq\n", "mhhs5RXNBgI=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didCloseInterstitial(str);
        }
    }

    public final void didCloseMoreApps(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("A7tyKyaNNGIzp1c8Poo8bDS2PT07ixhhL6B2FD2dPkwwo2A=\n", "QNMTWVLvWw0=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didCloseMoreApps(str);
        }
    }

    public final void didCloseRewardedVideo(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("X7X+2Nu4llhvqdvPw7+eVmi4sc7Gvrpbc676+MqtmEV4uPv8xr6cWA==\n", "HN2fqq/a+Tc=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didCloseRewardedVideo(str);
        }
    }

    public final void didCompleteInterstitial(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("qsPjeJPQeNOa38Zvi9dw3Z3OrG6O1lTThNvub5PXXtKdzvB5k9tj1YjH\n", "6auCCueyF7w=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didCompleteInterstitial(str);
        }
    }

    public final void didCompleteRewardedVideo(String str, int i) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("a0FAI+I4rBFbXWU0+j+kH1xMDzX/PoARRVlNNOI/kRtfSFM18z6VF0xMTg==\n", "KCkhUZZaw34=\n"), str, Integer.valueOf(i));
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didCompleteRewardedVideo(str, i);
        }
    }

    public final void didDismissInterstitial(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("pSf8DQxdNUKVO9kaFFo9TJIqsxsRWx5ElSL0DAt2NFmDPe4LEUszTIo=\n", "5k+df3g/Wi0=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didDismissInterstitial(str);
        }
    }

    public final void didDismissMoreApps(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("NishhLmEqpAGNwSToYOingEmbpKkgoGWBi4phb6rqo0QAjCGvg==\n", "dUNA9s3mxf8=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didDismissMoreApps(str);
        }
    }

    public final void didDismissRewardedVideo(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("s39QaxglFmiDY3V8ACIeZoRyH30FIz1ug3pYah8VHHCRZVV8CBEQY5V4\n", "8BcxGWxHeQc=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didDismissRewardedVideo(str);
        }
    }

    public final void didDisplayInterstitial(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("Oa1BNDCDDJgJsWQjKIQElg6gDiIthSeeCbVMJz2oDYMft1MyLZUKlhY=\n", "esUgRkThY/c=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didDisplayInterstitial(str);
        }
    }

    public final void didDisplayMoreApps(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("dYUc6fYYWFFFmTn+7h9QX0KIU//rHnNXRZ0R+vs3WExTrA3r8Q==\n", "Nu19m4J6Nz4=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didDisplayMoreApps(str);
        }
    }

    public final void didDisplayRewardedVideo(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("MBtiboZFm1gAB0d5nkKTVgcWLXibQ7BeAANvfYt1kUASAWd5lnGdUxYc\n", "c3MDHPIn9Dc=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didDisplayRewardedVideo(str);
        }
    }

    public final void didFailToLoadInPlay(String str, CBError.CBImpressionError cBImpressionError) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("kK+00+K5Uamgs5HE+r5Zp6ei+8X/v3inuquBztq0X6KaqYXN96I=\n", "08fVoZbbPsY=\n"), str, cBImpressionError);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didFailToLoadInPlay(str, cBImpressionError);
        }
    }

    public final void didFailToLoadInterstitial(String str, CBError.CBImpressionError cBImpressionError) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("u7cDLiFN55OLqyY5OUrvnYy6TDg8S86dkbM2MxlA6ZixsRY5J1z8lYy2AzA=\n", "+N9iXFUviPw=\n"), str, cBImpressionError);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didFailToLoadInterstitial(str, cBImpressionError);
        }
    }

    public final void didFailToLoadMoreApps(String str, CBError.CBImpressionError cBImpressionError) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("16MILZb8Z9bnvy06jvtv2OCuRzuL+k7Y/ac9MK7xad3ZpBs6o+54yg==\n", "lMtpX+KeCLk=\n"), str, cBImpressionError);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didFailToLoadMoreApps(str, cBImpressionError);
        }
    }

    public final void didFailToLoadRewardedVideo(String str, CBError.CBImpressionError cBImpressionError) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("EdhaK/FZkp0hxH886V6akybVFT3sX7uTO9xvNslUnJYA1Uw491+YlgTZXzzq\n", "UrA7WYU7/fI=\n"), str, cBImpressionError);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didFailToLoadRewardedVideo(str, cBImpressionError);
        }
    }

    public final void didFailToRecordClick(String str, CBError.CBClickError cBClickError) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("s2/I1oPeuj2Dc+3Bm9myM4Rih8Ce2JMzmWv9y6XZtj2CY+rInt++\n", "8AeppPe81VI=\n"), str, cBClickError);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didFailToRecordClick(str, cBClickError);
        }
    }

    public final void didInitialize() {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("Q3kIyxDMVoZzZS3cCMteiHR0R90NynCHaWUA2AjHQ4w=\n", "ABFpuWSuOek=\n"), new Object[0]);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.didInitialize();
        }
    }

    public final void didPauseClickForConfirmation(Activity activity) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("iDK9nWGX5ki4LpiKeZDuRr8/8ot8kdlGvim5rHmc6kyNNa6sepvvTrk3vZt8muc=\n", "y1rc7xX1iSc=\n"), activity);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            try {
                chartboostDelegate.getClass().getDeclaredMethod(StringFog.decrypt("4TE2Z/H8zdvGNDtU+8/RzMY3PFH5+9Pf8TE9WQ==\n", "hVhSN5CJvr4=\n"), Activity.class).invoke(this.f3191, activity);
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean shouldDisplayInterstitial(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("GcQFDjYjFHsp2CAZLiQcdS7JSg8qLg54PugNDzItGm0TwhAZMDIPfS7FBRA=\n", "WqxkfEJBexQ=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            return chartboostDelegate.shouldDisplayInterstitial(str);
        }
        return false;
    }

    public final boolean shouldDisplayMoreApps(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("5UYRg0spuPbVWjSUUy6w+NJLXoJXJKL1wmoZgk8ntuDrQQKUfjun6g==\n", "pi5w8T9L15k=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            return chartboostDelegate.shouldDisplayMoreApps(str);
        }
        return false;
    }

    public final boolean shouldDisplayRewardedVideo(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("Vxbz76pDfX1nCtb4skR1c2AbvO62Tmd+cDr77q5Nc2tGG+X8rEV3dkIX9vix\n", "FH6Snd4hEhI=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            return chartboostDelegate.shouldDisplayRewardedVideo(str);
        }
        return false;
    }

    public final boolean shouldRequestInterstitial(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("n+eGuph9e5iv+6OtgHpzlqjqybuEcGGbuN2CuZl6Z4OV4ZOtnmxgnqjmhqQ=\n", "3I/nyOwfFPc=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            return chartboostDelegate.shouldRequestInterstitial(str);
        }
        return false;
    }

    public final boolean shouldRequestMoreApps(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("2cVHaYiiPqvp2WJ+kKU2pe7ICGiUrySo/v9DaomlIrDXwlR+vbAhtw==\n", "mq0mG/zAUcQ=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            return chartboostDelegate.shouldRequestMoreApps(str);
        }
        return false;
    }

    public final void willDisplayVideo(String str) {
        this.f3189.m10932(this, this.f3190, StringFog.decrypt("ekgWJT7kuotKVDMyJuOyhU1FWSAj6rmgUFMHOyv/g41dRRg=\n", "OSB3V0qG1eQ=\n"), str);
        ChartboostDelegate chartboostDelegate = this.f3191;
        if (chartboostDelegate != null) {
            chartboostDelegate.willDisplayVideo(str);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0685
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10773() {
        return this.f3191;
    }
}
