package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: renamed from: com.inmobi.media.il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4560il extends G2 {
    public final CoroutineScope b;
    public final C4588jl c;
    public final MutableSharedFlow d;
    public final Z9 e;
    public final String f;
    public final C4732ol g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4560il(Context context, CoroutineScope coroutineScope, C4588jl staticExperienceModel, MutableSharedFlow mediaEventFlow, Z9 z9) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(staticExperienceModel, "staticExperienceModel");
        Intrinsics.checkNotNullParameter(mediaEventFlow, "mediaEventFlow");
        this.b = coroutineScope;
        this.c = staticExperienceModel;
        this.d = mediaEventFlow;
        this.e = z9;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f = "Static-Image-" + string;
        int i = C4732ol.b;
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new C4732ol(context);
    }

    @Override // com.inmobi.media.G2
    public final void a(MutableStateFlow windowFlow) {
        Intrinsics.checkNotNullParameter(windowFlow, "windowFlow");
    }

    @Override // com.inmobi.media.G2
    public final void b() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.inmobi.media.G2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) throws C4412dd {
        C4420dl c4420dl;
        if (continuationImpl instanceof C4420dl) {
            c4420dl = (C4420dl) continuationImpl;
            int i = c4420dl.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4420dl.c = i - Integer.MIN_VALUE;
            } else {
                c4420dl = new C4420dl(this, continuationImpl);
            }
        }
        Object obj = c4420dl.f6400a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4420dl.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Z9 z9 = this.e;
            if (z9 != null) {
                z9.a("StaticExperienceManager", "load Called - imageAssets count: " + this.c.f6515a.size());
            }
            Map mapA = AbstractC4929vm.a(this.c.b.f6642a);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("MainImageLoadStarted", mapA, EnumC4704nm.f6602a);
            List images = this.c.f6515a;
            Intrinsics.checkNotNullParameter(images, "images");
            ArrayList images2 = new ArrayList();
            for (Object obj2 : images) {
                Image image = (Image) obj2;
                if (URLUtil.isHttpUrl(image.getUrl()) || URLUtil.isHttpsUrl(image.getUrl())) {
                    images2.add(obj2);
                }
            }
            if (images2.isEmpty()) {
                Z9 z92 = this.e;
                if (z92 != null) {
                    z92.a("StaticExperienceManager", "Sanitized Images Empty - no valid images to load");
                }
                Map mutableMap = MapsKt.toMutableMap(AbstractC4929vm.a(this.c.b.f6642a));
                mutableMap.put("errorCode", (short) 2351);
                C4589jm c4589jm2 = C4589jm.f6516a;
                C4589jm.b("MainImageLoadFailure", mutableMap, EnumC4704nm.f6602a);
                throw new C4412dd();
            }
            Intrinsics.checkNotNullParameter(images2, "images");
            int size = images2.size();
            List listSortedWith = images2;
            if (size > 1) {
                int iA = Z5.a();
                int iOrdinal = Z4.a().ordinal();
                listSortedWith = iOrdinal != 2 ? iOrdinal != 3 ? CollectionsKt.sortedWith(images2, new C4675ml()) : iA > 720 ? CollectionsKt.sortedWith(images2, new C4703nl()) : CollectionsKt.sortedWith(images2, new C4617kl(iA)) : CollectionsKt.sortedWith(images2, new C4647ll(iA));
            }
            ImageView imageView = this.g;
            c4420dl.c = 1;
            if (a(listSortedWith, imageView, c4420dl) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Z9 z93 = this.e;
        if (z93 != null) {
            z93.a("StaticExperienceManager", "Static Load Success");
        }
        Map mapA2 = AbstractC4929vm.a(this.c.b.f6642a);
        C4589jm c4589jm3 = C4589jm.f6516a;
        C4589jm.b("MainImageLoadSuccess", mapA2, EnumC4704nm.f6602a);
        return Unit.INSTANCE;
    }

    @Override // com.inmobi.media.G2
    public final Object a(FrameLayout frameLayout, C4609kd c4609kd) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C4392cl(this, frameLayout, null), c4609kd);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.inmobi.media.G2
    public final void a() {
        ViewParent parent = this.g.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        Picasso picasso = Ug.f6208a;
        Ug.b(this.f5883a).cancelTag(this.f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a6, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r11, r0, r7) == r8) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, ImageView imageView, ContinuationImpl continuationImpl) {
        C4448el c4448el;
        ImageView imageView2;
        Ref.BooleanRef booleanRef;
        List list2;
        if (continuationImpl instanceof C4448el) {
            c4448el = (C4448el) continuationImpl;
            int i = c4448el.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4448el.f = i - Integer.MIN_VALUE;
            } else {
                c4448el = new C4448el(this, continuationImpl);
            }
        }
        C4448el c4448el2 = c4448el;
        Object objWithContext = c4448el2.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4448el2.f;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            Z9 z9 = this.e;
            if (z9 != null) {
                z9.a("StaticExperienceManager", "loadImagesIntoImageView - attempting to load " + list.size() + " images");
            }
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C4504gl c4504gl = new C4504gl(this, null);
            c4448el2.f6417a = list;
            c4448el2.b = imageView;
            c4448el2.c = booleanRef2;
            c4448el2.f = 1;
            objWithContext = BuildersKt.withContext(main, c4504gl, c4448el2);
            if (objWithContext != coroutine_suspended) {
                imageView2 = imageView;
                booleanRef = booleanRef2;
                list2 = list;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
            return Unit.INSTANCE;
        }
        Ref.BooleanRef booleanRef3 = c4448el2.c;
        ImageView imageView3 = c4448el2.b;
        List list3 = c4448el2.f6417a;
        ResultKt.throwOnFailure(objWithContext);
        booleanRef = booleanRef3;
        list2 = list3;
        imageView2 = imageView3;
        CoroutineDispatcher io2 = Dispatchers.getIO();
        C4476fl c4476fl = new C4476fl(list2, this, booleanRef, imageView2, (Bitmap.Config) objWithContext, null);
        c4448el2.f6417a = null;
        c4448el2.b = null;
        c4448el2.c = null;
        c4448el2.f = 2;
    }

    public final void a(ImageView imageView, final Image image) {
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.inmobi.media.il$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4560il.a(this.f$0, image, view);
            }
        });
    }

    public static final void a(C4560il c4560il, Image image, View view) {
        Z9 z9 = c4560il.e;
        if (z9 != null) {
            z9.a("StaticExperienceManager", "Static Click Event");
        }
        BuildersKt__Builders_commonKt.launch$default(c4560il.b, null, null, new C4533hl(image, c4560il, null), 3, null);
    }
}
