package com.inmobi.media;

import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsCallback;
import io.ktor.sse.ServerSentEventKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class E5 extends CustomTabsCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F5 f5839a;

    public E5(F5 f5) {
        this.f5839a = f5;
    }

    @Override // androidx.browser.customtabs.CustomTabsCallback
    public final void onActivityLayout(int i, int i2, int i3, int i4, int i5, Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        super.onActivityLayout(i, i2, i3, i4, i5, extras);
        Intrinsics.checkNotNullExpressionValue("F5", "access$getLOG_TAG$cp(...)");
        String str = "onActivityLayout " + i + ServerSentEventKt.SPACE + i2 + ServerSentEventKt.SPACE + i3 + ServerSentEventKt.SPACE + i4 + ServerSentEventKt.SPACE + i5;
        C4798r3 c4798r3 = this.f5839a.c;
        if (c4798r3 != null) {
            c4798r3.a(i, i2, i3, i4, i5);
        }
    }

    @Override // androidx.browser.customtabs.CustomTabsCallback
    public final void onNavigationEvent(int i, Bundle bundle) {
        super.onNavigationEvent(i, bundle);
        Intrinsics.checkNotNullExpressionValue("F5", "access$getLOG_TAG$cp(...)");
        String str = "onNavigationEvent " + i;
        C4798r3 c4798r3 = this.f5839a.c;
        if (c4798r3 != null) {
            G5 g5 = c4798r3.i;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 6 && g5.c == null) {
                            if (g5.d == 4) {
                                g5.c = Boolean.TRUE;
                            } else {
                                g5.c = Boolean.FALSE;
                            }
                            if (Intrinsics.areEqual(g5.c, Boolean.TRUE)) {
                                C4758pj c4758pj = (C4758pj) g5.e.get();
                                if (c4758pj != null) {
                                    Mb landingPageFunnelState = Mb.i;
                                    Yb yb = g5.f5886a;
                                    Intrinsics.checkNotNullParameter(landingPageFunnelState, "landingPageFunnelState");
                                    c4758pj.f6640a.getLandingPageHandler().a(landingPageFunnelState, yb, (Integer) 8003);
                                }
                                C4758pj c4758pj2 = (C4758pj) g5.e.get();
                                if (c4758pj2 != null) {
                                    Y9 y9 = c4758pj2.f6640a.i;
                                    if (y9 != null) {
                                        String str2 = Ej.j1;
                                        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                                        ((Z9) y9).a(str2, "onCCTPageLoadedSuccessfully");
                                    }
                                    c4758pj2.f6640a.F();
                                }
                            } else {
                                C4758pj c4758pj3 = (C4758pj) g5.e.get();
                                if (c4758pj3 != null) {
                                    Mb landingPageFunnelState2 = Mb.j;
                                    Yb yb2 = g5.f5886a;
                                    Intrinsics.checkNotNullParameter(landingPageFunnelState2, "landingPageFunnelState");
                                    c4758pj3.f6640a.getLandingPageHandler().a(landingPageFunnelState2, yb2, (Integer) 8005);
                                }
                            }
                        }
                    } else if (g5.c == null) {
                        g5.c = Boolean.FALSE;
                        C4758pj c4758pj4 = (C4758pj) g5.e.get();
                        if (c4758pj4 != null) {
                            Mb landingPageFunnelState3 = Mb.j;
                            Yb yb3 = g5.f5886a;
                            Intrinsics.checkNotNullParameter(landingPageFunnelState3, "landingPageFunnelState");
                            c4758pj4.f6640a.getLandingPageHandler().a(landingPageFunnelState3, yb3, (Integer) 8004);
                        }
                    }
                } else if (g5.c == null) {
                    g5.c = Boolean.TRUE;
                    C4758pj c4758pj5 = (C4758pj) g5.e.get();
                    if (c4758pj5 != null) {
                        AbstractC4514h3.a(c4758pj5, Mb.i, g5.f5886a);
                    }
                    C4758pj c4758pj6 = (C4758pj) g5.e.get();
                    if (c4758pj6 != null) {
                        Y9 y92 = c4758pj6.f6640a.i;
                        if (y92 != null) {
                            String str3 = Ej.j1;
                            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                            ((Z9) y92).a(str3, "onCCTPageLoadedSuccessfully");
                        }
                        c4758pj6.f6640a.F();
                    }
                }
            } else if (!g5.b) {
                g5.b = true;
                C4758pj c4758pj7 = (C4758pj) g5.e.get();
                if (c4758pj7 != null) {
                    AbstractC4514h3.a(c4758pj7, Mb.h, g5.f5886a);
                }
            }
            g5.d = i;
            if (i == 1) {
                C4758pj c4758pj8 = (C4758pj) c4798r3.k.get();
                if (c4758pj8 != null) {
                    Ej.h1.getClass();
                    c4758pj8.a(C4615kj.a("IN_NATIVE_BROWSER", "onPageStart"));
                    return;
                }
                return;
            }
            if (i == 4) {
                C4758pj c4758pj9 = (C4758pj) c4798r3.k.get();
                if (c4758pj9 != null) {
                    Ej.h1.getClass();
                    c4758pj9.a(C4615kj.a("IN_NATIVE_BROWSER", "onNavigatingAway"));
                    return;
                }
                return;
            }
            if (i == 5) {
                C4758pj c4758pj10 = (C4758pj) c4798r3.k.get();
                if (c4758pj10 != null) {
                    Ej.h1.getClass();
                    c4758pj10.a(C4615kj.a("IN_NATIVE_BROWSER", "onVisible"));
                }
                C4758pj c4758pj11 = (C4758pj) c4798r3.k.get();
                if (c4758pj11 != null) {
                    Y9 y93 = c4758pj11.f6640a.i;
                    if (y93 != null) {
                        String str4 = Ej.j1;
                        Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$cp(...)");
                        ((Z9) y93).a(str4, "onCCTScreenDisplayed");
                    }
                    c4758pj11.f6640a.getListener().f(c4758pj11.f6640a);
                    c4758pj11.f6640a.b((String) null, (String) null, (String) null);
                    return;
                }
                return;
            }
            if (i != 6) {
                return;
            }
            C4758pj c4758pj12 = (C4758pj) c4798r3.k.get();
            if (c4758pj12 != null) {
                Ej.h1.getClass();
                c4758pj12.a(C4615kj.a("IN_NATIVE_BROWSER", "onHidden"));
            }
            C4758pj c4758pj13 = (C4758pj) c4798r3.k.get();
            if (c4758pj13 != null) {
                Y9 y94 = c4758pj13.f6640a.i;
                if (y94 != null) {
                    String str5 = Ej.j1;
                    Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$cp(...)");
                    ((Z9) y94).a(str5, "onCCTScreenDismissed");
                }
                c4758pj13.f6640a.Y();
            }
            c4798r3.b();
        }
    }
}
