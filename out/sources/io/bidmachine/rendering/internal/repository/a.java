package io.bidmachine.rendering.internal.repository;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import io.bidmachine.rendering.Repository;
import io.bidmachine.rendering.model.Base64MediaSource;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MediaSource;
import io.bidmachine.rendering.model.UrlMediaSource;
import io.bidmachine.rendering.utils.NetworkRequest;
import io.bidmachine.util.ImageUtils;
import io.bidmachine.util.ImageUtilsKt;
import io.bidmachine.util.Utils;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Repository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function0 f11118a;
    private final CoroutineScope b;
    private final io.bidmachine.rendering.internal.f c;
    private final Lazy d;

    static final class A extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11119a;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        A(Object obj, Continuation continuation) {
            super(2, continuation);
            this.c = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((A) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new A(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f11119a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MediaFileCacheManager mediaFileCacheManagerB = a.this.b();
            if (mediaFileCacheManagerB != null) {
                mediaFileCacheManagerB.unholdMediaFiles(this.c);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC1834a implements NetworkRequest.Listener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Repository.ResultCallback f11120a;
        private final CoroutineScope b;
        private final io.bidmachine.rendering.internal.f c;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$a$a, reason: collision with other inner class name */
        static final class C1835a extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11121a;
            final /* synthetic */ Error c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1835a(Error error, Continuation continuation) {
                super(2, continuation);
                this.c = error;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C1835a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return AbstractC1834a.this.new C1835a(this.c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11121a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AbstractC1834a.this.f11120a.onError(this.c);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$a$b */
        static final class b extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11122a;
            final /* synthetic */ Object c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Object obj, Continuation continuation) {
                super(2, continuation);
                this.c = obj;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return AbstractC1834a.this.new b(this.c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11122a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AbstractC1834a.this.f11120a.onSuccess(this.c);
                return Unit.INSTANCE;
            }
        }

        public AbstractC1834a(Repository.ResultCallback resultCallback, CoroutineScope coroutineScope, io.bidmachine.rendering.internal.f coroutineDispatchers) {
            Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
            this.f11120a = resultCallback;
            this.b = coroutineScope;
            this.c = coroutineDispatchers;
        }

        public abstract Error a();

        @Override // io.bidmachine.rendering.utils.NetworkRequest.Listener
        public void onError(Error error) {
            Intrinsics.checkNotNullParameter(error, "error");
            BuildersKt__Builders_commonKt.launch$default(this.b, this.c.d(), null, new C1835a(error, null), 2, null);
        }

        @Override // io.bidmachine.rendering.utils.NetworkRequest.Listener
        public void onSuccess(Object obj) {
            if (obj != null) {
                BuildersKt__Builders_commonKt.launch$default(this.b, this.c.d(), null, new b(obj, null), 2, null);
            } else {
                onError(a());
            }
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaSource.DeliveryType.values().length];
            try {
                iArr[MediaSource.DeliveryType.PRELOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaSource.DeliveryType.STREAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final class c extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11123a;
        final /* synthetic */ Repository.ResultCallback b;
        final /* synthetic */ Error c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Repository.ResultCallback resultCallback, Error error, Continuation continuation) {
            super(2, continuation);
            this.b = resultCallback;
            this.c = error;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new c(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f11123a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.b.onError(this.c);
            return Unit.INSTANCE;
        }
    }

    static final class d extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11124a;
        final /* synthetic */ Repository.ResultCallback b;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Repository.ResultCallback resultCallback, Object obj, Continuation continuation) {
            super(2, continuation);
            this.b = resultCallback;
            this.c = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new d(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f11124a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.b.onSuccess(this.c);
            return Unit.INSTANCE;
        }
    }

    static final class e extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11125a;
        final /* synthetic */ MediaSource c;
        final /* synthetic */ Object d;
        final /* synthetic */ Repository.ResultCallback e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(MediaSource mediaSource, Object obj, Repository.ResultCallback resultCallback, Continuation continuation) {
            super(2, continuation);
            this.c = mediaSource;
            this.d = obj;
            this.e = resultCallback;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new e(this.c, this.d, this.e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
        
            if (r7.a(r2, r1, r6) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
        
            if (r1.a(r3, r7, (kotlin.coroutines.Continuation) r6) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objMo14681getImage0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11125a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                MediaSource mediaSource = this.c;
                Object obj2 = this.d;
                this.f11125a = 1;
                objMo14681getImage0E7RQCE = aVar.mo14681getImage0E7RQCE(mediaSource, obj2, this);
                if (objMo14681getImage0E7RQCE != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objMo14681getImage0E7RQCE = ((Result) obj).getValue();
            Bitmap bitmap = (Bitmap) (Result.m15030isFailureimpl(objMo14681getImage0E7RQCE) ? null : objMo14681getImage0E7RQCE);
            if (bitmap != null) {
                a aVar2 = a.this;
                Repository.ResultCallback resultCallback = this.e;
                this.f11125a = 2;
            } else {
                a aVar3 = a.this;
                Repository.ResultCallback resultCallback2 = this.e;
                Error.Companion companion = Error.INSTANCE;
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objMo14681getImage0E7RQCE);
                if (thM15027exceptionOrNullimpl == null) {
                    thM15027exceptionOrNullimpl = a.this.a();
                }
                Error errorCreate = companion.create(thM15027exceptionOrNullimpl);
                this.f11125a = 3;
            }
        }
    }

    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f11126a;
        int c;

        f(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f11126a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objMo14681getImage0E7RQCE = a.this.mo14681getImage0E7RQCE(null, null, this);
            return objMo14681getImage0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo14681getImage0E7RQCE : Result.m15023boximpl(objMo14681getImage0E7RQCE);
        }
    }

    static final class g extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11127a;
        final /* synthetic */ MediaSource b;
        final /* synthetic */ a c;
        final /* synthetic */ Object d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(MediaSource mediaSource, a aVar, Object obj, Continuation continuation) {
            super(2, continuation);
            this.b = mediaSource;
            this.c = aVar;
            this.d = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new g(this.b, this.c, this.d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
        
            if (r6 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
        
            if (r6 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11127a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BitmapFactory.Options optionsCreateDefaultBitmapFactoryOptions = ImageUtils.createDefaultBitmapFactoryOptions();
                optionsCreateDefaultBitmapFactoryOptions.inJustDecodeBounds = false;
                MediaSource mediaSource = this.b;
                if (mediaSource instanceof UrlMediaSource) {
                    Object obj2 = this.d;
                    this.f11127a = 1;
                    objA = this.c.a((UrlMediaSource) mediaSource, obj2, optionsCreateDefaultBitmapFactoryOptions, this);
                } else {
                    if (!(mediaSource instanceof Base64MediaSource)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f11127a = 2;
                    objA = this.c.a((Base64MediaSource) mediaSource, optionsCreateDefaultBitmapFactoryOptions, this);
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = ((Result) obj).getValue();
            }
            return Result.m15023boximpl(objA);
        }
    }

    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f11128a;
        int c;

        h(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f11128a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objA = a.this.a((UrlMediaSource) null, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    static final class i extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11129a;
        final /* synthetic */ UrlMediaSource c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(UrlMediaSource urlMediaSource, Continuation continuation) {
            super(2, continuation);
            this.c = urlMediaSource;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new i(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM14734getMediaFilegIAlus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11129a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaFileCacheManager mediaFileCacheManagerB = a.this.b();
                if (mediaFileCacheManagerB == null) {
                    Result.Companion companion = Result.INSTANCE;
                    objM14734getMediaFilegIAlus = Result.m15024constructorimpl(ResultKt.createFailure(new IllegalStateException("`MediaFileCacheManager` not found, check initialization")));
                } else {
                    List<String> urls = this.c.getUrls();
                    this.f11129a = 1;
                    objM14734getMediaFilegIAlus = mediaFileCacheManagerB.m14734getMediaFilegIAlus(urls, this);
                    if (objM14734getMediaFilegIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM14734getMediaFilegIAlus = ((Result) obj).getValue();
            }
            return Result.m15023boximpl(objM14734getMediaFilegIAlus);
        }
    }

    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f11130a;
        int c;

        j(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f11130a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objA = a.this.a((Base64MediaSource) null, (BitmapFactory.Options) null, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    static final class k extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11131a;
        final /* synthetic */ Base64MediaSource c;
        final /* synthetic */ BitmapFactory.Options d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Base64MediaSource base64MediaSource, BitmapFactory.Options options, Continuation continuation) {
            super(2, continuation);
            this.c = base64MediaSource;
            this.d = options;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new k(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM15024constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f11131a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Bitmap bitmapA = a.this.a(this.c.getBase64(), this.d);
            if (bitmapA != null) {
                Result.Companion companion = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(bitmapA);
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(new Exception("Can't decode image from base64")));
            }
            return Result.m15023boximpl(objM15024constructorimpl);
        }
    }

    static final class l extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f11132a;
        int c;

        l(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f11132a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objA = a.this.a((UrlMediaSource) null, (Object) null, (BitmapFactory.Options) null, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    static final class m extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11133a;
        Object b;
        int c;
        final /* synthetic */ UrlMediaSource e;
        final /* synthetic */ Object f;
        final /* synthetic */ BitmapFactory.Options g;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$m$a, reason: collision with other inner class name */
        static final class C1836a extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11134a;
            final /* synthetic */ File b;
            final /* synthetic */ BitmapFactory.Options c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1836a(File file, BitmapFactory.Options options, Continuation continuation) {
                super(2, continuation);
                this.b = file;
                this.c = options;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C1836a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C1836a(this.b, this.c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11134a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                File file = this.b;
                if (file != null) {
                    return ImageUtilsKt.decodeToBitmapSafely(file, this.c);
                }
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(UrlMediaSource urlMediaSource, Object obj, BitmapFactory.Options options, Continuation continuation) {
            super(2, continuation);
            this.e = urlMediaSource;
            this.f = obj;
            this.g = options;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new m(this.e, this.f, this.g, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object obj2;
            File file;
            Throwable thM15027exceptionOrNullimpl;
            Object objM15024constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.c;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                UrlMediaSource urlMediaSource = this.e;
                this.c = 1;
                objA = aVar.a(urlMediaSource, this);
                if (objA != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = (File) this.b;
                obj2 = this.f11133a;
                ResultKt.throwOnFailure(obj);
                Bitmap bitmap = (Bitmap) obj;
                if (file != null || bitmap == null) {
                    Result.Companion companion = Result.INSTANCE;
                    thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(obj2);
                    if (thM15027exceptionOrNullimpl == null) {
                        thM15027exceptionOrNullimpl = a.this.a();
                    }
                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl));
                } else {
                    MediaFileCacheManager mediaFileCacheManagerB = a.this.b();
                    if (mediaFileCacheManagerB != null) {
                        mediaFileCacheManagerB.holdMediaFile(file, this.f);
                    }
                    Result.Companion companion2 = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(bitmap);
                }
                return Result.m15023boximpl(objM15024constructorimpl);
            }
            ResultKt.throwOnFailure(obj);
            objA = ((Result) obj).getValue();
            obj2 = objA;
            File file2 = (File) (Result.m15030isFailureimpl(obj2) ? null : obj2);
            CoroutineDispatcher coroutineDispatcherB = a.this.c.b();
            C1836a c1836a = new C1836a(file2, this.g, null);
            this.f11133a = obj2;
            this.b = file2;
            this.c = 2;
            Object objWithContext = BuildersKt.withContext(coroutineDispatcherB, c1836a, this);
            if (objWithContext != coroutine_suspended) {
                file = file2;
                obj = objWithContext;
                Bitmap bitmap2 = (Bitmap) obj;
                if (file != null) {
                    Result.Companion companion3 = Result.INSTANCE;
                    thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(obj2);
                    if (thM15027exceptionOrNullimpl == null) {
                    }
                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl));
                }
                return Result.m15023boximpl(objM15024constructorimpl);
            }
            return coroutine_suspended;
        }
    }

    static final class n extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11135a;
        final /* synthetic */ UrlMediaSource c;
        final /* synthetic */ Object d;
        final /* synthetic */ Repository.ResultCallback e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(UrlMediaSource urlMediaSource, Object obj, Repository.ResultCallback resultCallback, Continuation continuation) {
            super(2, continuation);
            this.c = urlMediaSource;
            this.d = obj;
            this.e = resultCallback;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new n(this.c, this.d, this.e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
        
            if (r7.a(r2, r1, r6) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
        
            if (r1.a(r3, r7, (kotlin.coroutines.Continuation) r6) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objMo14682getImageUri0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11135a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                UrlMediaSource urlMediaSource = this.c;
                Object obj2 = this.d;
                this.f11135a = 1;
                objMo14682getImageUri0E7RQCE = aVar.mo14682getImageUri0E7RQCE(urlMediaSource, obj2, this);
                if (objMo14682getImageUri0E7RQCE != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objMo14682getImageUri0E7RQCE = ((Result) obj).getValue();
            Uri uri = (Uri) (Result.m15030isFailureimpl(objMo14682getImageUri0E7RQCE) ? null : objMo14682getImageUri0E7RQCE);
            if (uri != null) {
                a aVar2 = a.this;
                Repository.ResultCallback resultCallback = this.e;
                this.f11135a = 2;
            } else {
                a aVar3 = a.this;
                Repository.ResultCallback resultCallback2 = this.e;
                Error.Companion companion = Error.INSTANCE;
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objMo14682getImageUri0E7RQCE);
                if (thM15027exceptionOrNullimpl == null) {
                    thM15027exceptionOrNullimpl = a.this.a();
                }
                Error errorCreate = companion.create(thM15027exceptionOrNullimpl);
                this.f11135a = 3;
            }
        }
    }

    static final class o extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f11136a;
        int c;

        o(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f11136a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objMo14682getImageUri0E7RQCE = a.this.mo14682getImageUri0E7RQCE(null, null, this);
            return objMo14682getImageUri0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo14682getImageUri0E7RQCE : Result.m15023boximpl(objMo14682getImageUri0E7RQCE);
        }
    }

    static final class p extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11137a;
        final /* synthetic */ UrlMediaSource c;
        final /* synthetic */ Object d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(UrlMediaSource urlMediaSource, Object obj, Continuation continuation) {
            super(2, continuation);
            this.c = urlMediaSource;
            this.d = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((p) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new p(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object objM15024constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11137a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                UrlMediaSource urlMediaSource = this.c;
                this.f11137a = 1;
                objA = aVar.a(urlMediaSource, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = ((Result) obj).getValue();
            }
            File file = (File) (Result.m15030isFailureimpl(objA) ? null : objA);
            if (file != null) {
                MediaFileCacheManager mediaFileCacheManagerB = a.this.b();
                if (mediaFileCacheManagerB != null) {
                    mediaFileCacheManagerB.holdMediaFile(file, this.d);
                }
                Result.Companion companion = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(FileUtilsKt.toUri(file));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objA);
                if (thM15027exceptionOrNullimpl == null) {
                    thM15027exceptionOrNullimpl = a.this.a();
                }
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl));
            }
            return Result.m15023boximpl(objM15024constructorimpl);
        }
    }

    static final class q extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11138a;
        final /* synthetic */ MediaSource c;
        final /* synthetic */ Repository.ResultCallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(MediaSource mediaSource, Repository.ResultCallback resultCallback, Continuation continuation) {
            super(2, continuation);
            this.c = mediaSource;
            this.d = resultCallback;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((q) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new q(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11138a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                MediaSource mediaSource = this.c;
                Repository.ResultCallback resultCallback = this.d;
                this.f11138a = 1;
                if (aVar.a(mediaSource, resultCallback, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static final class r extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11139a;
        final /* synthetic */ MediaSource b;
        final /* synthetic */ a c;
        final /* synthetic */ Repository.ResultCallback d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(MediaSource mediaSource, a aVar, Repository.ResultCallback resultCallback, Continuation continuation) {
            super(2, continuation);
            this.b = mediaSource;
            this.c = aVar;
            this.d = resultCallback;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((r) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new r(this.b, this.c, this.d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
        
            if (r1.a(r3, r6, r5) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
        
            if (r6.a(r1, r2, (kotlin.coroutines.Continuation) r5) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11139a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaSource mediaSource = this.b;
                if (mediaSource instanceof UrlMediaSource) {
                    this.c.a((String) CollectionsKt.first((List) ((UrlMediaSource) mediaSource).getUrls()), new NetworkRequest.StringProcessor(), this.d, new Error("Uri is null"));
                } else if (mediaSource instanceof Base64MediaSource) {
                    String strDecodeBase64ToString$default = Utils.decodeBase64ToString$default(((Base64MediaSource) mediaSource).getBase64(), 0, 2, (Object) null);
                    if (strDecodeBase64ToString$default != null) {
                        a aVar = this.c;
                        Repository.ResultCallback resultCallback = this.d;
                        this.f11139a = 1;
                    } else {
                        a aVar2 = this.c;
                        Repository.ResultCallback resultCallback2 = this.d;
                        Error error = new Error("Can't decode string from base64");
                        this.f11139a = 2;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static final class s extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11140a;
        final /* synthetic */ MediaSource c;
        final /* synthetic */ Object d;
        final /* synthetic */ Repository.ResultCallback e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(MediaSource mediaSource, Object obj, Repository.ResultCallback resultCallback, Continuation continuation) {
            super(2, continuation);
            this.c = mediaSource;
            this.d = obj;
            this.e = resultCallback;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((s) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new s(this.c, this.d, this.e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
        
            if (r7.a(r2, r1, r6) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
        
            if (r1.a(r3, r7, (kotlin.coroutines.Continuation) r6) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objMo14683getVideo0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11140a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                MediaSource mediaSource = this.c;
                Object obj2 = this.d;
                this.f11140a = 1;
                objMo14683getVideo0E7RQCE = aVar.mo14683getVideo0E7RQCE(mediaSource, obj2, this);
                if (objMo14683getVideo0E7RQCE != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objMo14683getVideo0E7RQCE = ((Result) obj).getValue();
            Uri uri = (Uri) (Result.m15030isFailureimpl(objMo14683getVideo0E7RQCE) ? null : objMo14683getVideo0E7RQCE);
            if (uri != null) {
                a aVar2 = a.this;
                Repository.ResultCallback resultCallback = this.e;
                this.f11140a = 2;
            } else {
                a aVar3 = a.this;
                Repository.ResultCallback resultCallback2 = this.e;
                Error.Companion companion = Error.INSTANCE;
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objMo14683getVideo0E7RQCE);
                if (thM15027exceptionOrNullimpl == null) {
                    thM15027exceptionOrNullimpl = a.this.a();
                }
                Error errorCreate = companion.create(thM15027exceptionOrNullimpl);
                this.f11140a = 3;
            }
        }
    }

    static final class t extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f11141a;
        int c;

        t(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f11141a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objMo14683getVideo0E7RQCE = a.this.mo14683getVideo0E7RQCE(null, null, this);
            return objMo14683getVideo0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo14683getVideo0E7RQCE : Result.m15023boximpl(objMo14683getVideo0E7RQCE);
        }
    }

    static final class u extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11142a;
        final /* synthetic */ MediaSource b;
        final /* synthetic */ a c;
        final /* synthetic */ Object d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(MediaSource mediaSource, a aVar, Object obj, Continuation continuation) {
            super(2, continuation);
            this.b = mediaSource;
            this.c = aVar;
            this.d = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((u) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new u(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM15024constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11142a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaSource mediaSource = this.b;
                if (mediaSource instanceof UrlMediaSource) {
                    Object obj2 = this.d;
                    this.f11142a = 1;
                    objM15024constructorimpl = this.c.a((UrlMediaSource) mediaSource, obj2, this);
                    if (objM15024constructorimpl == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(new Exception("Unsupported media source type: " + this.b)));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM15024constructorimpl = ((Result) obj).getValue();
            }
            return Result.m15023boximpl(objM15024constructorimpl);
        }
    }

    static final class v extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f11143a;
        int c;

        v(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f11143a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objA = a.this.a((List) null, (Object) null, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    static final class w extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11144a;
        int b;
        final /* synthetic */ List d;
        final /* synthetic */ Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(List list, Object obj, Continuation continuation) {
            super(2, continuation);
            this.d = list;
            this.e = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((w) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new w(this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MediaFileCacheManager mediaFileCacheManager;
            Object value;
            Object objM15024constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaFileCacheManager mediaFileCacheManagerB = a.this.b();
                if (mediaFileCacheManagerB == null) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m15023boximpl(Result.m15024constructorimpl(ResultKt.createFailure(new Exception("`MediaFileCacheManager` not found, check initialization"))));
                }
                List<String> list = this.d;
                this.f11144a = mediaFileCacheManagerB;
                this.b = 1;
                Object objM14734getMediaFilegIAlus = mediaFileCacheManagerB.m14734getMediaFilegIAlus(list, this);
                if (objM14734getMediaFilegIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mediaFileCacheManager = mediaFileCacheManagerB;
                value = objM14734getMediaFilegIAlus;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaFileCacheManager = (MediaFileCacheManager) this.f11144a;
                ResultKt.throwOnFailure(obj);
                value = ((Result) obj).getValue();
            }
            File file = (File) (Result.m15030isFailureimpl(value) ? null : value);
            Uri uriSafely = file != null ? FileUtilsKt.toUriSafely(file) : null;
            if (uriSafely != null) {
                mediaFileCacheManager.holdMediaFile(file, this.e);
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(uriSafely);
            } else {
                Result.Companion companion3 = Result.INSTANCE;
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(value);
                if (thM15027exceptionOrNullimpl == null) {
                    thM15027exceptionOrNullimpl = a.this.a();
                }
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl));
            }
            return Result.m15023boximpl(objM15024constructorimpl);
        }
    }

    static final class x extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f11145a;
        int c;

        x(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f11145a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objA = a.this.a((UrlMediaSource) null, (Object) null, this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    static final class y extends Lambda implements Function0 {
        y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MediaFileCacheManager invoke() {
            return (MediaFileCacheManager) a.this.f11118a.invoke();
        }
    }

    public static final class z extends AbstractC1834a {
        final /* synthetic */ Error d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(Repository.ResultCallback resultCallback, Error error, CoroutineScope coroutineScope, io.bidmachine.rendering.internal.f fVar) {
            super(resultCallback, coroutineScope, fVar);
            this.d = error;
        }

        @Override // io.bidmachine.rendering.internal.repository.a.AbstractC1834a
        public Error a() {
            return this.d;
        }
    }

    public a(Function0 mediaFileCacheManagerProvider, CoroutineScope coroutineScope, io.bidmachine.rendering.internal.f coroutineDispatchers) {
        Intrinsics.checkNotNullParameter(mediaFileCacheManagerProvider, "mediaFileCacheManagerProvider");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        this.f11118a = mediaFileCacheManagerProvider;
        this.b = coroutineScope;
        this.c = coroutineDispatchers;
        this.d = LazyKt.lazy(new y());
    }

    @Override // io.bidmachine.rendering.Repository
    public void getImage(MediaSource mediaSource, Object mediaSourceHolder, Repository.ResultCallback resultCallback) {
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        Intrinsics.checkNotNullParameter(mediaSourceHolder, "mediaSourceHolder");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new e(mediaSource, mediaSourceHolder, resultCallback, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.rendering.Repository
    /* JADX INFO: renamed from: getImage-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo14681getImage0E7RQCE(MediaSource mediaSource, Object obj, Continuation continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.c = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        Object objWithContext = fVar.f11126a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherC = this.c.c();
            g gVar = new g(mediaSource, this, obj, null);
            fVar.c = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherC, gVar, fVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    @Override // io.bidmachine.rendering.Repository
    public void getImageUri(UrlMediaSource mediaSource, Object mediaSourceHolder, Repository.ResultCallback resultCallback) {
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        Intrinsics.checkNotNullParameter(mediaSourceHolder, "mediaSourceHolder");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new n(mediaSource, mediaSourceHolder, resultCallback, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.rendering.Repository
    /* JADX INFO: renamed from: getImageUri-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo14682getImageUri0E7RQCE(UrlMediaSource urlMediaSource, Object obj, Continuation continuation) {
        o oVar;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i2 = oVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.c = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        }
        Object objWithContext = oVar.f11136a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = oVar.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherC = this.c.c();
            p pVar = new p(urlMediaSource, obj, null);
            oVar.c = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherC, pVar, oVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    @Override // io.bidmachine.rendering.Repository
    public void getString(MediaSource mediaSource, Object mediaSourceHolder, Repository.ResultCallback resultCallback) {
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        Intrinsics.checkNotNullParameter(mediaSourceHolder, "mediaSourceHolder");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new q(mediaSource, resultCallback, null), 3, null);
    }

    @Override // io.bidmachine.rendering.Repository
    public void getVideo(MediaSource mediaSource, Object mediaSourceHolder, Repository.ResultCallback resultCallback) {
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        Intrinsics.checkNotNullParameter(mediaSourceHolder, "mediaSourceHolder");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new s(mediaSource, mediaSourceHolder, resultCallback, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.rendering.Repository
    /* JADX INFO: renamed from: getVideo-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo14683getVideo0E7RQCE(MediaSource mediaSource, Object obj, Continuation continuation) {
        t tVar;
        if (continuation instanceof t) {
            tVar = (t) continuation;
            int i2 = tVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tVar.c = i2 - Integer.MIN_VALUE;
            } else {
                tVar = new t(continuation);
            }
        }
        Object objWithContext = tVar.f11141a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = tVar.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherC = this.c.c();
            u uVar = new u(mediaSource, this, obj, null);
            tVar.c = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherC, uVar, tVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    @Override // io.bidmachine.rendering.Repository
    public void unholdMediaFiles(Object mediaSourceHolder) {
        Intrinsics.checkNotNullParameter(mediaSourceHolder, "mediaSourceHolder");
        BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new A(mediaSourceHolder, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaFileCacheManager b() {
        return (MediaFileCacheManager) this.d.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(UrlMediaSource urlMediaSource, Continuation continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.c = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        Object objWithContext = hVar.f11128a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherC = this.c.c();
            i iVar = new i(urlMediaSource, null);
            hVar.c = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherC, iVar, hVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(UrlMediaSource urlMediaSource, Object obj, BitmapFactory.Options options, Continuation continuation) {
        l lVar;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i2 = lVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lVar.c = i2 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        }
        Object objWithContext = lVar.f11132a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = lVar.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherC = this.c.c();
            m mVar = new m(urlMediaSource, obj, options, null);
            lVar.c = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherC, mVar, lVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Base64MediaSource base64MediaSource, BitmapFactory.Options options, Continuation continuation) {
        j jVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.c = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        }
        Object objWithContext = jVar.f11130a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherB = this.c.b();
            k kVar = new k(base64MediaSource, options, null);
            jVar.c = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherB, kVar, jVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    public final Bitmap a(String base64, BitmapFactory.Options options) {
        Intrinsics.checkNotNullParameter(base64, "base64");
        Intrinsics.checkNotNullParameter(options, "options");
        byte[] bArrDecodeBase64$default = UtilsKt.decodeBase64$default(base64, 0, 1, (Object) null);
        if (bArrDecodeBase64$default != null) {
            return ImageUtils.decodeBytesToBitmapSafely(bArrDecodeBase64$default, options);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(UrlMediaSource urlMediaSource, Object obj, Continuation continuation) {
        x xVar;
        if (continuation instanceof x) {
            xVar = (x) continuation;
            int i2 = xVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xVar.c = i2 - Integer.MIN_VALUE;
            } else {
                xVar = new x(continuation);
            }
        }
        Object obj2 = xVar.f11145a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = xVar.c;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
            return ((Result) obj2).getValue();
        }
        ResultKt.throwOnFailure(obj2);
        List urls = urlMediaSource.getUrls();
        int i4 = b.$EnumSwitchMapping$0[urlMediaSource.getDeliveryType().ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                return a((String) CollectionsKt.first(urls));
            }
            throw new NoWhenBranchMatchedException();
        }
        xVar.c = 1;
        Object objA = a(urls, obj, xVar);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, Object obj, Continuation continuation) {
        v vVar;
        if (continuation instanceof v) {
            vVar = (v) continuation;
            int i2 = vVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vVar.c = i2 - Integer.MIN_VALUE;
            } else {
                vVar = new v(continuation);
            }
        }
        Object objWithContext = vVar.f11143a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = vVar.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherC = this.c.c();
            w wVar = new w(list, obj, null);
            vVar.c = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherC, wVar, vVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    public final Object a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            Uri validUri = Utils.getValidUri(url);
            if (validUri != null) {
                return Result.m15024constructorimpl(validUri);
            }
            throw new Exception("Can't parse video stream url - " + url);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object a(MediaSource mediaSource, Repository.ResultCallback resultCallback, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.c.c(), new r(mediaSource, this, resultCallback, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void a(String url, NetworkRequest.ResponseProcessor processor, Repository.ResultCallback resultCallback, Error error) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        Intrinsics.checkNotNullParameter(error, "error");
        new NetworkRequest.Builder(url, NetworkRequest.Method.Get).setResponseTransformer(processor).setListener(new z(resultCallback, error, this.b, this.c)).send();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(Repository.ResultCallback resultCallback, Object obj, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.c.d(), new d(resultCallback, obj, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(Repository.ResultCallback resultCallback, Error error, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.c.d(), new c(resultCallback, error, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Exception a() {
        return new Exception("Unknown error");
    }
}
