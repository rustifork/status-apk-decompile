package com.facebook.ads.redexgen.core;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C25876j extends AbstractC3700g0 {
    public static TimeInterpolator A0B;
    public static String[] A0C = {CampaignEx.CLICKMODE_ON, "w4FteHoxEZNBcBknXysU1QdwgOlgu", "XTfmSewcFvVIPqcU8HiF2JwhBroc2", "gTOT0dcLAsFp3JXaujmr6eSvv", "MioH3rC6822UBFONR3LUPujrkCbYq", "9Rk7JcSITmrZ17kamSQ7i6v9RKdnt", "plmSW6Ql", "PR6dCqey"};
    public ArrayList<AbstractC3084Qg> A0A = new ArrayList<>();
    public ArrayList<AbstractC3084Qg> A07 = new ArrayList<>();
    public ArrayList<C3074Pw> A09 = new ArrayList<>();
    public ArrayList<C3073Pv> A08 = new ArrayList<>();
    public ArrayList<ArrayList<AbstractC3084Qg>> A01 = new ArrayList<>();
    public ArrayList<ArrayList<C3074Pw>> A05 = new ArrayList<>();
    public ArrayList<ArrayList<C3073Pv>> A03 = new ArrayList<>();
    public ArrayList<AbstractC3084Qg> A00 = new ArrayList<>();
    public ArrayList<AbstractC3084Qg> A04 = new ArrayList<>();
    public ArrayList<AbstractC3084Qg> A06 = new ArrayList<>();
    public ArrayList<AbstractC3084Qg> A02 = new ArrayList<>();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.QK
    public final void A0H() {
        int size;
        for (int size2 = this.A09.size() - 1; size2 >= 0; size2--) {
            C3074Pw c3074Pw = this.A09.get(size2);
            View view = c3074Pw.A04.A0H;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            A0U(c3074Pw.A04);
            this.A09.remove(size2);
        }
        for (int size3 = this.A0A.size() - 1; size3 >= 0; size3--) {
            A0V(this.A0A.get(size3));
            this.A0A.remove(size3);
        }
        for (int size4 = this.A07.size() - 1; size4 >= 0; size4--) {
            AbstractC3084Qg abstractC3084Qg = this.A07.get(size4);
            abstractC3084Qg.A0H.setAlpha(1.0f);
            A0T(abstractC3084Qg);
            this.A07.remove(size4);
        }
        for (int size5 = this.A08.size() - 1; size5 >= 0; size5--) {
            ArrayList<C3073Pv> arrayList = this.A08;
            String[] strArr = A0C;
            if (strArr[0].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[4] = "IUveBZzBDFrSzC13ImzzVKkvQDdr2";
            strArr2[5] = "sCoWws78k8eiD0jPt8s7ggXNZv987";
            A00(arrayList.get(size5));
        }
        this.A08.clear();
        if (A0M()) {
            for (int size6 = this.A05.size() - 1; size6 >= 0; size6--) {
                ArrayList<C3074Pw> arrayList2 = this.A05.get(size6);
                for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                    C3074Pw c3074Pw2 = arrayList2.get(size7);
                    View view2 = c3074Pw2.A04.A0H;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    A0U(c3074Pw2.A04);
                    arrayList2.remove(size7);
                    if (arrayList2.isEmpty()) {
                        this.A05.remove(arrayList2);
                    }
                }
            }
            for (int size8 = this.A01.size() - 1; size8 >= 0; size8--) {
                ArrayList<AbstractC3084Qg> arrayList3 = this.A01.get(size8);
                for (int size9 = arrayList3.size() - 1; size9 >= 0; size9--) {
                    AbstractC3084Qg abstractC3084Qg2 = arrayList3.get(size9);
                    abstractC3084Qg2.A0H.setAlpha(1.0f);
                    A0T(abstractC3084Qg2);
                    arrayList3.remove(size9);
                    if (arrayList3.isEmpty()) {
                        ArrayList<ArrayList<AbstractC3084Qg>> arrayList4 = this.A01;
                        String[] strArr3 = A0C;
                        if (strArr3[0].length() != strArr3[3].length()) {
                            String[] strArr4 = A0C;
                            strArr4[7] = "VBPMrKBD";
                            strArr4[6] = "WZFlfD4M";
                            arrayList4.remove(arrayList3);
                        } else {
                            arrayList4.remove(arrayList3);
                        }
                    }
                }
            }
            ArrayList<ArrayList<C3073Pv>> arrayList5 = this.A03;
            String[] strArr5 = A0C;
            if (strArr5[7].length() != strArr5[6].length()) {
                size = arrayList5.size() - 1;
            } else {
                String[] strArr6 = A0C;
                strArr6[2] = "1rfkrkAxI3SWkdgenr27gUX73o6p1";
                strArr6[1] = "SSeA7srmTqf1oxxrlzMYS1BTDHSjo";
                size = arrayList5.size() - 1;
            }
            while (size >= 0) {
                ArrayList<C3073Pv> arrayList6 = this.A03.get(size);
                for (int size10 = arrayList6.size() - 1; size10 >= 0; size10--) {
                    A00(arrayList6.get(size10));
                    if (arrayList6.isEmpty()) {
                        this.A03.remove(arrayList6);
                    }
                }
                size--;
            }
            A03(this.A06);
            A03(this.A04);
            A03(this.A00);
            A03(this.A02);
            A0G();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.AbstractC3700g0
    public final boolean A0Z(AbstractC3084Qg abstractC3084Qg, int i, int i2, int i3, int i4) {
        View view = abstractC3084Qg.A0H;
        int translationX = i + ((int) abstractC3084Qg.A0H.getTranslationX());
        int translationY = i2 + ((int) abstractC3084Qg.A0H.getTranslationY());
        A02(abstractC3084Qg);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            A0U(abstractC3084Qg);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.A09.add(new C3074Pw(abstractC3084Qg, translationX, translationY, i3, i4));
        return true;
    }

    private void A00(C3073Pv c3073Pv) {
        if (c3073Pv.A05 != null) {
            A05(c3073Pv, c3073Pv.A05);
        }
        if (c3073Pv.A04 != null) {
            A05(c3073Pv, c3073Pv.A04);
        }
    }

    private void A01(AbstractC3084Qg abstractC3084Qg) {
        View view = abstractC3084Qg.A0H;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A06.add(abstractC3084Qg);
        ViewPropertyAnimator animation = viewPropertyAnimatorAnimate.setDuration(A0D());
        animation.alpha(0.0f).setListener(new C3068Pq(this, abstractC3084Qg, viewPropertyAnimatorAnimate, view)).start();
    }

    private void A02(AbstractC3084Qg abstractC3084Qg) {
        if (A0B == null) {
            A0B = new ValueAnimator().getInterpolator();
        }
        abstractC3084Qg.A0H.animate().setInterpolator(A0B);
        A0L(abstractC3084Qg);
    }

    private final void A03(List<AbstractC3084Qg> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).A0H.animate().cancel();
        }
    }

    private void A04(List<C3073Pv> list, AbstractC3084Qg abstractC3084Qg) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C3073Pv changeInfo = list.get(size);
            if (A05(changeInfo, abstractC3084Qg) && changeInfo.A05 == null && changeInfo.A04 == null) {
                list.remove(changeInfo);
            }
        }
    }

    private boolean A05(C3073Pv c3073Pv, AbstractC3084Qg abstractC3084Qg) {
        boolean z = false;
        if (c3073Pv.A04 == abstractC3084Qg) {
            c3073Pv.A04 = null;
        } else {
            AbstractC3084Qg abstractC3084Qg2 = c3073Pv.A05;
            String[] strArr = A0C;
            if (strArr[2].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[0] = "F";
            strArr2[3] = "q2hYYatvKRTsdUwOPBYP5pb4s";
            if (abstractC3084Qg2 == abstractC3084Qg) {
                c3073Pv.A05 = null;
                z = true;
            } else {
                return false;
            }
        }
        abstractC3084Qg.A0H.setAlpha(1.0f);
        abstractC3084Qg.A0H.setTranslationX(0.0f);
        abstractC3084Qg.A0H.setTranslationY(0.0f);
        A0W(abstractC3084Qg, z);
        return true;
    }

    /* JADX WARN: Incorrect condition in loop: B:10:0x0033 */
    @Override // com.facebook.ads.redexgen.core.QK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0I() {
        boolean z = !this.A0A.isEmpty();
        boolean removalsPending = this.A09.isEmpty();
        boolean z2 = !removalsPending;
        boolean removalsPending2 = this.A08.isEmpty();
        boolean z3 = !removalsPending2;
        boolean removalsPending3 = this.A07.isEmpty();
        boolean z4 = !removalsPending3;
        if (!z && !z2 && !z4 && !z3) {
            return;
        }
        Iterator<AbstractC3084Qg> it = this.A0A.iterator();
        while (removalsPending) {
            A01(it.next());
        }
        this.A0A.clear();
        if (z2) {
            ArrayList<C3074Pw> arrayList = new ArrayList<>();
            arrayList.addAll(this.A09);
            this.A05.add(arrayList);
            this.A09.clear();
            RunnableC3065Pn runnableC3065Pn = new RunnableC3065Pn(this, arrayList);
            if (z) {
                P3.A0E(arrayList.get(0).A04.A0H, runnableC3065Pn, A0D());
            } else {
                runnableC3065Pn.run();
            }
        }
        if (z3) {
            ArrayList<C3073Pv> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.A08);
            this.A03.add(arrayList2);
            this.A08.clear();
            RunnableC3066Po runnableC3066Po = new RunnableC3066Po(this, arrayList2);
            if (z) {
                P3.A0E(arrayList2.get(0).A05.A0H, runnableC3066Po, A0D());
            } else {
                runnableC3066Po.run();
            }
        }
        if (z4) {
            ArrayList<AbstractC3084Qg> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.A07);
            this.A01.add(arrayList3);
            this.A07.clear();
            RunnableC3067Pp runnableC3067Pp = new RunnableC3067Pp(this, arrayList3);
            if (z || z2 || z3) {
                P3.A0E(arrayList3.get(0).A0H, runnableC3067Pp, Math.max(z2 ? A0C() : 0L, z3 ? A0B() : 0L) + (z ? A0D() : 0L));
            } else {
                runnableC3067Pp.run();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final void A0L(AbstractC3084Qg abstractC3084Qg) {
        View view = abstractC3084Qg.A0H;
        view.animate().cancel();
        for (int i = this.A09.size() - 1; i >= 0; i--) {
            if (this.A09.get(i).A04 == abstractC3084Qg) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                A0U(abstractC3084Qg);
                this.A09.remove(i);
            }
        }
        A04(this.A08, abstractC3084Qg);
        if (this.A0A.remove(abstractC3084Qg)) {
            view.setAlpha(1.0f);
            A0V(abstractC3084Qg);
        }
        if (this.A07.remove(abstractC3084Qg)) {
            view.setAlpha(1.0f);
            String[] strArr = A0C;
            if (strArr[2].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[4] = "yxRUaByjpu2evyevZXzo5CX3I8dRP";
            strArr2[5] = "IuT2zeZcrCaCkdpAEhiSgQgKuQzMH";
            A0T(abstractC3084Qg);
        }
        for (int i2 = this.A03.size() - 1; i2 >= 0; i2--) {
            ArrayList<C3073Pv> arrayList = this.A03.get(i2);
            A04(arrayList, abstractC3084Qg);
            if (arrayList.isEmpty()) {
                this.A03.remove(i2);
            }
        }
        for (int size = this.A05.size() - 1; size >= 0; size--) {
            ArrayList<C3074Pw> arrayList2 = this.A05.get(size);
            int i3 = arrayList2.size() - 1;
            while (true) {
                if (i3 < 0) {
                    break;
                }
                if (arrayList2.get(i3).A04 == abstractC3084Qg) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    A0U(abstractC3084Qg);
                    arrayList2.remove(i3);
                    if (arrayList2.isEmpty()) {
                        this.A05.remove(size);
                    }
                } else {
                    i3--;
                }
            }
        }
        for (int size2 = this.A01.size() - 1; size2 >= 0; size2--) {
            ArrayList<AbstractC3084Qg> arrayList3 = this.A01.get(size2);
            if (arrayList3.remove(abstractC3084Qg)) {
                view.setAlpha(1.0f);
                A0T(abstractC3084Qg);
                if (arrayList3.isEmpty()) {
                    this.A01.remove(size2);
                }
            }
        }
        this.A06.remove(abstractC3084Qg);
        this.A00.remove(abstractC3084Qg);
        this.A02.remove(abstractC3084Qg);
        this.A04.remove(abstractC3084Qg);
        A0b();
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0M() {
        return (this.A07.isEmpty() && this.A08.isEmpty() && this.A09.isEmpty() && this.A0A.isEmpty() && this.A04.isEmpty() && this.A06.isEmpty() && this.A00.isEmpty() && this.A02.isEmpty() && this.A05.isEmpty() && this.A01.isEmpty() && this.A03.isEmpty()) ? false : true;
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0S(AbstractC3084Qg abstractC3084Qg, List<Object> payloads) {
        return !payloads.isEmpty() || super.A0S(abstractC3084Qg, payloads);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3700g0
    public final boolean A0X(AbstractC3084Qg abstractC3084Qg) {
        A02(abstractC3084Qg);
        abstractC3084Qg.A0H.setAlpha(0.0f);
        this.A07.add(abstractC3084Qg);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3700g0
    public final boolean A0Y(AbstractC3084Qg abstractC3084Qg) {
        A02(abstractC3084Qg);
        this.A0A.add(abstractC3084Qg);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3700g0
    public final boolean A0a(AbstractC3084Qg abstractC3084Qg, AbstractC3084Qg abstractC3084Qg2, int i, int i2, int i3, int i4) {
        if (abstractC3084Qg == abstractC3084Qg2) {
            return A0Z(abstractC3084Qg, i, i2, i3, i4);
        }
        float translationX = abstractC3084Qg.A0H.getTranslationX();
        float translationY = abstractC3084Qg.A0H.getTranslationY();
        float prevTranslationY = abstractC3084Qg.A0H.getAlpha();
        A02(abstractC3084Qg);
        float prevTranslationX = i3 - i;
        int deltaY = (int) (prevTranslationX - translationX);
        float prevTranslationX2 = i4 - i2;
        int deltaX = (int) (prevTranslationX2 - translationY);
        abstractC3084Qg.A0H.setTranslationX(translationX);
        abstractC3084Qg.A0H.setTranslationY(translationY);
        abstractC3084Qg.A0H.setAlpha(prevTranslationY);
        if (abstractC3084Qg2 != null) {
            A02(abstractC3084Qg2);
            float prevTranslationX3 = -deltaY;
            abstractC3084Qg2.A0H.setTranslationX(prevTranslationX3);
            float prevTranslationX4 = -deltaX;
            abstractC3084Qg2.A0H.setTranslationY(prevTranslationX4);
            abstractC3084Qg2.A0H.setAlpha(0.0f);
        }
        this.A08.add(new C3073Pv(abstractC3084Qg, abstractC3084Qg2, i, i2, i3, i4));
        return true;
    }

    public final void A0b() {
        if (!A0M()) {
            A0G();
        }
    }

    public final void A0c(C3073Pv c3073Pv) {
        View view;
        AbstractC3084Qg holder = c3073Pv.A05;
        if (holder == null) {
            view = null;
        } else {
            view = holder.A0H;
        }
        AbstractC3084Qg holder2 = c3073Pv.A04;
        View view2 = holder2 != null ? holder2.A0H : null;
        if (view != null) {
            ViewPropertyAnimator oldViewAnim = view.animate().setDuration(A0B());
            this.A02.add(c3073Pv.A05);
            oldViewAnim.translationX(c3073Pv.A02 - c3073Pv.A00);
            oldViewAnim.translationY(c3073Pv.A03 - c3073Pv.A01);
            oldViewAnim.alpha(0.0f).setListener(new C3071Pt(this, c3073Pv, oldViewAnim, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.A02.add(c3073Pv.A04);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(A0B()).alpha(1.0f).setListener(new C3072Pu(this, c3073Pv, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    public final void A0d(AbstractC3084Qg abstractC3084Qg) {
        View view = abstractC3084Qg.A0H;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A00.add(abstractC3084Qg);
        ViewPropertyAnimator animation = viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(A0A());
        animation.setListener(new C3069Pr(this, abstractC3084Qg, view, viewPropertyAnimatorAnimate)).start();
    }

    public final void A0e(AbstractC3084Qg abstractC3084Qg, int i, int i2, int i3, int i4) {
        View view = abstractC3084Qg.A0H;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A04.add(abstractC3084Qg);
        viewPropertyAnimatorAnimate.setDuration(A0C()).setListener(new C3070Ps(this, abstractC3084Qg, i5, view, i6, viewPropertyAnimatorAnimate)).start();
    }
}
