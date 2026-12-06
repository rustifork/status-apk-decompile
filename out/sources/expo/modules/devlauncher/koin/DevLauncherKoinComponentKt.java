package expo.modules.devlauncher.koin;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: DevLauncherKoinComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001aR\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\n\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0004\u0018\u0001`\fH\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"optInject", "Lkotlin/Lazy;", "T", "", "Lexpo/modules/devlauncher/koin/DevLauncherKoinComponent;", "qualifier", "Lorg/koin/core/qualifier/Qualifier;", "mode", "Lkotlin/LazyThreadSafetyMode;", "parameters", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersHolder;", "Lorg/koin/core/parameter/ParametersDefinition;", "expo-dev-launcher_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DevLauncherKoinComponentKt {
    public static /* synthetic */ Lazy optInject$default(DevLauncherKoinComponent devLauncherKoinComponent, Qualifier qualifier, LazyThreadSafetyMode mode, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            qualifier = null;
        }
        if ((i & 2) != 0) {
            mode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(devLauncherKoinComponent, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.needClassReification();
        return LazyKt.lazy(mode, (Function0) new AnonymousClass1(devLauncherKoinComponent, qualifier, function0));
    }

    public static final /* synthetic */ <T> Lazy<T> optInject(DevLauncherKoinComponent devLauncherKoinComponent, Qualifier qualifier, LazyThreadSafetyMode mode, Function0<? extends ParametersHolder> function0) {
        Intrinsics.checkNotNullParameter(devLauncherKoinComponent, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.needClassReification();
        return LazyKt.lazy(mode, (Function0) new AnonymousClass1(devLauncherKoinComponent, qualifier, function0));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: expo.modules.devlauncher.koin.DevLauncherKoinComponentKt$optInject$1, reason: invalid class name */
    /* JADX INFO: compiled from: DevLauncherKoinComponent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    public static final class AnonymousClass1<T> implements Function0<T> {
        final /* synthetic */ Function0<ParametersHolder> $parameters;
        final /* synthetic */ Qualifier $qualifier;
        final /* synthetic */ DevLauncherKoinComponent $this_optInject;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(DevLauncherKoinComponent devLauncherKoinComponent, Qualifier qualifier, Function0<? extends ParametersHolder> function0) {
            this.$this_optInject = devLauncherKoinComponent;
            this.$qualifier = qualifier;
            this.$parameters = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            Scope rootScope;
            Class<Object> cls;
            try {
                DevLauncherKoinComponent devLauncherKoinComponent = this.$this_optInject;
                Qualifier qualifier = this.$qualifier;
                Function0<ParametersHolder> function0 = this.$parameters;
                if (devLauncherKoinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) devLauncherKoinComponent).getScope();
                    Intrinsics.reifiedOperationMarker(4, "T");
                    cls = Object.class;
                } else {
                    rootScope = devLauncherKoinComponent.getKoin().getScopeRegistry().getRootScope();
                    Intrinsics.reifiedOperationMarker(4, "T");
                    cls = Object.class;
                }
                return (T) rootScope.get(Reflection.getOrCreateKotlinClass(cls), qualifier, function0);
            } catch (Exception unused) {
                return null;
            }
        }
    }
}
