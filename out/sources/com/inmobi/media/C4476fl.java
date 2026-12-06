package com.inmobi.media;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.squareup.picasso.Picasso;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.fl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4476fl extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6437a;
    public final /* synthetic */ List b;
    public final /* synthetic */ C4560il c;
    public final /* synthetic */ Ref.BooleanRef d;
    public final /* synthetic */ ImageView e;
    public final /* synthetic */ Bitmap.Config f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4476fl(List list, C4560il c4560il, Ref.BooleanRef booleanRef, ImageView imageView, Bitmap.Config config, Continuation continuation) {
        super(2, continuation);
        this.b = list;
        this.c = c4560il;
        this.d = booleanRef;
        this.e = imageView;
        this.f = config;
    }

    public static final void a(C4560il c4560il, ImageView imageView, Pair pair) {
        Z9 z9 = c4560il.e;
        if (z9 != null) {
            z9.a("StaticExperienceManager", "loadImagesIntoImageView - setting bitmap to ImageView");
        }
        c4560il.a(imageView, (Image) pair.getSecond());
        imageView.setImageBitmap((Bitmap) pair.getFirst());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C4476fl c4476fl = new C4476fl(this.b, this.c, this.d, this.e, this.f, continuation);
        c4476fl.f6437a = obj;
        return c4476fl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4476fl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws C4412dd {
        final Pair pair;
        Object objM15024constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        List list = this.b;
        C4560il c4560il = this.c;
        Bitmap.Config config = this.f;
        Ref.BooleanRef booleanRef = this.d;
        Iterator it = list.iterator();
        do {
            pair = null;
            if (!it.hasNext()) {
                break;
            }
            Image image = (Image) it.next();
            Z9 z9 = c4560il.e;
            if (z9 != null) {
                z9.a("StaticExperienceManager", "loadImagesIntoImageView - trying to load image from URL: " + image.getUrl());
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Picasso picasso = Ug.f6208a;
                objM15024constructorimpl = Result.m15024constructorimpl(Ug.b(c4560il.f5883a).load(image.getUrl()).tag(c4560il.f).transform(new Pg(config)).get());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
            if (thM15027exceptionOrNullimpl != null) {
                Z9 z92 = c4560il.e;
                if (z92 != null) {
                    z92.a("StaticExperienceManager", "Bitmap Failure " + image.getUrl() + ServerSentEventKt.SPACE + thM15027exceptionOrNullimpl.getMessage());
                }
                if (thM15027exceptionOrNullimpl instanceof C4326ac) {
                    booleanRef.element = true;
                }
            }
            if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
                objM15024constructorimpl = null;
            }
            Bitmap bitmap = (Bitmap) objM15024constructorimpl;
            if (bitmap != null) {
                pair = new Pair(bitmap, image);
            }
        } while (pair == null);
        if (pair != null) {
            final ImageView imageView = this.e;
            final C4560il c4560il2 = this.c;
            return Boxing.boxBoolean(imageView.post(new Runnable() { // from class: com.inmobi.media.fl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C4476fl.a(c4560il2, imageView, pair);
                }
            }));
        }
        Z9 z93 = this.c.e;
        if (z93 != null) {
            z93.b("StaticExperienceManager", "Bitmap Load Failure - no images could be loaded");
        }
        C4560il c4560il3 = this.c;
        boolean z = this.d.element;
        c4560il3.getClass();
        short s = z ? (short) 81 : (short) 82;
        Map mutableMap = MapsKt.toMutableMap(AbstractC4929vm.a(c4560il3.c.b.f6642a));
        mutableMap.put("errorCode", Short.valueOf(s));
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("MainImageLoadFailure", mutableMap, EnumC4704nm.f6602a);
        throw new C4412dd();
    }
}
