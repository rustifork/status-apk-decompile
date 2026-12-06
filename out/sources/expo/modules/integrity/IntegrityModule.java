package expo.modules.integrity;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import androidx.tracing.Trace;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.TypeConverterProvider;
import java.io.IOException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IntegrityModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0002J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b2\u0006\u0010\u0018\u001a\u00020\u0010H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lexpo/modules/integrity/IntegrityModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "integrityTokenProvider", "Lcom/google/android/play/core/integrity/StandardIntegrityManager$StandardIntegrityTokenProvider;", "integrityTokenException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "handleIntegrityError", "Lexpo/modules/integrity/IntegrityException;", "exception", "", "mapStandardIntegrityErrorCode", "", "errorCode", "", "handleHardwareAttestationError", "isHardwareAttestationSupported", "", "generateHardwareAttestedKey", "", "keyAlias", ClientData.KEY_CHALLENGE, "getAttestationCertificateChain", "", "Companion", "expo-app-integrity_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IntegrityModule extends Module {
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    private static final String PREPARE_INTEGRITY_TOKEN_PROVIDER_METHOD_NAME = "prepareIntegrityTokenProviderAsync";
    private static final String REQUEST_INTEGRITY_CHECK_METHOD_NAME = "requestIntegrityCheckAsync";
    private Exception integrityTokenException;
    private StandardIntegrityManager.StandardIntegrityTokenProvider integrityTokenProvider;

    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() {
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent2;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent;
        IntegrityModule integrityModule = this;
        Trace.beginSection("[ExpoModulesCore] " + (integrityModule.getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(integrityModule);
            moduleDefinitionBuilder.Name("ExpoAppIntegrity");
            ModuleDefinitionBuilder moduleDefinitionBuilder2 = moduleDefinitionBuilder;
            TypeConverterProvider converters = moduleDefinitionBuilder2.getConverters();
            AnyType[] anyTypeArr = new AnyType[1];
            AnyType anyType = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType == null) {
                anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunctionWithPromise$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters);
            }
            anyTypeArr[0] = anyType;
            AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent2 = new AsyncFunctionWithPromiseComponent(PREPARE_INTEGRITY_TOKEN_PROVIDER_METHOD_NAME, anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunctionWithPromise$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, final Promise promise) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    String str = (String) objArr[0];
                    Long longOrNull = StringsKt.toLongOrNull(str);
                    if (longOrNull == null) {
                        promise.reject(new IntegrityException(IntegrityErrorCodes.INVALID_PROJECT_NUMBER, "Invalid cloud project number: '" + str + "'. It must be a valid number.", null, 4, null));
                        return;
                    }
                    Context reactContext = this.this$0.getAppContext().getReactContext();
                    StandardIntegrityManager standardIntegrityManagerCreateStandard = IntegrityManagerFactory.createStandard(reactContext != null ? reactContext.getApplicationContext() : null);
                    Intrinsics.checkNotNullExpressionValue(standardIntegrityManagerCreateStandard, "createStandard(...)");
                    Task<StandardIntegrityManager.StandardIntegrityTokenProvider> taskPrepareIntegrityToken = standardIntegrityManagerCreateStandard.prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(longOrNull.longValue()).build());
                    final IntegrityModule integrityModule2 = this.this$0;
                    Task<StandardIntegrityManager.StandardIntegrityTokenProvider> taskAddOnSuccessListener = taskPrepareIntegrityToken.addOnSuccessListener(new IntegrityModule$sam$com_google_android_gms_tasks_OnSuccessListener$0(new Function1<StandardIntegrityManager.StandardIntegrityTokenProvider, Unit>() { // from class: expo.modules.integrity.IntegrityModule$definition$1$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(StandardIntegrityManager.StandardIntegrityTokenProvider standardIntegrityTokenProvider) {
                            invoke2(standardIntegrityTokenProvider);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(StandardIntegrityManager.StandardIntegrityTokenProvider standardIntegrityTokenProvider) {
                            integrityModule2.integrityTokenProvider = standardIntegrityTokenProvider;
                            integrityModule2.integrityTokenException = null;
                            promise.resolve();
                        }
                    }));
                    final IntegrityModule integrityModule3 = this.this$0;
                    taskAddOnSuccessListener.addOnFailureListener(new OnFailureListener() { // from class: expo.modules.integrity.IntegrityModule$definition$1$1$2
                        @Override // com.google.android.gms.tasks.OnFailureListener
                        public final void onFailure(Exception it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            integrityModule3.integrityTokenException = it;
                            promise.reject(integrityModule3.handleIntegrityError(it));
                        }
                    }).addOnCanceledListener(new OnCanceledListener() { // from class: expo.modules.integrity.IntegrityModule$definition$1$1$3
                        @Override // com.google.android.gms.tasks.OnCanceledListener
                        public final void onCanceled() {
                            promise.reject(new IntegrityException(IntegrityErrorCodes.CANCELLED, "Request cancelled", null, 4, null));
                        }
                    });
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            });
            moduleDefinitionBuilder2.getAsyncFunctions().put(PREPARE_INTEGRITY_TOKEN_PROVIDER_METHOD_NAME, asyncFunctionWithPromiseComponent2);
            ModuleDefinitionBuilder moduleDefinitionBuilder3 = moduleDefinitionBuilder;
            TypeConverterProvider converters2 = moduleDefinitionBuilder3.getConverters();
            AnyType[] anyTypeArr2 = new AnyType[1];
            AnyType anyType2 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType2 == null) {
                anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunctionWithPromise$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters2);
            }
            anyTypeArr2[0] = anyType2;
            AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent3 = new AsyncFunctionWithPromiseComponent(REQUEST_INTEGRITY_CHECK_METHOD_NAME, anyTypeArr2, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunctionWithPromise$4
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, final Promise promise) {
                    IntegrityException integrityException;
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    String str = (String) objArr[0];
                    StandardIntegrityManager.StandardIntegrityTokenProvider standardIntegrityTokenProvider = this.this$0.integrityTokenProvider;
                    if (standardIntegrityTokenProvider != null) {
                        Task<StandardIntegrityManager.StandardIntegrityToken> taskRequest = standardIntegrityTokenProvider.request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build());
                        Intrinsics.checkNotNullExpressionValue(taskRequest, "request(...)");
                        Task<StandardIntegrityManager.StandardIntegrityToken> taskAddOnSuccessListener = taskRequest.addOnSuccessListener(new IntegrityModule$sam$com_google_android_gms_tasks_OnSuccessListener$0(new Function1<StandardIntegrityManager.StandardIntegrityToken, Unit>() { // from class: expo.modules.integrity.IntegrityModule$definition$1$2$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(StandardIntegrityManager.StandardIntegrityToken standardIntegrityToken) {
                                invoke2(standardIntegrityToken);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(StandardIntegrityManager.StandardIntegrityToken response) {
                                Intrinsics.checkNotNullParameter(response, "response");
                                Promise promise2 = promise;
                                String str2 = response.token();
                                Intrinsics.checkNotNullExpressionValue(str2, "token(...)");
                                promise2.resolve(str2);
                            }
                        }));
                        final IntegrityModule integrityModule2 = this.this$0;
                        if (taskAddOnSuccessListener.addOnFailureListener(new OnFailureListener() { // from class: expo.modules.integrity.IntegrityModule$definition$1$2$1$2
                            @Override // com.google.android.gms.tasks.OnFailureListener
                            public final void onFailure(Exception exc) {
                                promise.reject(integrityModule2.handleIntegrityError(exc));
                            }
                        }).addOnCanceledListener(new OnCanceledListener() { // from class: expo.modules.integrity.IntegrityModule$definition$1$2$1$3
                            @Override // com.google.android.gms.tasks.OnCanceledListener
                            public final void onCanceled() {
                                promise.reject(new IntegrityException(IntegrityErrorCodes.CANCELLED, "Request cancelled", null, 4, null));
                            }
                        }) != null) {
                            return;
                        }
                    }
                    if (this.this$0.integrityTokenException != null) {
                        IntegrityModule integrityModule3 = this.this$0;
                        integrityException = integrityModule3.handleIntegrityError(integrityModule3.integrityTokenException);
                    } else {
                        integrityException = new IntegrityException(IntegrityErrorCodes.NOT_PREPARED, "Make sure prepareIntegrityTokenProviderAsync is called before requestIntegrityCheckAsync", null, 4, null);
                    }
                    promise.reject(integrityException);
                    Unit unit = Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            });
            moduleDefinitionBuilder3.getAsyncFunctions().put(REQUEST_INTEGRITY_CHECK_METHOD_NAME, asyncFunctionWithPromiseComponent3);
            moduleDefinitionBuilder.getAsyncFunctions().put("isHardwareAttestationSupportedAsync", new UntypedAsyncFunctionComponent("isHardwareAttestationSupportedAsync", new AnyType[0], new Function1<Object[], Object>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunctionWithoutArgs$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) throws IntegrityException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        return Boolean.valueOf(this.this$0.isHardwareAttestationSupported());
                    } catch (Exception e) {
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Failed to check hardware attestation support";
                        }
                        throw new IntegrityException(IntegrityErrorCodes.HARDWARE_ATTESTATION_NOT_SUPPORTED, message, e);
                    }
                }
            }));
            ModuleDefinitionBuilder moduleDefinitionBuilder4 = moduleDefinitionBuilder;
            TypeConverterProvider converters3 = moduleDefinitionBuilder4.getConverters();
            AnyType[] anyTypeArr3 = new AnyType[2];
            AnyType anyType3 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType3 == null) {
                anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunction$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters3);
            }
            anyTypeArr3[0] = anyType3;
            AnyType anyType4 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType4 == null) {
                anyType4 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunction$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters3);
            }
            anyTypeArr3[1] = anyType4;
            Function1<Object[], Unit> function1 = new Function1<Object[], Unit>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunction$3
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws IntegrityException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    try {
                        this.this$0.generateHardwareAttestedKey((String) obj, (String) objArr[1]);
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                        throw this.this$0.handleHardwareAttestationError(e);
                    }
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent = new StringAsyncFunctionComponent("generateHardwareAttestedKeyAsync", anyTypeArr3, function1);
                            } else {
                                untypedAsyncFunctionComponent = new UntypedAsyncFunctionComponent("generateHardwareAttestedKeyAsync", anyTypeArr3, function1);
                            }
                        } else {
                            untypedAsyncFunctionComponent = new FloatAsyncFunctionComponent("generateHardwareAttestedKeyAsync", anyTypeArr3, function1);
                        }
                    } else {
                        untypedAsyncFunctionComponent = new DoubleAsyncFunctionComponent("generateHardwareAttestedKeyAsync", anyTypeArr3, function1);
                    }
                } else {
                    untypedAsyncFunctionComponent = new BoolAsyncFunctionComponent("generateHardwareAttestedKeyAsync", anyTypeArr3, function1);
                }
            } else {
                untypedAsyncFunctionComponent = new IntAsyncFunctionComponent("generateHardwareAttestedKeyAsync", anyTypeArr3, function1);
            }
            moduleDefinitionBuilder4.getAsyncFunctions().put("generateHardwareAttestedKeyAsync", untypedAsyncFunctionComponent);
            ModuleDefinitionBuilder moduleDefinitionBuilder5 = moduleDefinitionBuilder;
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("getAttestationCertificateChainAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunction$4
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws IntegrityException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        try {
                            this.this$0.getAttestationCertificateChain((String) promise);
                        } catch (Exception e) {
                            throw this.this$0.handleHardwareAttestationError(e);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws IntegrityException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters4 = moduleDefinitionBuilder5.getConverters();
                AnyType[] anyTypeArr4 = new AnyType[1];
                AnyType anyType5 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
                if (anyType5 == null) {
                    anyType5 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunction$5
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }), converters4);
                }
                anyTypeArr4[0] = anyType5;
                Function1<Object[], List<? extends String>> function12 = new Function1<Object[], List<? extends String>>() { // from class: expo.modules.integrity.IntegrityModule$definition$lambda$6$$inlined$AsyncFunction$6
                    @Override // kotlin.jvm.functions.Function1
                    public final List<? extends String> invoke(Object[] objArr) throws IntegrityException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        try {
                            return this.this$0.getAttestationCertificateChain((String) objArr[0]);
                        } catch (Exception e) {
                            throw this.this$0.handleHardwareAttestationError(e);
                        }
                    }
                };
                if (!Intrinsics.areEqual(List.class, Integer.TYPE)) {
                    if (!Intrinsics.areEqual(List.class, Boolean.TYPE)) {
                        if (!Intrinsics.areEqual(List.class, Double.TYPE)) {
                            if (!Intrinsics.areEqual(List.class, Float.TYPE)) {
                                if (Intrinsics.areEqual(List.class, String.class)) {
                                    untypedAsyncFunctionComponent2 = new StringAsyncFunctionComponent("getAttestationCertificateChainAsync", anyTypeArr4, function12);
                                } else {
                                    untypedAsyncFunctionComponent2 = new UntypedAsyncFunctionComponent("getAttestationCertificateChainAsync", anyTypeArr4, function12);
                                }
                            } else {
                                untypedAsyncFunctionComponent2 = new FloatAsyncFunctionComponent("getAttestationCertificateChainAsync", anyTypeArr4, function12);
                            }
                        } else {
                            untypedAsyncFunctionComponent2 = new DoubleAsyncFunctionComponent("getAttestationCertificateChainAsync", anyTypeArr4, function12);
                        }
                    } else {
                        untypedAsyncFunctionComponent2 = new BoolAsyncFunctionComponent("getAttestationCertificateChainAsync", anyTypeArr4, function12);
                    }
                } else {
                    untypedAsyncFunctionComponent2 = new IntAsyncFunctionComponent("getAttestationCertificateChainAsync", anyTypeArr4, function12);
                }
                asyncFunctionWithPromiseComponent = untypedAsyncFunctionComponent2;
            }
            moduleDefinitionBuilder5.getAsyncFunctions().put("getAttestationCertificateChainAsync", asyncFunctionWithPromiseComponent);
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IntegrityException handleIntegrityError(Throwable exception) {
        String message;
        if (exception instanceof StandardIntegrityException) {
            StandardIntegrityException standardIntegrityException = (StandardIntegrityException) exception;
            String strMapStandardIntegrityErrorCode = mapStandardIntegrityErrorCode(standardIntegrityException.getErrorCode());
            String message2 = standardIntegrityException.getMessage();
            if (message2 == null) {
                message2 = "Unknown standard integrity error";
            }
            return new IntegrityException(strMapStandardIntegrityErrorCode, message2, exception);
        }
        if (exception == null || (message = exception.getMessage()) == null) {
            message = "Unknown error";
        }
        return new IntegrityException(IntegrityErrorCodes.UNKNOWN, message, exception);
    }

    private final String mapStandardIntegrityErrorCode(int errorCode) {
        if (errorCode == -100) {
            return IntegrityErrorCodes.INTERNAL_ERROR;
        }
        if (errorCode == -12) {
            return IntegrityErrorCodes.GOOGLE_SERVER_UNAVAILABLE;
        }
        if (errorCode == -3) {
            return IntegrityErrorCodes.NETWORK_ERROR;
        }
        if (errorCode == -2) {
            return IntegrityErrorCodes.PLAY_STORE_NOT_FOUND;
        }
        if (errorCode == -1) {
            return IntegrityErrorCodes.API_NOT_AVAILABLE;
        }
        if (errorCode != 0) {
            switch (errorCode) {
                case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                    return IntegrityErrorCodes.PROVIDER_INVALID;
                case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                    return IntegrityErrorCodes.CLIENT_TRANSIENT_ERROR;
                case -17:
                    return IntegrityErrorCodes.REQUEST_HASH_TOO_LONG;
                case -16:
                    return IntegrityErrorCodes.INVALID_PROJECT_NUMBER;
                case -15:
                    return IntegrityErrorCodes.PLAY_SERVICES_OUTDATED;
                case -14:
                    return IntegrityErrorCodes.PLAY_STORE_OUTDATED;
                default:
                    switch (errorCode) {
                        case -9:
                            return IntegrityErrorCodes.CANNOT_BIND_SERVICE;
                        case -8:
                            return IntegrityErrorCodes.TOO_MANY_REQUESTS;
                        case -7:
                            return IntegrityErrorCodes.APP_UID_MISMATCH;
                        case -6:
                            return IntegrityErrorCodes.PLAY_SERVICES_NOT_FOUND;
                        case -5:
                            return IntegrityErrorCodes.APP_NOT_INSTALLED;
                        default:
                            return IntegrityErrorCodes.UNKNOWN;
                    }
            }
        }
        return IntegrityErrorCodes.NO_ERROR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IntegrityException handleHardwareAttestationError(Throwable exception) {
        String message = exception.getMessage();
        if (message != null && StringsKt.contains((CharSequence) message, (CharSequence) "not supported", true)) {
            String message2 = exception.getMessage();
            if (message2 == null) {
                message2 = "Hardware attestation not supported";
            }
            return new IntegrityException(IntegrityErrorCodes.HARDWARE_ATTESTATION_NOT_SUPPORTED, message2, exception);
        }
        String message3 = exception.getMessage();
        if (message3 != null && StringsKt.contains((CharSequence) message3, (CharSequence) "key generation", true)) {
            String message4 = exception.getMessage();
            if (message4 == null) {
                message4 = "Key generation failed";
            }
            return new IntegrityException(IntegrityErrorCodes.HARDWARE_ATTESTATION_KEY_GENERATION_FAILED, message4, exception);
        }
        String message5 = exception.getMessage();
        if (message5 != null && StringsKt.contains((CharSequence) message5, (CharSequence) "certificate", true)) {
            String message6 = exception.getMessage();
            if (message6 == null) {
                message6 = "Certificate chain invalid";
            }
            return new IntegrityException(IntegrityErrorCodes.HARDWARE_ATTESTATION_CERTIFICATE_CHAIN_INVALID, message6, exception);
        }
        String message7 = exception.getMessage();
        if (message7 == null) {
            message7 = "Hardware attestation failed";
        }
        return new IntegrityException(IntegrityErrorCodes.HARDWARE_ATTESTATION_FAILED, message7, exception);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isHardwareAttestationSupported() throws NoSuchAlgorithmException, IOException, CertificateException {
        KeyStore.getInstance(ANDROID_KEYSTORE).load(null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void generateHardwareAttestedKey(String keyAlias, String challenge) throws Exception {
        try {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
            keyStore.load(null);
            if (keyStore.containsAlias(keyAlias)) {
                keyStore.deleteEntry(keyAlias);
            }
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", ANDROID_KEYSTORE);
            KeyGenParameterSpec.Builder digests = new KeyGenParameterSpec.Builder(keyAlias, 4).setDigests("SHA-256");
            byte[] bytes = challenge.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            KeyGenParameterSpec keyGenParameterSpecBuild = digests.setAttestationChallenge(bytes).build();
            Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
            keyPairGenerator.initialize(keyGenParameterSpecBuild);
            keyPairGenerator.generateKeyPair();
        } catch (Exception e) {
            throw new Exception("Failed to generate hardware-attested key: " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> getAttestationCertificateChain(String keyAlias) throws Exception {
        try {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
            keyStore.load(null);
            Certificate[] certificateChain = keyStore.getCertificateChain(keyAlias);
            if (certificateChain == null) {
                throw new Exception("No certificate chain found for key alias: " + keyAlias);
            }
            ArrayList arrayList = new ArrayList(certificateChain.length);
            for (Certificate certificate : certificateChain) {
                Intrinsics.checkNotNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add(Base64.encodeToString(((X509Certificate) certificate).getEncoded(), 2));
            }
            return arrayList;
        } catch (Exception e) {
            throw new Exception("Failed to get certificate chain: " + e.getMessage(), e);
        }
    }
}
