package com.facebook.ads.redexgen.core;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7Y {
    public static String[] A06 = {"jkVScMAnmSDw5NjtFKaMDw93YHVTZfVV", "X8vR6FaiUrrVUV4OyPqbjTz4nTbdT", "DJqg7VUdCo9q2ysxPrWS1RTdTLsj", "4FrbkvGGO58oIWN02YSUZA4iQkwc41Il", "lEgbsVLzgPUjgc1", "ISDPu1y88m9uUW9z", "L6djBwtYOA2bka2PQ69EdZLSIG4ne", "x8MPEelqUvAzBLNZGFUUNdgpeh0HUacA"};
    public C4061mL A00;
    public C4061mL A01;
    public C4061mL A02;
    public AbstractC2681Am<C4061mL> A03 = AbstractC2681Am.A03();
    public AbstractC4085mj<C4061mL, Timeline> A04 = AbstractC4085mj.A04();
    public final C4185oN A05;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4061mL A00(InterfaceC24992z interfaceC24992z, AbstractC2681Am<C4061mL> abstractC2681Am, C4061mL c4061mL, C4185oN c4185oN) {
        int iA07;
        Timeline timelineA7Y = interfaceC24992z.A7Y();
        int iA7U = interfaceC24992z.A7U();
        Object objA0M = timelineA7Y.A0N() ? null : timelineA7Y.A0M(iA7U);
        if (!interfaceC24992z.AAU()) {
            boolean zA0N = timelineA7Y.A0N();
            String[] strArr = A06;
            if (strArr[7].charAt(14) != strArr[3].charAt(14)) {
                throw new RuntimeException();
            }
            A06[6] = "fPIpfte6042F2VeKOBsTFTkNJVxhR";
            iA07 = zA0N ? -1 : timelineA7Y.A0H(iA7U, c4185oN).A07(AbstractC25264a.A0O(interfaceC24992z.A7W()) - c4185oN.A0C());
        }
        for (int i = 0; i < abstractC2681Am.size(); i++) {
            C4061mL c4061mL2 = abstractC2681Am.get(i);
            if (A04(c4061mL2, objA0M, interfaceC24992z.AAU(), interfaceC24992z.A7Q(), interfaceC24992z.A7R(), iA07)) {
                return c4061mL2;
            }
        }
        if (abstractC2681Am.isEmpty() && c4061mL != null) {
            if (A04(c4061mL, objA0M, interfaceC24992z.AAU(), interfaceC24992z.A7Q(), interfaceC24992z.A7R(), iA07)) {
                return c4061mL;
            }
        }
        return null;
    }

    public C7Y(C4185oN c4185oN) {
        this.A05 = c4185oN;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mh != com.google.common.collect.ImmutableMap$Builder<com.facebook.ads.androidx.media3.exoplayer.source.MediaSource$MediaPeriodId, com.facebook.ads.androidx.media3.common.Timeline> */
    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "builder of ImmutableMap should be a buildOrThrow")
    private void A02(Timeline timeline) {
        C4083mh<C4061mL, Timeline> c4083mhA03 = AbstractC4085mj.A03();
        if (this.A03.isEmpty()) {
            A03(c4083mhA03, this.A01, timeline);
            C4061mL c4061mL = this.A02;
            C4061mL c4061mL2 = this.A01;
            if (A06[4].length() == 25) {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[2] = "UxUdIKnoAyUMpq9t4QIr4fpxRPT3";
            strArr[1] = "6BCX8szW2uTmGViuSf00Yq1AObOIr";
            if (!BX.A01(c4061mL, c4061mL2)) {
                A03(c4083mhA03, this.A02, timeline);
            }
            if (!BX.A01(this.A00, this.A01) && !BX.A01(this.A00, this.A02)) {
                A03(c4083mhA03, this.A00, timeline);
            }
        } else {
            for (int i = 0; i < this.A03.size(); i++) {
                A03(c4083mhA03, this.A03.get(i), timeline);
            }
            if (!this.A03.contains(this.A00)) {
                A03(c4083mhA03, this.A00, timeline);
            }
        }
        this.A04 = c4083mhA03.A07();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mh != com.google.common.collect.ImmutableMap$Builder<com.facebook.ads.androidx.media3.exoplayer.source.MediaSource$MediaPeriodId, com.facebook.ads.androidx.media3.common.Timeline> */
    private void A03(C4083mh<C4061mL, Timeline> c4083mh, C4061mL c4061mL, Timeline timeline) {
        if (c4061mL == null) {
            return;
        }
        if (timeline.A0A(c4061mL.A04) != -1) {
            c4083mh.A05(c4061mL, timeline);
            return;
        }
        Timeline existingTimeline = this.A04.get(c4061mL);
        if (existingTimeline == null) {
            return;
        }
        c4083mh.A05(c4061mL, existingTimeline);
    }

    public static boolean A04(C4061mL c4061mL, Object obj, boolean z, int i, int i2, int i3) {
        if (c4061mL.A04.equals(obj)) {
            return (z && c4061mL.A00 == i && c4061mL.A01 == i2) || (!z && c4061mL.A00 == -1 && c4061mL.A02 == i3);
        }
        return false;
    }

    public final Timeline A05(C4061mL c4061mL) {
        return this.A04.get(c4061mL);
    }

    public final C4061mL A06() {
        return this.A00;
    }

    public final void A07(InterfaceC24992z interfaceC24992z) {
        this.A00 = A00(interfaceC24992z, this.A03, this.A01, this.A05);
        A02(interfaceC24992z.A7Y());
    }
}
