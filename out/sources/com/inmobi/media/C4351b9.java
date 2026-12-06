package com.inmobi.media;

import android.content.Context;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlaybackState;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerConfig;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlayerRequest;
import com.inmobi.media.videoPlayer.model.VideoViewPosition;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.b9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4351b9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HtmlVideoPlayerRequest f6352a;
    public final Oj b;
    public final Y9 c;
    public final CoroutineScope d;
    public final CoroutineScope e;
    public Job f;
    public final WeakReference g;
    public boolean h;
    public final HtmlVideoPlayerConfig i;
    public final C4803r8 j;
    public boolean k;
    public C4953wj l;
    public Cj m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f6353n;
    public Ag o;
    public final AtomicReference p;

    public C4351b9(Ej renderView, AdConfig.HybridNativeConfig hybridNativeConfig, HtmlVideoPlayerRequest videoRequestConfig, Cj cj, Oj oj, Y9 y9) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        Intrinsics.checkNotNullParameter(hybridNativeConfig, "hybridNativeConfig");
        Intrinsics.checkNotNullParameter(videoRequestConfig, "videoRequestConfig");
        this.f6352a = videoRequestConfig;
        this.b = oj;
        this.c = y9;
        C4323a9 c4323a9 = new C4323a9(CoroutineExceptionHandler.INSTANCE, this);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(c4323a9));
        this.d = CoroutineScope;
        this.e = AbstractC4772q5.a(CoroutineScope, c4323a9);
        this.g = new WeakReference(renderView.getContext());
        this.i = videoRequestConfig.getConfig();
        Context context = renderView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.j = new C4803r8(context, hybridNativeConfig, CoroutineScope, videoRequestConfig, y9);
        this.m = cj;
        this.p = new AtomicReference(Y8.f6288a);
    }

    public static /* synthetic */ boolean a(C4351b9 c4351b9, Y8[] y8Arr, String str, String str2, Y8 y8, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            y8 = null;
        }
        return c4351b9.a(y8Arr, str, str2, y8);
    }

    public final boolean b(boolean z) {
        Y8[] y8Arr = {Y8.c, Y8.e, Y8.f, Y8.g};
        G8[] g8Arr = G8.f5889a;
        if (!a(this, y8Arr, "executeVideoPlayerActions", z ? "show" : "hide", null, 8)) {
            return false;
        }
        C4803r8 c4803r8 = this.j;
        if (!c4803r8.h.get()) {
            if (z) {
                c4803r8.f();
            } else {
                c4803r8.g();
            }
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                c4803r8.l.setVisibility(z ? 0 : 8);
            } else {
                BuildersKt__Builders_commonKt.launch$default(c4803r8.c, null, null, new C4350b8(null, c4803r8, z), 3, null);
            }
        }
        return true;
    }

    public final boolean a(Y8[] y8Arr, String str, String str2, Y8 y8) {
        Y8 y82 = (Y8) this.p.get();
        boolean z = false;
        if (ArraysKt.contains(y8Arr, y82)) {
            if (y8 != null && !a(y8, str, str2)) {
                z = true;
            }
            return !z;
        }
        if (str != null) {
            String str3 = String.format("Invalid state %s for %s. Allowed: %s", Arrays.copyOf(new Object[]{y82, str2, ArraysKt.joinToString$default(y8Arr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)}, 3));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            a(str, str3, str2);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (r5 == com.inmobi.media.Y8.i) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r5 != com.inmobi.media.Y8.h) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003a, code lost:
    
        if (r5 != com.inmobi.media.Y8.h) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
    
        if (r5 != com.inmobi.media.Y8.i) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0051, code lost:
    
        if (r5 == com.inmobi.media.Y8.i) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0062, code lost:
    
        if (r5 != com.inmobi.media.Y8.h) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0073, code lost:
    
        if (r5 != com.inmobi.media.Y8.i) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x007c, code lost:
    
        if (r5 != com.inmobi.media.Y8.i) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Y8 y8, String str, String str2) {
        Y9 y9;
        Y8 y82 = (Y8) this.p.get();
        if (y82 == y8) {
            return true;
        }
        Intrinsics.checkNotNull(y82);
        switch (y82.ordinal()) {
            case 0:
                if (y8 != Y8.b) {
                    break;
                }
                y9 = this.c;
                if (y9 != null) {
                    ((Z9) y9).a("HybridVideoPlayerHandler", "State transition: " + y82 + " -> " + y8 + " (cause=" + str2 + ")");
                }
                this.p.set(y8);
                return true;
            case 1:
                if (y8 != Y8.c) {
                    if (y8 != Y8.d) {
                        if (y8 != Y8.h) {
                        }
                    }
                    break;
                }
                y9 = this.c;
                if (y9 != null) {
                }
                this.p.set(y8);
                return true;
            case 2:
                if (y8 != Y8.e) {
                    if (y8 != Y8.f) {
                        if (y8 != Y8.i) {
                        }
                    }
                    break;
                }
                y9 = this.c;
                if (y9 != null) {
                }
                this.p.set(y8);
                return true;
            case 3:
                break;
            case 4:
                if (y8 != Y8.f) {
                    if (y8 != Y8.g) {
                        if (y8 != Y8.h) {
                        }
                    }
                    break;
                }
                y9 = this.c;
                if (y9 != null) {
                }
                this.p.set(y8);
                return true;
            case 5:
                if (y8 != Y8.e) {
                    if (y8 != Y8.i) {
                    }
                    break;
                }
                y9 = this.c;
                if (y9 != null) {
                }
                this.p.set(y8);
                return true;
            case 6:
                if (y8 != Y8.e) {
                    if (y8 != Y8.i) {
                    }
                    break;
                }
                y9 = this.c;
                if (y9 != null) {
                }
                this.p.set(y8);
                return true;
            case 7:
                break;
            case 8:
                if (str == null) {
                    return false;
                }
                String str3 = String.format("Illegal state transition from %s to %s for %s", Arrays.copyOf(new Object[]{y82, y8, str2 == null ? "state transition" : str2}, 3));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                a(str, str3, str2);
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void a(String str, String str2, String str3) {
        Y9 y9 = this.c;
        if (y9 != null) {
            ((Z9) y9).b("HybridVideoPlayerHandler", "Manager error (" + str + "): " + str2);
        }
        G8[] g8Arr = G8.f5889a;
        if (Intrinsics.areEqual(str, "unknown")) {
            return;
        }
        B8 obj = new B8(str3);
        Cj cj = this.m;
        if (cj != null) {
            V8 htmlVideoTemplateEvents = V8.e;
            Intrinsics.checkNotNullParameter(obj, "obj");
            JSONObject params = AbstractC4635lb.a(obj, B8.class);
            if (params == null) {
                params = new JSONObject();
            }
            Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents, "htmlVideoTemplateEvents");
            Intrinsics.checkNotNullParameter(params, "params");
            cj.f5807a.a("VideoCommandError", params);
        }
    }

    public final boolean a(boolean z) {
        Y8[] y8Arr = {Y8.c, Y8.e, Y8.f};
        G8[] g8Arr = G8.f5889a;
        if (!a(this, y8Arr, "executeVideoPlayerActions", z ? CampaignEx.JSON_NATIVE_VIDEO_MUTE : CampaignEx.JSON_NATIVE_VIDEO_UNMUTE, null, 8)) {
            return false;
        }
        C4803r8 c4803r8 = this.j;
        if (!c4803r8.h.get()) {
            if (z) {
                C4942w8 c4942w8 = c4803r8.y;
                c4942w8.a();
                c4942w8.d.a();
            } else {
                C4942w8 c4942w82 = c4803r8.y;
                AbstractC4772q5.a(c4942w82.f6790a, new C4915v8(c4942w82, null));
            }
        }
        return true;
    }

    public final void a() throws JSONException {
        ViewGroup viewGroup;
        Object obj = this.p.get();
        Y8 y8 = Y8.i;
        if (obj == y8) {
            return;
        }
        G8[] g8Arr = G8.f5889a;
        a(y8, "executeVideoPlayerActions", (String) null);
        Y9 y9 = this.c;
        if (y9 != null) {
            ((Z9) y9).a("HybridVideoPlayerHandler", "destroy video player");
        }
        C4803r8 c4803r8 = this.j;
        if (!c4803r8.h.getAndSet(true)) {
            Y9 y92 = c4803r8.b;
            if (y92 != null) {
                ((Z9) y92).a("HtmlMediaPlayer", "destroy called");
            }
            Job job = c4803r8.t;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            c4803r8.t = null;
            c4803r8.j.set(Kh.h);
            c4803r8.g.set(false);
            AbstractC4772q5.a(c4803r8.i);
            c4803r8.x.a();
            if (c4803r8.f.get()) {
                c4803r8.f.set(false);
                if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    BuildersKt__Builders_commonKt.launch$default(c4803r8.c, null, null, new C4662m8(null, c4803r8), 3, null);
                } else {
                    c4803r8.f6679n.removeListener(c4803r8.B);
                }
            }
            if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                BuildersKt__Builders_commonKt.launch$default(c4803r8.c, null, null, new C4632l8(null, c4803r8), 3, null);
            } else {
                c4803r8.f6679n.stop();
                c4803r8.f6679n.clearMediaItems();
                c4803r8.f6679n.release();
                c4803r8.z.a();
                c4803r8.y.d.d();
            }
            c4803r8.l.setOnPositionChangeListener(null);
            C4859t8 c4859t8 = c4803r8.z.d;
            c4859t8.f = null;
            c4859t8.f6724a.setOnPositionChangeListener(null);
            c4803r8.l.removeAllViews();
            WeakReference weakReference = c4803r8.p;
            if (weakReference != null && (viewGroup = (ViewGroup) weakReference.get()) != null) {
                viewGroup.removeView(c4803r8.l);
            }
            WeakReference weakReference2 = c4803r8.p;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            CoroutineScopeKt.cancel$default(c4803r8.c, null, 1, null);
            CoroutineScopeKt.cancel$default(c4803r8.d, null, 1, null);
        }
        C4803r8 c4803r82 = this.j;
        c4803r82.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("totalDuration", c4803r82.f6679n.getDuration());
        jSONObject.put("playbackTime", c4803r82.f6679n.getCurrentPosition());
        jSONObject.put("bufferTime", c4803r82.f6679n.getBufferedPosition());
        String durationPayload = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(durationPayload, "toString(...)");
        Oj oj = this.b;
        if (oj != null) {
            Intrinsics.checkNotNullParameter(durationPayload, "durationPayload");
            Map mapA = oj.a();
            mapA.put("payload", durationPayload);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("VideoDestroyed", mapA, EnumC4704nm.f6602a);
        }
        Cj cj = this.m;
        if (cj != null) {
            V8 htmlVideoTemplateEvents = V8.k;
            Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents, "htmlVideoTemplateEvents");
            cj.f5807a.a(htmlVideoTemplateEvents, (Object) null);
        }
        Job job2 = this.f;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.f = null;
        this.l = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(AbstractC4451eo obj) throws JSONException {
        C4351b9 c4351b9;
        Oj oj;
        Cj cj;
        Cj cj2;
        C4953wj c4953wj;
        Cj cj3;
        Ag ag;
        Bf bf;
        Y9 y9 = this.c;
        if (y9 != null) {
            ((Z9) y9).b("HybridVideoPlayerHandler", "handleMediaEvent: " + obj);
        }
        boolean z = obj instanceof Ko;
        if (z) {
            Cj cj4 = this.m;
            if (cj4 != null) {
                V8 htmlVideoTemplateEvents = V8.h;
                F8[] f8Arr = F8.f5864a;
                Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents, "htmlVideoTemplateEvents");
                cj4.f5807a.a(htmlVideoTemplateEvents, "q1");
            }
        } else if (obj instanceof C4959wp) {
            Cj cj5 = this.m;
            if (cj5 != null) {
                V8 htmlVideoTemplateEvents2 = V8.h;
                F8[] f8Arr2 = F8.f5864a;
                Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents2, "htmlVideoTemplateEvents");
                cj5.f5807a.a(htmlVideoTemplateEvents2, "q2");
            }
        } else if (obj instanceof Fp) {
            Cj cj6 = this.m;
            if (cj6 != null) {
                V8 htmlVideoTemplateEvents3 = V8.h;
                F8[] f8Arr3 = F8.f5864a;
                Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents3, "htmlVideoTemplateEvents");
                cj6.f5807a.a(htmlVideoTemplateEvents3, "q3");
            }
        } else if (obj instanceof Lo) {
            Cj cj7 = this.m;
            if (cj7 != null) {
                V8 htmlVideoTemplateEvents4 = V8.h;
                F8[] f8Arr4 = F8.f5864a;
                Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents4, "htmlVideoTemplateEvents");
                cj7.f5807a.a(htmlVideoTemplateEvents4, "q4");
            }
        } else if (obj instanceof C4367bo) {
            if (a(Y8.g, (String) null, (String) null) && (cj3 = this.m) != null) {
                V8 htmlVideoTemplateEvents5 = V8.c;
                Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents5, "htmlVideoTemplateEvents");
                cj3.f5807a.a(htmlVideoTemplateEvents5, (Object) null);
            }
        } else {
            if (obj instanceof M8) {
                c4351b9 = this;
                if (a(c4351b9, new Y8[]{Y8.b}, null, null, Y8.c, 6)) {
                    C4953wj c4953wj2 = c4351b9.l;
                    if (c4953wj2 != null) {
                        HtmlVideoPlaybackState obj2 = ((M8) obj).f6024a;
                        Intrinsics.checkNotNullParameter(obj2, "videoInfo");
                        Y9 y92 = c4953wj2.f6799a.i;
                        if (y92 != null) {
                            ((Z9) y92).b("HtmlVideoPlayer", "onVideoLoadSuccess");
                        }
                        Ej ej = c4953wj2.f6799a;
                        V8 v8 = V8.b;
                        Intrinsics.checkNotNullParameter(obj2, "obj");
                        ej.a(v8, AbstractC4635lb.a(obj2, HtmlVideoPlaybackState.class));
                    }
                    if (c4351b9.f6353n) {
                        c4351b9.j.f();
                    }
                }
            } else {
                c4351b9 = this;
                if (obj instanceof H8) {
                    if (a(c4351b9, new Y8[]{Y8.b}, null, null, Y8.d, 6) && (c4953wj = c4351b9.l) != null) {
                        c4953wj.a((H8) obj);
                    }
                } else if (obj instanceof O8) {
                    a(Y8.h, (String) null, (String) null);
                    Cj cj8 = c4351b9.m;
                    if (cj8 != null) {
                        V8 htmlVideoTemplateEvents6 = V8.d;
                        Intrinsics.checkNotNullParameter(obj, "obj");
                        JSONObject params = AbstractC4635lb.a(obj, obj.getClass());
                        if (params == null) {
                            params = new JSONObject();
                        }
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents6, "htmlVideoTemplateEvents");
                        Intrinsics.checkNotNullParameter(params, "params");
                        cj8.f5807a.a("VideoPlaybackError", params);
                    }
                } else if (obj instanceof C4396cp) {
                    Y8[] y8Arr = {Y8.e};
                    Y8 y8 = Y8.f;
                    a(c4351b9, y8Arr, null, null, y8, 6);
                    if (c4351b9.p.get() == y8 && (cj2 = c4351b9.m) != null) {
                        V8 htmlVideoTemplateEvents7 = V8.f;
                        HtmlVideoPlaybackState obj3 = c4351b9.j.b();
                        Intrinsics.checkNotNullParameter(obj3, "obj");
                        JSONObject jSONObjectA = AbstractC4635lb.a(obj3, HtmlVideoPlaybackState.class);
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents7, "htmlVideoTemplateEvents");
                        cj2.f5807a.a(htmlVideoTemplateEvents7, jSONObjectA);
                    }
                } else if (obj instanceof C4932vp) {
                    Y8[] y8Arr2 = {Y8.c, Y8.f, Y8.g};
                    Y8 y82 = Y8.e;
                    a(c4351b9, y8Arr2, null, null, y82, 6);
                    if (c4351b9.p.get() == y82 && (cj = c4351b9.m) != null) {
                        V8 htmlVideoTemplateEvents8 = V8.f;
                        HtmlVideoPlaybackState obj4 = c4351b9.j.b();
                        Intrinsics.checkNotNullParameter(obj4, "obj");
                        JSONObject jSONObjectA2 = AbstractC4635lb.a(obj4, HtmlVideoPlaybackState.class);
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents8, "htmlVideoTemplateEvents");
                        cj.f5807a.a(htmlVideoTemplateEvents8, jSONObjectA2);
                    }
                } else if (obj instanceof C5013yp) {
                    Cj cj9 = c4351b9.m;
                    if (cj9 != null) {
                        V8 htmlVideoTemplateEvents9 = V8.h;
                        F8[] f8Arr5 = F8.f5864a;
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents9, "htmlVideoTemplateEvents");
                        cj9.f5807a.a(htmlVideoTemplateEvents9, "q0");
                    }
                } else if (obj instanceof R8) {
                    R8 r8 = (R8) obj;
                    float f = r8.f6135a / 1000.0f;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(com.amazon.a.a.h.a.b, Float.valueOf(f));
                    jSONObject.put(TypedValues.TransitionType.S_DURATION, Float.valueOf(r8.b / 1000.0f));
                    Cj cj10 = c4351b9.m;
                    if (cj10 != null) {
                        V8 htmlVideoTemplateEvents10 = V8.g;
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents10, "htmlVideoTemplateEvents");
                        cj10.f5807a.a(htmlVideoTemplateEvents10, jSONObject);
                    }
                } else if (obj instanceof Q8) {
                    VideoViewPosition obj5 = ((Q8) obj).f6110a;
                    Intrinsics.checkNotNullParameter(obj5, "obj");
                    JSONObject jSONObjectA3 = AbstractC4635lb.a(obj5, VideoViewPosition.class);
                    Cj cj11 = c4351b9.m;
                    if (cj11 != null) {
                        V8 htmlVideoTemplateEvents11 = V8.m;
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents11, "htmlVideoTemplateEvents");
                        cj11.f5807a.a(htmlVideoTemplateEvents11, jSONObjectA3);
                    }
                    Cj cj12 = c4351b9.m;
                    if (cj12 != null) {
                        V8 htmlVideoTemplateEvents12 = V8.q;
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents12, "htmlVideoTemplateEvents");
                        cj12.f5807a.a(htmlVideoTemplateEvents12, jSONObjectA3);
                    }
                } else if (obj instanceof D8) {
                    Cj cj13 = c4351b9.m;
                    if (cj13 != null) {
                        V8 htmlVideoTemplateEvents13 = V8.p;
                        VideoViewPosition obj6 = ((D8) obj).f5819a;
                        Intrinsics.checkNotNullParameter(obj6, "obj");
                        JSONObject jSONObjectA4 = AbstractC4635lb.a(obj6, VideoViewPosition.class);
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents13, "htmlVideoTemplateEvents");
                        cj13.f5807a.a(htmlVideoTemplateEvents13, jSONObjectA4);
                    }
                } else if (obj instanceof A8) {
                    Cj cj14 = c4351b9.m;
                    if (cj14 != null) {
                        V8 htmlVideoTemplateEvents14 = V8.f6226n;
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents14, "htmlVideoTemplateEvents");
                        cj14.f5807a.a(htmlVideoTemplateEvents14, (Object) null);
                    }
                } else if (obj instanceof N8) {
                    Cj cj15 = c4351b9.m;
                    if (cj15 != null) {
                        V8 htmlVideoTemplateEvents15 = V8.o;
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents15, "htmlVideoTemplateEvents");
                        cj15.f5807a.a(htmlVideoTemplateEvents15, (Object) null);
                    }
                } else if (obj instanceof C4626l2) {
                    Cj cj16 = c4351b9.m;
                    if (cj16 != null) {
                        V8 htmlVideoTemplateEvents16 = V8.f;
                        HtmlVideoPlaybackState obj7 = c4351b9.j.b();
                        Intrinsics.checkNotNullParameter(obj7, "obj");
                        JSONObject jSONObjectA5 = AbstractC4635lb.a(obj7, HtmlVideoPlaybackState.class);
                        Intrinsics.checkNotNullParameter(htmlVideoTemplateEvents16, "htmlVideoTemplateEvents");
                        cj16.f5807a.a(htmlVideoTemplateEvents16, jSONObjectA5);
                    }
                } else if ((obj instanceof W8) && (oj = c4351b9.b) != null) {
                    Map mapA = oj.a();
                    C4589jm c4589jm = C4589jm.f6516a;
                    C4589jm.b("ViewStateOnParentAttached", mapA, EnumC4704nm.f6602a);
                }
            }
            if ((!z || (obj instanceof C4959wp) || (obj instanceof Fp) || (obj instanceof C4367bo) || (obj instanceof C5013yp) || (obj instanceof C4396cp) || (obj instanceof C4932vp) || (obj instanceof O8) || (obj instanceof C4626l2)) && (ag = c4351b9.o) != null) {
                Intrinsics.checkNotNullParameter(obj, "videoEvent");
                bf = ag.e;
                if (bf == null) {
                    bf.a(obj);
                    return;
                }
                return;
            }
            return;
        }
        c4351b9 = this;
        if (z) {
        }
        Intrinsics.checkNotNullParameter(obj, "videoEvent");
        bf = ag.e;
        if (bf == null) {
        }
    }
}
