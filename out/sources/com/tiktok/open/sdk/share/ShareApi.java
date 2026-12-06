package com.tiktok.open.sdk.share;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailability;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.tiktok.open.sdk.core.appcheck.ITikTokAppCheck;
import com.tiktok.open.sdk.core.appcheck.TikTokAppCheckUtil;
import com.tiktok.open.sdk.share.constants.Keys;
import com.tiktok.open.sdk.share.constants.LocaleMappings;
import com.tiktok.open.sdk.share.constants.OneLinkConstants;
import com.tiktok.open.sdk.share.model.LaunchResult;
import com.tiktok.open.sdk.share.model.MediaContent;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: ShareApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\u0014\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\fH\u0002J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0018\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/tiktok/open/sdk/share/ShareApi;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "composeUrl", "Landroid/net/Uri$Builder;", "gaId", "", DiagnosticsTracker.HOST_KEY, "endpoint", "getHostAndEndpoint", "Lkotlin/Pair;", "getShareContentAction", "mediaContent", "Lcom/tiktok/open/sdk/share/model/MediaContent;", "getShareContentType", "getShareResponseFromIntent", "Lcom/tiktok/open/sdk/share/ShareResponse;", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "openLandOption", "", "share", "Lcom/tiktok/open/sdk/share/model/LaunchResult;", "request", "Lcom/tiktok/open/sdk/share/ShareRequest;", "", "packageName", "tiktok-open-sdk-share_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShareApi {
    private final Activity activity;

    public ShareApi(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    public final LaunchResult share(ShareRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ITikTokAppCheck installedTikTokApp = TikTokAppCheckUtil.INSTANCE.getInstalledTikTokApp(this.activity);
        if (installedTikTokApp != null) {
            share(request, installedTikTokApp.getAppPackageName());
            return new LaunchResult(0);
        }
        try {
            openLandOption();
            return new LaunchResult(0);
        } catch (Exception unused) {
            return new LaunchResult(-3);
        }
    }

    private final boolean share(ShareRequest request, String packageName) {
        if (!request.validate()) {
            return false;
        }
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setComponent(new ComponentName(packageName, "com.ss.android.ugc.aweme.share.SystemShareActivity"));
        intent.putExtras(request.toBundle());
        intent.setType(getShareContentType(request.getMediaContent()));
        intent.setAction(getShareContentAction(request.getMediaContent()));
        try {
            this.activity.startActivityForResult(intent, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final String getShareContentType(MediaContent mediaContent) {
        if (mediaContent.getMediaType() == MediaType.IMAGE) {
            return "image/*";
        }
        return "video/*";
    }

    private final String getShareContentAction(MediaContent mediaContent) {
        if (mediaContent.getMediaPaths().size() > 1) {
            return "android.intent.action.SEND_MULTIPLE";
        }
        return "android.intent.action.SEND";
    }

    public final ShareResponse getShareResponseFromIntent(Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        Integer numValueOf = extras == null ? null : Integer.valueOf(extras.getInt(Keys.Share.TYPE));
        if (numValueOf != null && numValueOf.intValue() == 4) {
            return ShareResponseKt.toShareResponse(extras);
        }
        return null;
    }

    private final Pair<String, String> getHostAndEndpoint() {
        if (LocaleMappings.INSTANCE.getTIKTOK_T_LOCALES().contains(Locale.getDefault().getCountry())) {
            return new Pair<>(OneLinkConstants.TIKTOK_T_PLAYSTORE_HOST, OneLinkConstants.TIKTOK_T_PLAYSTORE_ENDPOINT);
        }
        return new Pair<>(OneLinkConstants.TIKTOK_M_PLAYSTORE_HOST, OneLinkConstants.TIKTOK_M_PLAYSTORE_ENDPOINT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Uri.Builder composeUrl(String gaId, String host, String endpoint) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority(host).path(endpoint).appendQueryParameter("advertising_id", gaId);
        Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter, "Builder()\n            .scheme(SCHEMA_HTTPS)\n            .authority(host)\n            .path(endpoint)\n            .appendQueryParameter(\"advertising_id\", gaId)");
        return builderAppendQueryParameter;
    }

    private final void openLandOption() {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        Intrinsics.checkNotNullExpressionValue(googleApiAvailability, "getInstance()");
        Pair<String, String> hostAndEndpoint = getHostAndEndpoint();
        int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(this.activity);
        GlobalScope globalScope = GlobalScope.INSTANCE;
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        BuildersKt__Builders_commonKt.launch$default(globalScope, Dispatchers.getIO(), null, new AnonymousClass1(iIsGooglePlayServicesAvailable, this, hostAndEndpoint, null), 2, null);
    }

    /* JADX INFO: renamed from: com.tiktok.open.sdk.share.ShareApi$openLandOption$1, reason: invalid class name */
    /* JADX INFO: compiled from: ShareApi.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.tiktok.open.sdk.share.ShareApi$openLandOption$1", f = "ShareApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Pair<String, String> $hostAndEndpoint;
        final /* synthetic */ int $resultCode;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ShareApi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, ShareApi shareApi, Pair<String, String> pair, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$resultCode = i;
            this.this$0 = shareApi;
            this.$hostAndEndpoint = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$resultCode, this.this$0, this.$hostAndEndpoint, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            String strValueOf = "";
            if (this.$resultCode == 0) {
                try {
                    strValueOf = String.valueOf(AdvertisingIdClient.getAdvertisingIdInfo(this.this$0.activity).getId());
                } catch (Exception unused) {
                }
            }
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new C17201(this.this$0, strValueOf, this.$hostAndEndpoint, null), 2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tiktok.open.sdk.share.ShareApi$openLandOption$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ShareApi.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.tiktok.open.sdk.share.ShareApi$openLandOption$1$1", f = "ShareApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C17201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $gaId;
            final /* synthetic */ Pair<String, String> $hostAndEndpoint;
            int label;
            final /* synthetic */ ShareApi this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C17201(ShareApi shareApi, String str, Pair<String, String> pair, Continuation<? super C17201> continuation) {
                super(2, continuation);
                this.this$0 = shareApi;
                this.$gaId = str;
                this.$hostAndEndpoint = pair;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C17201(this.this$0, this.$gaId, this.$hostAndEndpoint, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C17201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    new CustomTabsIntent.Builder().build().launchUrl(this.this$0.activity, this.this$0.composeUrl(this.$gaId, this.$hostAndEndpoint.getFirst(), this.$hostAndEndpoint.getSecond()).build());
                } catch (Exception unused) {
                }
                return Unit.INSTANCE;
            }
        }
    }
}
