package expo.modules.sqlite;

import android.content.Context;
import android.net.Uri;
import androidx.core.net.UriKt;
import androidx.core.os.BundleKt;
import androidx.tracing.Trace;
import com.amazon.device.iap.internal.c.b;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.classcomponent.ClassComponentBuilder;
import expo.modules.kotlin.events.BasicEventListener;
import expo.modules.kotlin.events.EventName;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.objects.ConstantComponentBuilder;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.TypeConverterProvider;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SQLiteModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 U2\u00020\u0001:\u0001UB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0018\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0012H\u0002J\u0018\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0012H\u0002J \u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u0012H\u0002JV\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020%0$2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u00062\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010%0$2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00160$2\u0006\u0010(\u001a\u00020\bH\u0002J&\u0010)\u001a\u0010\u0012\u0004\u0012\u00020%\u0018\u00010*j\u0004\u0018\u0001`+2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J(\u0010,\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020%0*j\u0002`+0-2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0018\u0010.\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0018\u0010/\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u00100\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\"\u00101\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u00104\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u00105\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J(\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0012H\u0002J\u0010\u0010;\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010<\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"H\u0002J \u0010=\u001a\u00020>2\u0006\u0010!\u001a\u00020\"2\u0006\u0010?\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\bH\u0002J\u0010\u0010@\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0012\u0010A\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u001e\u0010B\u001a\u0004\u0018\u00010\u00062\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0DH\u0002J\u000e\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060-H\u0002J\u0010\u0010F\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J \u0010G\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u0012H\u0002J\"\u0010K\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010H\u001a\u00020I2\b\u0010L\u001a\u0004\u0018\u00010\u0012H\u0002J \u0010M\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010H\u001a\u00020I2\u0006\u0010N\u001a\u00020\bH\u0002J\u0018\u0010O\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010H\u001a\u00020IH\u0002J\u0018\u0010P\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010H\u001a\u00020IH\u0002J\u0018\u0010Q\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010H\u001a\u00020IH\u0002J \u0010R\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010H\u001a\u00020I2\u0006\u0010S\u001a\u00020\u0016H\u0002J \u0010T\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010H\u001a\u00020I2\u0006\u0010S\u001a\u00020\u0016H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lexpo/modules/sqlite/SQLiteModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "cachedDatabases", "", "Lexpo/modules/sqlite/NativeDatabase;", "hasListeners", "", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "moduleCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "ensureDatabasePathExists", "", "databasePath", "deserializeDatabase", "serializedData", "", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lexpo/modules/sqlite/OpenDatabaseOptions;", "initDb", "", "database", "exec", "source", "serialize", "databaseName", "prepareStatement", "statement", "Lexpo/modules/sqlite/NativeStatement;", "run", "", "", "bindParams", "bindBlobParams", "shouldPassAsArray", "step", "Ljava/util/ArrayList;", "Lexpo/modules/sqlite/SQLiteColumnValues;", "getAll", "", b.au, "finalize", "addUpdateHook", "loadExtension", "libPath", "entryPoint", "closeDatabase", "deleteDatabase", "backupDatabase", "destDatabase", "destDatabaseName", "sourceDatabase", "sourceDatabaseName", "maybeThrowForClosedDatabase", "maybeThrowForFinalizedStatement", "getBindParamIndex", "", "key", "addCachedDatabase", "removeCachedDatabase", "findCachedDatabase", "predicate", "Lkotlin/Function1;", "removeAllCachedDatabases", "maybeFinalizeAllStatements", "sessionCreate", "session", "Lexpo/modules/sqlite/NativeSession;", "dbName", "sessionAttach", "table", "sessionEnable", "enabled", "sessionClose", "sessionCreateChangeset", "sessionCreateInvertedChangeset", "sessionApplyChangeset", "changeset", "sessionInvertChangeset", "Companion", "expo-sqlite_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SQLiteModule extends Module {
    private static final String TAG = "SQLiteModule";
    private boolean hasListeners;
    private final List<NativeDatabase> cachedDatabases = new ArrayList();
    private final CoroutineScope moduleCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() throws Exceptions.ReactContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.ReactContextLost();
    }

    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() {
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent2;
        int i;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent3;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent4;
        ModuleDefinitionBuilder moduleDefinitionBuilder;
        AnyType anyType;
        ClassComponentBuilder classComponentBuilder;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent5;
        ModuleDefinitionBuilder moduleDefinitionBuilder2;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent6;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent2;
        ClassComponentBuilder classComponentBuilder2;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent7;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent3;
        ClassComponentBuilder classComponentBuilder3;
        ClassComponentBuilder classComponentBuilder4;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent8;
        Object obj;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent9;
        ClassComponentBuilder classComponentBuilder5;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent10;
        ClassComponentBuilder classComponentBuilder6;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent11;
        ClassComponentBuilder classComponentBuilder7;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent12;
        ClassComponentBuilder classComponentBuilder8;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent13;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent4;
        ClassComponentBuilder classComponentBuilder9;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent14;
        ModuleDefinitionBuilder moduleDefinitionBuilder3;
        ClassComponentBuilder classComponentBuilder10;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent15;
        ClassComponentBuilder classComponentBuilder11;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent16;
        ClassComponentBuilder classComponentBuilder12;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent17;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent5;
        ClassComponentBuilder classComponentBuilder13;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent18;
        ClassComponentBuilder classComponentBuilder14;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent19;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent20;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent21;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent22;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent23;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent24;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent25;
        SQLiteModule sQLiteModule = this;
        Trace.beginSection("[ExpoModulesCore] " + (sQLiteModule.getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder4 = new ModuleDefinitionBuilder(sQLiteModule);
            moduleDefinitionBuilder4.Name("ExpoSQLite");
            ConstantComponentBuilder constantComponentBuilder = new ConstantComponentBuilder("defaultDatabaseDirectory");
            constantComponentBuilder.setGetter(new Function0<String>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Constant$1
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() throws IOException {
                    return this.this$0.getContext().getFilesDir().getCanonicalPath() + File.separator + "SQLite";
                }
            });
            moduleDefinitionBuilder4.getConstants().put("defaultDatabaseDirectory", constantComponentBuilder);
            ConstantComponentBuilder constantComponentBuilder2 = new ConstantComponentBuilder("bundledExtensions");
            constantComponentBuilder2.setGetter(new Function0<Map<String, ? extends Map<String, ? extends String>>>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Constant$2
                @Override // kotlin.jvm.functions.Function0
                public final Map<String, ? extends Map<String, ? extends String>> invoke() {
                    return MapsKt.build(MapsKt.createMapBuilder());
                }
            });
            moduleDefinitionBuilder4.getConstants().put("bundledExtensions", constantComponentBuilder2);
            moduleDefinitionBuilder4.Events("onDatabaseChange");
            moduleDefinitionBuilder4.OnStartObserving(new Function0<Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$1$3
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.hasListeners = true;
                }
            });
            moduleDefinitionBuilder4.OnStopObserving(new Function0<Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$1$4
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.hasListeners = false;
                }
            });
            moduleDefinitionBuilder4.getEventListeners().put(EventName.MODULE_DESTROY, new BasicEventListener(EventName.MODULE_DESTROY, new Function0<Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$OnDestroy$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    try {
                        Iterator it = this.this$0.removeAllCachedDatabases().iterator();
                        while (it.hasNext()) {
                            this.this$0.closeDatabase((NativeDatabase) it.next());
                        }
                    } catch (Throwable unused) {
                    }
                }
            }));
            ModuleDefinitionBuilder moduleDefinitionBuilder5 = moduleDefinitionBuilder4;
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("deleteDatabaseAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws DatabaseNotFoundException, DeleteDatabaseFileException, DeleteDatabaseException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        this.this$0.deleteDatabase((String) promise);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws DatabaseNotFoundException, DeleteDatabaseFileException, DeleteDatabaseException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters = moduleDefinitionBuilder5.getConverters();
                AnyType[] anyTypeArr = new AnyType[1];
                AnyType anyType2 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
                if (anyType2 == null) {
                    anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }), converters);
                }
                anyTypeArr[0] = anyType2;
                Function1<Object[], Unit> function1 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) throws DatabaseNotFoundException, DeleteDatabaseFileException, DeleteDatabaseException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        this.this$0.deleteDatabase((String) objArr[0]);
                        return Unit.INSTANCE;
                    }
                };
                if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                            if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                                if (Intrinsics.areEqual(Unit.class, String.class)) {
                                    untypedAsyncFunctionComponent = new StringAsyncFunctionComponent("deleteDatabaseAsync", anyTypeArr, function1);
                                } else {
                                    untypedAsyncFunctionComponent = new UntypedAsyncFunctionComponent("deleteDatabaseAsync", anyTypeArr, function1);
                                }
                            } else {
                                untypedAsyncFunctionComponent = new FloatAsyncFunctionComponent("deleteDatabaseAsync", anyTypeArr, function1);
                            }
                        } else {
                            untypedAsyncFunctionComponent = new DoubleAsyncFunctionComponent("deleteDatabaseAsync", anyTypeArr, function1);
                        }
                    } else {
                        untypedAsyncFunctionComponent = new BoolAsyncFunctionComponent("deleteDatabaseAsync", anyTypeArr, function1);
                    }
                } else {
                    untypedAsyncFunctionComponent = new IntAsyncFunctionComponent("deleteDatabaseAsync", anyTypeArr, function1);
                }
                asyncFunctionWithPromiseComponent = untypedAsyncFunctionComponent;
            }
            moduleDefinitionBuilder5.getAsyncFunctions().put("deleteDatabaseAsync", asyncFunctionWithPromiseComponent);
            asyncFunctionWithPromiseComponent.runOnQueue(this.moduleCoroutineScope);
            ModuleDefinitionBuilder moduleDefinitionBuilder6 = moduleDefinitionBuilder4;
            TypeConverterProvider converters2 = moduleDefinitionBuilder6.getConverters();
            AnyType[] anyTypeArr2 = new AnyType[1];
            AnyType anyType3 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType3 == null) {
                anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Function$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters2);
            }
            anyTypeArr2[0] = anyType3;
            ReturnTypeProvider returnTypeProvider = ReturnTypeProvider.INSTANCE;
            ReturnType returnType = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType == null) {
                returnType = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType);
            }
            moduleDefinitionBuilder6.getSyncFunctions().put("deleteDatabaseSync", new SyncFunctionComponent("deleteDatabaseSync", anyTypeArr2, returnType, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Function$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws DatabaseNotFoundException, DeleteDatabaseFileException, DeleteDatabaseException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    this.this$0.deleteDatabase((String) objArr[0]);
                    return Unit.INSTANCE;
                }
            }));
            ModuleDefinitionBuilder moduleDefinitionBuilder7 = moduleDefinitionBuilder4;
            TypeConverterProvider converters3 = moduleDefinitionBuilder7.getConverters();
            AnyType[] anyTypeArr3 = new AnyType[3];
            AnyType anyType4 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType4 == null) {
                anyType4 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters3);
            }
            anyTypeArr3[0] = anyType4;
            AnyType anyType5 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType5 == null) {
                anyType5 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters3);
            }
            anyTypeArr3[1] = anyType5;
            AnyType anyType6 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), false));
            if (anyType6 == null) {
                anyType6 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Boolean.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Boolean.TYPE);
                    }
                }), converters3);
            }
            anyTypeArr3[2] = anyType6;
            Function1<Object[], Unit> function12 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$7
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws OpenDatabaseException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                    String str = (String) obj3;
                    File file = new File(this.this$0.ensureDatabasePathExists((String) obj2));
                    if (!file.exists() || zBooleanValue) {
                        File file2 = UriKt.toFile(Uri.parse(str));
                        if (!file2.isFile()) {
                            throw new OpenDatabaseException(str, null, 2, null);
                        }
                        FilesKt.copyTo$default(file2, file, zBooleanValue, 0, 4, null);
                    }
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent2 = new StringAsyncFunctionComponent("importAssetDatabaseAsync", anyTypeArr3, function12);
                            } else {
                                untypedAsyncFunctionComponent2 = new UntypedAsyncFunctionComponent("importAssetDatabaseAsync", anyTypeArr3, function12);
                            }
                        } else {
                            untypedAsyncFunctionComponent2 = new FloatAsyncFunctionComponent("importAssetDatabaseAsync", anyTypeArr3, function12);
                        }
                    } else {
                        untypedAsyncFunctionComponent2 = new DoubleAsyncFunctionComponent("importAssetDatabaseAsync", anyTypeArr3, function12);
                    }
                } else {
                    untypedAsyncFunctionComponent2 = new BoolAsyncFunctionComponent("importAssetDatabaseAsync", anyTypeArr3, function12);
                }
            } else {
                untypedAsyncFunctionComponent2 = new IntAsyncFunctionComponent("importAssetDatabaseAsync", anyTypeArr3, function12);
            }
            moduleDefinitionBuilder7.getAsyncFunctions().put("importAssetDatabaseAsync", untypedAsyncFunctionComponent2);
            untypedAsyncFunctionComponent2.runOnQueue(this.moduleCoroutineScope);
            ModuleDefinitionBuilder moduleDefinitionBuilder8 = moduleDefinitionBuilder4;
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                untypedAsyncFunctionComponent3 = new AsyncFunctionWithPromiseComponent("ensureDatabasePathExistsAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$8
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws OpenDatabaseException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        this.this$0.ensureDatabasePathExists((String) promise);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws OpenDatabaseException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
                i = 2;
            } else {
                TypeConverterProvider converters4 = moduleDefinitionBuilder8.getConverters();
                AnyType[] anyTypeArr4 = new AnyType[1];
                i = 2;
                AnyType anyType7 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
                if (anyType7 == null) {
                    anyType7 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$9
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }), converters4);
                }
                anyTypeArr4[0] = anyType7;
                Function1<Object[], String> function13 = new Function1<Object[], String>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$10
                    @Override // kotlin.jvm.functions.Function1
                    public final String invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        return this.this$0.ensureDatabasePathExists((String) objArr[0]);
                    }
                };
                if (!Intrinsics.areEqual(String.class, Integer.TYPE)) {
                    if (!Intrinsics.areEqual(String.class, Boolean.TYPE)) {
                        if (!Intrinsics.areEqual(String.class, Double.TYPE)) {
                            if (!Intrinsics.areEqual(String.class, Float.TYPE)) {
                                if (Intrinsics.areEqual(String.class, String.class)) {
                                    untypedAsyncFunctionComponent3 = new StringAsyncFunctionComponent("ensureDatabasePathExistsAsync", anyTypeArr4, function13);
                                } else {
                                    untypedAsyncFunctionComponent3 = new UntypedAsyncFunctionComponent("ensureDatabasePathExistsAsync", anyTypeArr4, function13);
                                }
                            } else {
                                untypedAsyncFunctionComponent3 = new FloatAsyncFunctionComponent("ensureDatabasePathExistsAsync", anyTypeArr4, function13);
                            }
                        } else {
                            untypedAsyncFunctionComponent3 = new DoubleAsyncFunctionComponent("ensureDatabasePathExistsAsync", anyTypeArr4, function13);
                        }
                    } else {
                        untypedAsyncFunctionComponent3 = new BoolAsyncFunctionComponent("ensureDatabasePathExistsAsync", anyTypeArr4, function13);
                    }
                } else {
                    untypedAsyncFunctionComponent3 = new IntAsyncFunctionComponent("ensureDatabasePathExistsAsync", anyTypeArr4, function13);
                }
            }
            moduleDefinitionBuilder8.getAsyncFunctions().put("ensureDatabasePathExistsAsync", untypedAsyncFunctionComponent3);
            untypedAsyncFunctionComponent3.runOnQueue(this.moduleCoroutineScope);
            ModuleDefinitionBuilder moduleDefinitionBuilder9 = moduleDefinitionBuilder4;
            TypeConverterProvider converters5 = moduleDefinitionBuilder9.getConverters();
            AnyType[] anyTypeArr5 = new AnyType[1];
            AnyType anyType8 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType8 == null) {
                anyType8 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Function$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters5);
            }
            anyTypeArr5[0] = anyType8;
            ReturnTypeProvider returnTypeProvider2 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType2 = returnTypeProvider2.getTypes().get(Reflection.getOrCreateKotlinClass(String.class));
            if (returnType2 == null) {
                returnType2 = new ReturnType(Reflection.getOrCreateKotlinClass(String.class));
                returnTypeProvider2.getTypes().put(Reflection.getOrCreateKotlinClass(String.class), returnType2);
            }
            moduleDefinitionBuilder9.getSyncFunctions().put("ensureDatabasePathExistsSync", new SyncFunctionComponent("ensureDatabasePathExistsSync", anyTypeArr5, returnType2, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Function$4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return this.this$0.ensureDatabasePathExists((String) objArr[0]);
                }
            }));
            ModuleDefinitionBuilder moduleDefinitionBuilder10 = moduleDefinitionBuilder4;
            TypeConverterProvider converters6 = moduleDefinitionBuilder10.getConverters();
            AnyType[] anyTypeArr6 = new AnyType[4];
            AnyType anyType9 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType9 == null) {
                anyType9 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters6);
            }
            anyTypeArr6[0] = anyType9;
            AnyType anyType10 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType10 == null) {
                anyType10 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$12
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters6);
            }
            anyTypeArr6[1] = anyType10;
            AnyType anyType11 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType11 == null) {
                anyType11 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters6);
            }
            anyTypeArr6[i] = anyType11;
            AnyType anyType12 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType12 == null) {
                anyType12 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters6);
            }
            anyTypeArr6[3] = anyType12;
            Function1<Object[], Unit> function14 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$AsyncFunction$15
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    String str = (String) objArr[3];
                    NativeDatabase nativeDatabase = (NativeDatabase) obj2;
                    SQLiteModule sQLiteModule2 = this.this$0;
                    sQLiteModule2.backupDatabase(nativeDatabase, (String) obj3, (NativeDatabase) obj4, str);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent4 = new StringAsyncFunctionComponent("backupDatabaseAsync", anyTypeArr6, function14);
                            } else {
                                untypedAsyncFunctionComponent4 = new UntypedAsyncFunctionComponent("backupDatabaseAsync", anyTypeArr6, function14);
                            }
                        } else {
                            untypedAsyncFunctionComponent4 = new FloatAsyncFunctionComponent("backupDatabaseAsync", anyTypeArr6, function14);
                        }
                    } else {
                        untypedAsyncFunctionComponent4 = new DoubleAsyncFunctionComponent("backupDatabaseAsync", anyTypeArr6, function14);
                    }
                } else {
                    untypedAsyncFunctionComponent4 = new BoolAsyncFunctionComponent("backupDatabaseAsync", anyTypeArr6, function14);
                }
            } else {
                untypedAsyncFunctionComponent4 = new IntAsyncFunctionComponent("backupDatabaseAsync", anyTypeArr6, function14);
            }
            moduleDefinitionBuilder10.getAsyncFunctions().put("backupDatabaseAsync", untypedAsyncFunctionComponent4);
            untypedAsyncFunctionComponent4.runOnQueue(this.moduleCoroutineScope);
            ModuleDefinitionBuilder moduleDefinitionBuilder11 = moduleDefinitionBuilder4;
            TypeConverterProvider converters7 = moduleDefinitionBuilder11.getConverters();
            AnyType[] anyTypeArr7 = new AnyType[4];
            AnyType anyType13 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType13 == null) {
                anyType13 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Function$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters7);
            }
            anyTypeArr7[0] = anyType13;
            AnyType anyType14 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType14 == null) {
                anyType14 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Function$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters7);
            }
            anyTypeArr7[1] = anyType14;
            AnyType anyType15 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType15 == null) {
                anyType15 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Function$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters7);
            }
            anyTypeArr7[i] = anyType15;
            AnyType anyType16 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType16 == null) {
                anyType16 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Function$8
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters7);
            }
            anyTypeArr7[3] = anyType16;
            ReturnTypeProvider returnTypeProvider3 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType3 = returnTypeProvider3.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType3 == null) {
                returnType3 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider3.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType3);
            }
            moduleDefinitionBuilder11.getSyncFunctions().put("backupDatabaseSync", new SyncFunctionComponent("backupDatabaseSync", anyTypeArr7, returnType3, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Function$9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    String str = (String) objArr[3];
                    NativeDatabase nativeDatabase = (NativeDatabase) obj2;
                    SQLiteModule sQLiteModule2 = this.this$0;
                    sQLiteModule2.backupDatabase(nativeDatabase, (String) obj3, (NativeDatabase) obj4, str);
                    return Unit.INSTANCE;
                }
            }));
            ModuleDefinitionBuilder moduleDefinitionBuilder12 = moduleDefinitionBuilder4;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(NativeDatabase.class);
            Module module = moduleDefinitionBuilder12.getModule();
            if (module == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            AppContext appContext = module.getAppContext();
            String simpleName = JvmClassMappingKt.getJavaClass(orCreateKotlinClass).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            AnyType anyType17 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType17 == null) {
                moduleDefinitionBuilder = moduleDefinitionBuilder12;
                anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Class$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), null);
            } else {
                moduleDefinitionBuilder = moduleDefinitionBuilder12;
                anyType = anyType17;
            }
            ClassComponentBuilder classComponentBuilder15 = new ClassComponentBuilder(appContext, simpleName, orCreateKotlinClass, anyType, moduleDefinitionBuilder.getConverters());
            TypeConverterProvider converters8 = classComponentBuilder15.getConverters();
            AnyType[] anyTypeArr8 = new AnyType[3];
            AnyType anyType18 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType18 == null) {
                anyType18 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Constructor$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters8);
            }
            anyTypeArr8[0] = anyType18;
            AnyType anyType19 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(OpenDatabaseOptions.class), false));
            if (anyType19 == null) {
                anyType19 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(OpenDatabaseOptions.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Constructor$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(OpenDatabaseOptions.class);
                    }
                }), converters8);
            }
            anyTypeArr8[1] = anyType19;
            AnyType anyType20 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(byte[].class), true));
            if (anyType20 == null) {
                anyType20 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(byte[].class), true, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Constructor$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(byte[].class);
                    }
                }), converters8);
            }
            anyTypeArr8[i] = anyType20;
            ReturnTypeProvider returnTypeProvider4 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType4 = returnTypeProvider4.getTypes().get(Reflection.getOrCreateKotlinClass(Object.class));
            if (returnType4 == null) {
                returnType4 = new ReturnType(Reflection.getOrCreateKotlinClass(Object.class));
                returnTypeProvider4.getTypes().put(Reflection.getOrCreateKotlinClass(Object.class), returnType4);
            }
            classComponentBuilder15.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr8, returnType4, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Constructor$4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws OpenDatabaseException, SQLiteErrorException {
                    NativeDatabase nativeDatabaseDeserializeDatabase;
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    byte[] bArr = (byte[]) objArr[2];
                    final OpenDatabaseOptions openDatabaseOptions = (OpenDatabaseOptions) obj3;
                    final String str = (String) obj2;
                    if (bArr != null) {
                        nativeDatabaseDeserializeDatabase = this.this$0.deserializeDatabase(bArr, openDatabaseOptions);
                    } else {
                        NativeDatabase nativeDatabaseFindCachedDatabase = this.this$0.findCachedDatabase(new Function1<NativeDatabase, Boolean>() { // from class: expo.modules.sqlite.SQLiteModule$definition$1$13$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(NativeDatabase it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                return Boolean.valueOf(Intrinsics.areEqual(it.getDatabasePath(), str) && Intrinsics.areEqual(it.getOpenOptions(), openDatabaseOptions) && !openDatabaseOptions.getUseNewConnection());
                            }
                        });
                        if (nativeDatabaseFindCachedDatabase == null) {
                            String strEnsureDatabasePathExists = this.this$0.ensureDatabasePathExists(str);
                            NativeDatabase nativeDatabase = new NativeDatabase(str, openDatabaseOptions);
                            if (nativeDatabase.getRef().sqlite3_open(strEnsureDatabasePathExists) != 0) {
                                throw new OpenDatabaseException(str, null, 2, null);
                            }
                            nativeDatabaseDeserializeDatabase = nativeDatabase;
                        } else {
                            nativeDatabaseFindCachedDatabase.addRef$expo_sqlite_release();
                            return nativeDatabaseFindCachedDatabase;
                        }
                    }
                    this.this$0.addCachedDatabase(nativeDatabaseDeserializeDatabase);
                    return nativeDatabaseDeserializeDatabase;
                }
            }));
            ClassComponentBuilder classComponentBuilder16 = classComponentBuilder15;
            if (Intrinsics.areEqual(NativeDatabase.class, Promise.class)) {
                untypedAsyncFunctionComponent5 = new AsyncFunctionWithPromiseComponent("initAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws AccessClosedResourceException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        this.this$0.initDb((NativeDatabase) promise);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws AccessClosedResourceException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
                classComponentBuilder = classComponentBuilder16;
            } else {
                TypeConverterProvider converters9 = classComponentBuilder16.getConverters();
                AnyType[] anyTypeArr9 = new AnyType[1];
                AnyType anyType21 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
                if (anyType21 == null) {
                    classComponentBuilder = classComponentBuilder16;
                    anyType21 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(NativeDatabase.class);
                        }
                    }), converters9);
                } else {
                    classComponentBuilder = classComponentBuilder16;
                }
                anyTypeArr9[0] = anyType21;
                Function1<Object[], Unit> function15 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) throws AccessClosedResourceException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        this.this$0.initDb((NativeDatabase) objArr[0]);
                        return Unit.INSTANCE;
                    }
                };
                if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                            if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                                if (Intrinsics.areEqual(Unit.class, String.class)) {
                                    untypedAsyncFunctionComponent5 = new StringAsyncFunctionComponent("initAsync", anyTypeArr9, function15);
                                } else {
                                    untypedAsyncFunctionComponent5 = new UntypedAsyncFunctionComponent("initAsync", anyTypeArr9, function15);
                                }
                            } else {
                                untypedAsyncFunctionComponent5 = new FloatAsyncFunctionComponent("initAsync", anyTypeArr9, function15);
                            }
                        } else {
                            untypedAsyncFunctionComponent5 = new DoubleAsyncFunctionComponent("initAsync", anyTypeArr9, function15);
                        }
                    } else {
                        untypedAsyncFunctionComponent5 = new BoolAsyncFunctionComponent("initAsync", anyTypeArr9, function15);
                    }
                } else {
                    untypedAsyncFunctionComponent5 = new IntAsyncFunctionComponent("initAsync", anyTypeArr9, function15);
                }
            }
            classComponentBuilder.getAsyncFunctions().put("initAsync", untypedAsyncFunctionComponent5);
            untypedAsyncFunctionComponent5.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder17 = classComponentBuilder15;
            TypeConverterProvider converters10 = classComponentBuilder17.getConverters();
            AnyType[] anyTypeArr10 = new AnyType[1];
            AnyType anyType22 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType22 == null) {
                moduleDefinitionBuilder2 = moduleDefinitionBuilder4;
                anyType22 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters10);
            } else {
                moduleDefinitionBuilder2 = moduleDefinitionBuilder4;
            }
            anyTypeArr10[0] = anyType22;
            ReturnTypeProvider returnTypeProvider5 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType5 = returnTypeProvider5.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType5 == null) {
                returnType5 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider5.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType5);
            }
            classComponentBuilder17.getSyncFunctions().put("initSync", new SyncFunctionComponent("initSync", anyTypeArr10, returnType5, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    this.this$0.initDb((NativeDatabase) objArr[0]);
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder18 = classComponentBuilder15;
            if (Intrinsics.areEqual(NativeDatabase.class, Promise.class)) {
                asyncFunctionWithPromiseComponent2 = new AsyncFunctionWithPromiseComponent("isInTransactionAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$4
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws AccessClosedResourceException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        NativeDatabase nativeDatabase = (NativeDatabase) promise;
                        this.this$0.maybeThrowForClosedDatabase(nativeDatabase);
                        nativeDatabase.getRef().sqlite3_get_autocommit();
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws AccessClosedResourceException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters11 = classComponentBuilder18.getConverters();
                AnyType[] anyTypeArr11 = new AnyType[1];
                AnyType anyType23 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
                if (anyType23 == null) {
                    anyType23 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$5
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(NativeDatabase.class);
                        }
                    }), converters11);
                }
                anyTypeArr11[0] = anyType23;
                Function1<Object[], Boolean> function16 = new Function1<Object[], Boolean>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$6
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(Object[] objArr) throws AccessClosedResourceException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        NativeDatabase nativeDatabase = (NativeDatabase) objArr[0];
                        this.this$0.maybeThrowForClosedDatabase(nativeDatabase);
                        return Boolean.valueOf(nativeDatabase.getRef().sqlite3_get_autocommit() == 0);
                    }
                };
                if (!Intrinsics.areEqual(Boolean.class, Integer.TYPE)) {
                    if (!Intrinsics.areEqual(Boolean.class, Boolean.TYPE)) {
                        if (!Intrinsics.areEqual(Boolean.class, Double.TYPE)) {
                            if (!Intrinsics.areEqual(Boolean.class, Float.TYPE)) {
                                if (Intrinsics.areEqual(Boolean.class, String.class)) {
                                    untypedAsyncFunctionComponent6 = new StringAsyncFunctionComponent("isInTransactionAsync", anyTypeArr11, function16);
                                } else {
                                    untypedAsyncFunctionComponent6 = new UntypedAsyncFunctionComponent("isInTransactionAsync", anyTypeArr11, function16);
                                }
                            } else {
                                untypedAsyncFunctionComponent6 = new FloatAsyncFunctionComponent("isInTransactionAsync", anyTypeArr11, function16);
                            }
                        } else {
                            untypedAsyncFunctionComponent6 = new DoubleAsyncFunctionComponent("isInTransactionAsync", anyTypeArr11, function16);
                        }
                    } else {
                        untypedAsyncFunctionComponent6 = new BoolAsyncFunctionComponent("isInTransactionAsync", anyTypeArr11, function16);
                    }
                } else {
                    untypedAsyncFunctionComponent6 = new IntAsyncFunctionComponent("isInTransactionAsync", anyTypeArr11, function16);
                }
                asyncFunctionWithPromiseComponent2 = untypedAsyncFunctionComponent6;
            }
            classComponentBuilder18.getAsyncFunctions().put("isInTransactionAsync", asyncFunctionWithPromiseComponent2);
            asyncFunctionWithPromiseComponent2.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder19 = classComponentBuilder15;
            TypeConverterProvider converters12 = classComponentBuilder19.getConverters();
            AnyType[] anyTypeArr12 = new AnyType[1];
            AnyType anyType24 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType24 == null) {
                classComponentBuilder2 = classComponentBuilder19;
                anyType24 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters12);
            } else {
                classComponentBuilder2 = classComponentBuilder19;
            }
            anyTypeArr12[0] = anyType24;
            ReturnTypeProvider returnTypeProvider6 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType6 = returnTypeProvider6.getTypes().get(Reflection.getOrCreateKotlinClass(Boolean.class));
            if (returnType6 == null) {
                returnType6 = new ReturnType(Reflection.getOrCreateKotlinClass(Boolean.class));
                returnTypeProvider6.getTypes().put(Reflection.getOrCreateKotlinClass(Boolean.class), returnType6);
            }
            classComponentBuilder2.getSyncFunctions().put("isInTransactionSync", new SyncFunctionComponent("isInTransactionSync", anyTypeArr12, returnType6, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    NativeDatabase nativeDatabase = (NativeDatabase) objArr[0];
                    this.this$0.maybeThrowForClosedDatabase(nativeDatabase);
                    return Boolean.valueOf(nativeDatabase.getRef().sqlite3_get_autocommit() == 0);
                }
            }));
            ClassComponentBuilder classComponentBuilder20 = classComponentBuilder15;
            if (Intrinsics.areEqual(NativeDatabase.class, Promise.class)) {
                asyncFunctionWithPromiseComponent3 = new AsyncFunctionWithPromiseComponent("closeAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$7
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws AccessClosedResourceException, SQLiteErrorException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        NativeDatabase nativeDatabase = (NativeDatabase) promise;
                        this.this$0.maybeThrowForClosedDatabase(nativeDatabase);
                        NativeDatabase nativeDatabaseRemoveCachedDatabase = this.this$0.removeCachedDatabase(nativeDatabase);
                        if (nativeDatabaseRemoveCachedDatabase != null) {
                            this.this$0.closeDatabase(nativeDatabaseRemoveCachedDatabase);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws AccessClosedResourceException, SQLiteErrorException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters13 = classComponentBuilder20.getConverters();
                AnyType[] anyTypeArr13 = new AnyType[1];
                AnyType anyType25 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
                if (anyType25 == null) {
                    anyType25 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$8
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(NativeDatabase.class);
                        }
                    }), converters13);
                }
                anyTypeArr13[0] = anyType25;
                Function1<Object[], Unit> function17 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$9
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        NativeDatabase nativeDatabase = (NativeDatabase) objArr[0];
                        this.this$0.maybeThrowForClosedDatabase(nativeDatabase);
                        NativeDatabase nativeDatabaseRemoveCachedDatabase = this.this$0.removeCachedDatabase(nativeDatabase);
                        if (nativeDatabaseRemoveCachedDatabase != null) {
                            this.this$0.closeDatabase(nativeDatabaseRemoveCachedDatabase);
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                            if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                                if (Intrinsics.areEqual(Unit.class, String.class)) {
                                    untypedAsyncFunctionComponent7 = new StringAsyncFunctionComponent("closeAsync", anyTypeArr13, function17);
                                } else {
                                    untypedAsyncFunctionComponent7 = new UntypedAsyncFunctionComponent("closeAsync", anyTypeArr13, function17);
                                }
                            } else {
                                untypedAsyncFunctionComponent7 = new FloatAsyncFunctionComponent("closeAsync", anyTypeArr13, function17);
                            }
                        } else {
                            untypedAsyncFunctionComponent7 = new DoubleAsyncFunctionComponent("closeAsync", anyTypeArr13, function17);
                        }
                    } else {
                        untypedAsyncFunctionComponent7 = new BoolAsyncFunctionComponent("closeAsync", anyTypeArr13, function17);
                    }
                } else {
                    untypedAsyncFunctionComponent7 = new IntAsyncFunctionComponent("closeAsync", anyTypeArr13, function17);
                }
                asyncFunctionWithPromiseComponent3 = untypedAsyncFunctionComponent7;
            }
            classComponentBuilder20.getAsyncFunctions().put("closeAsync", asyncFunctionWithPromiseComponent3);
            asyncFunctionWithPromiseComponent3.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder21 = classComponentBuilder15;
            TypeConverterProvider converters14 = classComponentBuilder21.getConverters();
            AnyType[] anyTypeArr14 = new AnyType[1];
            AnyType anyType26 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType26 == null) {
                classComponentBuilder3 = classComponentBuilder21;
                anyType26 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters14);
            } else {
                classComponentBuilder3 = classComponentBuilder21;
            }
            anyTypeArr14[0] = anyType26;
            ReturnTypeProvider returnTypeProvider7 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType7 = returnTypeProvider7.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType7 == null) {
                returnType7 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider7.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType7);
            }
            classComponentBuilder3.getSyncFunctions().put("closeSync", new SyncFunctionComponent("closeSync", anyTypeArr14, returnType7, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    NativeDatabase nativeDatabase = (NativeDatabase) objArr[0];
                    this.this$0.maybeThrowForClosedDatabase(nativeDatabase);
                    NativeDatabase nativeDatabaseRemoveCachedDatabase = this.this$0.removeCachedDatabase(nativeDatabase);
                    if (nativeDatabaseRemoveCachedDatabase != null) {
                        this.this$0.closeDatabase(nativeDatabaseRemoveCachedDatabase);
                    }
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder22 = classComponentBuilder15;
            TypeConverterProvider converters15 = classComponentBuilder22.getConverters();
            AnyType[] anyTypeArr15 = new AnyType[i];
            AnyType anyType27 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType27 == null) {
                classComponentBuilder4 = classComponentBuilder22;
                anyType27 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters15);
            } else {
                classComponentBuilder4 = classComponentBuilder22;
            }
            anyTypeArr15[0] = anyType27;
            AnyType anyType28 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType28 == null) {
                anyType28 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters15);
            }
            anyTypeArr15[1] = anyType28;
            Function1<Object[], Unit> function18 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$12
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    String str = (String) objArr[1];
                    this.this$0.exec((NativeDatabase) obj2, str);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent8 = new StringAsyncFunctionComponent("execAsync", anyTypeArr15, function18);
                            } else {
                                untypedAsyncFunctionComponent8 = new UntypedAsyncFunctionComponent("execAsync", anyTypeArr15, function18);
                            }
                        } else {
                            untypedAsyncFunctionComponent8 = new FloatAsyncFunctionComponent("execAsync", anyTypeArr15, function18);
                        }
                    } else {
                        untypedAsyncFunctionComponent8 = new DoubleAsyncFunctionComponent("execAsync", anyTypeArr15, function18);
                    }
                } else {
                    untypedAsyncFunctionComponent8 = new BoolAsyncFunctionComponent("execAsync", anyTypeArr15, function18);
                }
            } else {
                untypedAsyncFunctionComponent8 = new IntAsyncFunctionComponent("execAsync", anyTypeArr15, function18);
            }
            classComponentBuilder4.getAsyncFunctions().put("execAsync", untypedAsyncFunctionComponent8);
            untypedAsyncFunctionComponent8.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder23 = classComponentBuilder15;
            TypeConverterProvider converters16 = classComponentBuilder23.getConverters();
            AnyType[] anyTypeArr16 = new AnyType[2];
            AnyType anyType29 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType29 == null) {
                obj = "Required value was null.";
                anyType29 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters16);
            } else {
                obj = "Required value was null.";
            }
            anyTypeArr16[0] = anyType29;
            AnyType anyType30 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType30 == null) {
                anyType30 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$8
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters16);
            }
            anyTypeArr16[1] = anyType30;
            ReturnTypeProvider returnTypeProvider8 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType8 = returnTypeProvider8.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType8 == null) {
                returnType8 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider8.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType8);
            }
            classComponentBuilder23.getSyncFunctions().put("execSync", new SyncFunctionComponent("execSync", anyTypeArr16, returnType8, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    String str = (String) objArr[1];
                    this.this$0.exec((NativeDatabase) obj2, str);
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder24 = classComponentBuilder15;
            TypeConverterProvider converters17 = classComponentBuilder24.getConverters();
            AnyType[] anyTypeArr17 = new AnyType[2];
            AnyType anyType31 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType31 == null) {
                anyType31 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters17);
            }
            anyTypeArr17[0] = anyType31;
            AnyType anyType32 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType32 == null) {
                anyType32 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters17);
            }
            anyTypeArr17[1] = anyType32;
            Function1<Object[], byte[]> function19 = new Function1<Object[], byte[]>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$15
                @Override // kotlin.jvm.functions.Function1
                public final byte[] invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    String str = (String) objArr[1];
                    return this.this$0.serialize((NativeDatabase) obj2, str);
                }
            };
            if (Intrinsics.areEqual(byte[].class, Integer.TYPE)) {
                untypedAsyncFunctionComponent9 = new IntAsyncFunctionComponent("serializeAsync", anyTypeArr17, function19);
            } else if (Intrinsics.areEqual(byte[].class, Boolean.TYPE)) {
                untypedAsyncFunctionComponent9 = new BoolAsyncFunctionComponent("serializeAsync", anyTypeArr17, function19);
            } else if (Intrinsics.areEqual(byte[].class, Double.TYPE)) {
                untypedAsyncFunctionComponent9 = new DoubleAsyncFunctionComponent("serializeAsync", anyTypeArr17, function19);
            } else if (Intrinsics.areEqual(byte[].class, Float.TYPE)) {
                untypedAsyncFunctionComponent9 = new FloatAsyncFunctionComponent("serializeAsync", anyTypeArr17, function19);
            } else if (Intrinsics.areEqual(byte[].class, String.class)) {
                untypedAsyncFunctionComponent9 = new StringAsyncFunctionComponent("serializeAsync", anyTypeArr17, function19);
            } else {
                untypedAsyncFunctionComponent9 = new UntypedAsyncFunctionComponent("serializeAsync", anyTypeArr17, function19);
            }
            classComponentBuilder24.getAsyncFunctions().put("serializeAsync", untypedAsyncFunctionComponent9);
            untypedAsyncFunctionComponent9.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder25 = classComponentBuilder15;
            TypeConverterProvider converters18 = classComponentBuilder25.getConverters();
            AnyType[] anyTypeArr18 = new AnyType[2];
            AnyType anyType33 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType33 == null) {
                classComponentBuilder5 = classComponentBuilder25;
                anyType33 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters18);
            } else {
                classComponentBuilder5 = classComponentBuilder25;
            }
            anyTypeArr18[0] = anyType33;
            AnyType anyType34 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType34 == null) {
                anyType34 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters18);
            }
            anyTypeArr18[1] = anyType34;
            ReturnTypeProvider returnTypeProvider9 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType9 = returnTypeProvider9.getTypes().get(Reflection.getOrCreateKotlinClass(byte[].class));
            if (returnType9 == null) {
                returnType9 = new ReturnType(Reflection.getOrCreateKotlinClass(byte[].class));
                returnTypeProvider9.getTypes().put(Reflection.getOrCreateKotlinClass(byte[].class), returnType9);
            }
            classComponentBuilder5.getSyncFunctions().put("serializeSync", new SyncFunctionComponent("serializeSync", anyTypeArr18, returnType9, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    String str = (String) objArr[1];
                    return this.this$0.serialize((NativeDatabase) obj2, str);
                }
            }));
            ClassComponentBuilder classComponentBuilder26 = classComponentBuilder15;
            TypeConverterProvider converters19 = classComponentBuilder26.getConverters();
            AnyType[] anyTypeArr19 = new AnyType[3];
            AnyType anyType35 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType35 == null) {
                anyType35 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$16
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters19);
            }
            anyTypeArr19[0] = anyType35;
            AnyType anyType36 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType36 == null) {
                anyType36 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$17
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters19);
            }
            anyTypeArr19[1] = anyType36;
            AnyType anyType37 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType37 == null) {
                anyType37 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$18
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters19);
            }
            anyTypeArr19[2] = anyType37;
            Function1<Object[], Unit> function110 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$19
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    String str = (String) objArr[2];
                    SQLiteModule sQLiteModule2 = this.this$0;
                    sQLiteModule2.prepareStatement((NativeDatabase) obj2, (NativeStatement) obj3, str);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent10 = new StringAsyncFunctionComponent("prepareAsync", anyTypeArr19, function110);
                            } else {
                                untypedAsyncFunctionComponent10 = new UntypedAsyncFunctionComponent("prepareAsync", anyTypeArr19, function110);
                            }
                        } else {
                            untypedAsyncFunctionComponent10 = new FloatAsyncFunctionComponent("prepareAsync", anyTypeArr19, function110);
                        }
                    } else {
                        untypedAsyncFunctionComponent10 = new DoubleAsyncFunctionComponent("prepareAsync", anyTypeArr19, function110);
                    }
                } else {
                    untypedAsyncFunctionComponent10 = new BoolAsyncFunctionComponent("prepareAsync", anyTypeArr19, function110);
                }
            } else {
                untypedAsyncFunctionComponent10 = new IntAsyncFunctionComponent("prepareAsync", anyTypeArr19, function110);
            }
            classComponentBuilder26.getAsyncFunctions().put("prepareAsync", untypedAsyncFunctionComponent10);
            untypedAsyncFunctionComponent10.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder27 = classComponentBuilder15;
            TypeConverterProvider converters20 = classComponentBuilder27.getConverters();
            AnyType[] anyTypeArr20 = new AnyType[3];
            AnyType anyType38 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType38 == null) {
                classComponentBuilder6 = classComponentBuilder27;
                anyType38 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters20);
            } else {
                classComponentBuilder6 = classComponentBuilder27;
            }
            anyTypeArr20[0] = anyType38;
            AnyType anyType39 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType39 == null) {
                anyType39 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters20);
            }
            anyTypeArr20[1] = anyType39;
            AnyType anyType40 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType40 == null) {
                anyType40 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$15
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters20);
            }
            anyTypeArr20[2] = anyType40;
            ReturnTypeProvider returnTypeProvider10 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType10 = returnTypeProvider10.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType10 == null) {
                returnType10 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider10.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType10);
            }
            classComponentBuilder6.getSyncFunctions().put("prepareSync", new SyncFunctionComponent("prepareSync", anyTypeArr20, returnType10, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    String str = (String) objArr[2];
                    SQLiteModule sQLiteModule2 = this.this$0;
                    sQLiteModule2.prepareStatement((NativeDatabase) obj2, (NativeStatement) obj3, str);
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder28 = classComponentBuilder15;
            TypeConverterProvider converters21 = classComponentBuilder28.getConverters();
            AnyType[] anyTypeArr21 = new AnyType[3];
            AnyType anyType41 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType41 == null) {
                anyType41 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$20
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters21);
            }
            anyTypeArr21[0] = anyType41;
            AnyType anyType42 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType42 == null) {
                anyType42 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$21
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters21);
            }
            anyTypeArr21[1] = anyType42;
            AnyType anyType43 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType43 == null) {
                anyType43 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$22
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters21);
            }
            anyTypeArr21[2] = anyType43;
            Function1<Object[], Unit> function111 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$23
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    String str = (String) objArr[2];
                    SQLiteModule sQLiteModule2 = this.this$0;
                    sQLiteModule2.sessionCreate((NativeDatabase) obj2, (NativeSession) obj3, str);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent11 = new StringAsyncFunctionComponent("createSessionAsync", anyTypeArr21, function111);
                            } else {
                                untypedAsyncFunctionComponent11 = new UntypedAsyncFunctionComponent("createSessionAsync", anyTypeArr21, function111);
                            }
                        } else {
                            untypedAsyncFunctionComponent11 = new FloatAsyncFunctionComponent("createSessionAsync", anyTypeArr21, function111);
                        }
                    } else {
                        untypedAsyncFunctionComponent11 = new DoubleAsyncFunctionComponent("createSessionAsync", anyTypeArr21, function111);
                    }
                } else {
                    untypedAsyncFunctionComponent11 = new BoolAsyncFunctionComponent("createSessionAsync", anyTypeArr21, function111);
                }
            } else {
                untypedAsyncFunctionComponent11 = new IntAsyncFunctionComponent("createSessionAsync", anyTypeArr21, function111);
            }
            classComponentBuilder28.getAsyncFunctions().put("createSessionAsync", untypedAsyncFunctionComponent11);
            untypedAsyncFunctionComponent11.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder29 = classComponentBuilder15;
            TypeConverterProvider converters22 = classComponentBuilder29.getConverters();
            AnyType[] anyTypeArr22 = new AnyType[3];
            AnyType anyType44 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType44 == null) {
                classComponentBuilder7 = classComponentBuilder29;
                anyType44 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$17
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters22);
            } else {
                classComponentBuilder7 = classComponentBuilder29;
            }
            anyTypeArr22[0] = anyType44;
            AnyType anyType45 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType45 == null) {
                anyType45 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$18
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters22);
            }
            anyTypeArr22[1] = anyType45;
            AnyType anyType46 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType46 == null) {
                anyType46 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$19
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters22);
            }
            anyTypeArr22[2] = anyType46;
            ReturnTypeProvider returnTypeProvider11 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType11 = returnTypeProvider11.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType11 == null) {
                returnType11 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider11.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType11);
            }
            classComponentBuilder7.getSyncFunctions().put("createSessionSync", new SyncFunctionComponent("createSessionSync", anyTypeArr22, returnType11, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    String str = (String) objArr[2];
                    SQLiteModule sQLiteModule2 = this.this$0;
                    sQLiteModule2.sessionCreate((NativeDatabase) obj2, (NativeSession) obj3, str);
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder30 = classComponentBuilder15;
            TypeConverterProvider converters23 = classComponentBuilder30.getConverters();
            AnyType[] anyTypeArr23 = new AnyType[3];
            AnyType anyType47 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType47 == null) {
                anyType47 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$24
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters23);
            }
            anyTypeArr23[0] = anyType47;
            AnyType anyType48 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType48 == null) {
                anyType48 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$25
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters23);
            }
            anyTypeArr23[1] = anyType48;
            AnyType anyType49 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), true));
            if (anyType49 == null) {
                anyType49 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), true, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$26
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(String.class);
                    }
                }), converters23);
            }
            anyTypeArr23[2] = anyType49;
            Function1<Object[], Unit> function112 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$27
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    String str = (String) objArr[2];
                    SQLiteModule sQLiteModule2 = this.this$0;
                    sQLiteModule2.loadExtension((NativeDatabase) obj2, (String) obj3, str);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent12 = new StringAsyncFunctionComponent("loadExtensionAsync", anyTypeArr23, function112);
                            } else {
                                untypedAsyncFunctionComponent12 = new UntypedAsyncFunctionComponent("loadExtensionAsync", anyTypeArr23, function112);
                            }
                        } else {
                            untypedAsyncFunctionComponent12 = new FloatAsyncFunctionComponent("loadExtensionAsync", anyTypeArr23, function112);
                        }
                    } else {
                        untypedAsyncFunctionComponent12 = new DoubleAsyncFunctionComponent("loadExtensionAsync", anyTypeArr23, function112);
                    }
                } else {
                    untypedAsyncFunctionComponent12 = new BoolAsyncFunctionComponent("loadExtensionAsync", anyTypeArr23, function112);
                }
            } else {
                untypedAsyncFunctionComponent12 = new IntAsyncFunctionComponent("loadExtensionAsync", anyTypeArr23, function112);
            }
            classComponentBuilder30.getAsyncFunctions().put("loadExtensionAsync", untypedAsyncFunctionComponent12);
            untypedAsyncFunctionComponent12.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder31 = classComponentBuilder15;
            TypeConverterProvider converters24 = classComponentBuilder31.getConverters();
            AnyType[] anyTypeArr24 = new AnyType[3];
            AnyType anyType50 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType50 == null) {
                classComponentBuilder8 = classComponentBuilder31;
                anyType50 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$21
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters24);
            } else {
                classComponentBuilder8 = classComponentBuilder31;
            }
            anyTypeArr24[0] = anyType50;
            AnyType anyType51 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType51 == null) {
                anyType51 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$22
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters24);
            }
            anyTypeArr24[1] = anyType51;
            AnyType anyType52 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), true));
            if (anyType52 == null) {
                anyType52 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), true, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$23
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(String.class);
                    }
                }), converters24);
            }
            anyTypeArr24[2] = anyType52;
            ReturnTypeProvider returnTypeProvider12 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType12 = returnTypeProvider12.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType12 == null) {
                returnType12 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider12.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType12);
            }
            classComponentBuilder8.getSyncFunctions().put("loadExtensionSync", new SyncFunctionComponent("loadExtensionSync", anyTypeArr24, returnType12, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$Function$24
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    String str = (String) objArr[2];
                    SQLiteModule sQLiteModule2 = this.this$0;
                    sQLiteModule2.loadExtension((NativeDatabase) obj2, (String) obj3, str);
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder32 = classComponentBuilder15;
            if (Intrinsics.areEqual(NativeDatabase.class, Promise.class)) {
                asyncFunctionWithPromiseComponent4 = new AsyncFunctionWithPromiseComponent("syncLibSQL", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$28
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws AccessClosedResourceException, SQLiteErrorException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        NativeDatabase nativeDatabase = (NativeDatabase) promise;
                        this.this$0.maybeThrowForClosedDatabase(nativeDatabase);
                        if (nativeDatabase.getRef().libsql_sync() != 0) {
                            throw new SQLiteErrorException(nativeDatabase.getRef().convertSqlLiteErrorToString());
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws AccessClosedResourceException, SQLiteErrorException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters25 = classComponentBuilder32.getConverters();
                AnyType[] anyTypeArr25 = new AnyType[1];
                AnyType anyType53 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
                if (anyType53 == null) {
                    anyType53 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$29
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(NativeDatabase.class);
                        }
                    }), converters25);
                }
                anyTypeArr25[0] = anyType53;
                Function1<Object[], Unit> function113 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$31$$inlined$AsyncFunction$30
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        NativeDatabase nativeDatabase = (NativeDatabase) objArr[0];
                        this.this$0.maybeThrowForClosedDatabase(nativeDatabase);
                        if (nativeDatabase.getRef().libsql_sync() != 0) {
                            throw new SQLiteErrorException(nativeDatabase.getRef().convertSqlLiteErrorToString());
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                            if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                                if (Intrinsics.areEqual(Unit.class, String.class)) {
                                    untypedAsyncFunctionComponent13 = new StringAsyncFunctionComponent("syncLibSQL", anyTypeArr25, function113);
                                } else {
                                    untypedAsyncFunctionComponent13 = new UntypedAsyncFunctionComponent("syncLibSQL", anyTypeArr25, function113);
                                }
                            } else {
                                untypedAsyncFunctionComponent13 = new FloatAsyncFunctionComponent("syncLibSQL", anyTypeArr25, function113);
                            }
                        } else {
                            untypedAsyncFunctionComponent13 = new DoubleAsyncFunctionComponent("syncLibSQL", anyTypeArr25, function113);
                        }
                    } else {
                        untypedAsyncFunctionComponent13 = new BoolAsyncFunctionComponent("syncLibSQL", anyTypeArr25, function113);
                    }
                } else {
                    untypedAsyncFunctionComponent13 = new IntAsyncFunctionComponent("syncLibSQL", anyTypeArr25, function113);
                }
                asyncFunctionWithPromiseComponent4 = untypedAsyncFunctionComponent13;
            }
            classComponentBuilder32.getAsyncFunctions().put("syncLibSQL", asyncFunctionWithPromiseComponent4);
            asyncFunctionWithPromiseComponent4.runOnQueue(this.moduleCoroutineScope);
            moduleDefinitionBuilder.getClassData().add(classComponentBuilder15.buildClass());
            ModuleDefinitionBuilder moduleDefinitionBuilder13 = moduleDefinitionBuilder2;
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(NativeStatement.class);
            Module module2 = moduleDefinitionBuilder13.getModule();
            if (module2 == null) {
                throw new IllegalArgumentException(obj.toString());
            }
            AppContext appContext2 = module2.getAppContext();
            String simpleName2 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass2).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            AnyType anyType54 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            ClassComponentBuilder classComponentBuilder33 = new ClassComponentBuilder(appContext2, simpleName2, orCreateKotlinClass2, anyType54 == null ? new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Class$2
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(NativeStatement.class);
                }
            }), null) : anyType54, moduleDefinitionBuilder13.getConverters());
            AnyType[] anyTypeArr26 = new AnyType[0];
            ReturnTypeProvider returnTypeProvider13 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType13 = returnTypeProvider13.getTypes().get(Reflection.getOrCreateKotlinClass(Object.class));
            if (returnType13 == null) {
                returnType13 = new ReturnType(Reflection.getOrCreateKotlinClass(Object.class));
                returnTypeProvider13.getTypes().put(Reflection.getOrCreateKotlinClass(Object.class), returnType13);
            }
            classComponentBuilder33.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr26, returnType13, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Constructor$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new NativeStatement();
                }
            }));
            ClassComponentBuilder classComponentBuilder34 = classComponentBuilder33;
            TypeConverterProvider converters26 = classComponentBuilder34.getConverters();
            AnyType[] anyTypeArr27 = new AnyType[5];
            AnyType anyType55 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType55 == null) {
                classComponentBuilder9 = classComponentBuilder34;
                anyType55 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters26);
            } else {
                classComponentBuilder9 = classComponentBuilder34;
            }
            anyTypeArr27[0] = anyType55;
            AnyType anyType56 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType56 == null) {
                anyType56 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters26);
            }
            anyTypeArr27[1] = anyType56;
            AnyType anyType57 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Map.class), false));
            if (anyType57 == null) {
                anyType57 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Map.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Map.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.nullableTypeOf(Object.class)));
                    }
                }), converters26);
            }
            anyTypeArr27[2] = anyType57;
            AnyType anyType58 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Map.class), false));
            if (anyType58 == null) {
                anyType58 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Map.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Map.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(byte[].class)));
                    }
                }), converters26);
            }
            anyTypeArr27[3] = anyType58;
            AnyType anyType59 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), false));
            if (anyType59 == null) {
                anyType59 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Boolean.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Boolean.TYPE);
                    }
                }), converters26);
            }
            anyTypeArr27[4] = anyType59;
            Function1<Object[], Map<String, ? extends Object>> function114 = new Function1<Object[], Map<String, ? extends Object>>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$6
                @Override // kotlin.jvm.functions.Function1
                public final Map<String, ? extends Object> invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    Object obj5 = objArr[3];
                    boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
                    Map map = (Map) obj4;
                    NativeDatabase nativeDatabase = (NativeDatabase) obj3;
                    NativeStatement nativeStatement = (NativeStatement) obj2;
                    return this.this$0.run(nativeStatement, nativeDatabase, map, (Map) obj5, zBooleanValue);
                }
            };
            if (!Intrinsics.areEqual(Map.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Map.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Map.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Map.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Map.class, String.class)) {
                                untypedAsyncFunctionComponent14 = new StringAsyncFunctionComponent("runAsync", anyTypeArr27, function114);
                            } else {
                                untypedAsyncFunctionComponent14 = new UntypedAsyncFunctionComponent("runAsync", anyTypeArr27, function114);
                            }
                        } else {
                            untypedAsyncFunctionComponent14 = new FloatAsyncFunctionComponent("runAsync", anyTypeArr27, function114);
                        }
                    } else {
                        untypedAsyncFunctionComponent14 = new DoubleAsyncFunctionComponent("runAsync", anyTypeArr27, function114);
                    }
                } else {
                    untypedAsyncFunctionComponent14 = new BoolAsyncFunctionComponent("runAsync", anyTypeArr27, function114);
                }
            } else {
                untypedAsyncFunctionComponent14 = new IntAsyncFunctionComponent("runAsync", anyTypeArr27, function114);
            }
            classComponentBuilder9.getAsyncFunctions().put("runAsync", untypedAsyncFunctionComponent14);
            untypedAsyncFunctionComponent14.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder35 = classComponentBuilder33;
            TypeConverterProvider converters27 = classComponentBuilder35.getConverters();
            AnyType[] anyTypeArr28 = new AnyType[5];
            AnyType anyType60 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType60 == null) {
                moduleDefinitionBuilder3 = moduleDefinitionBuilder13;
                anyType60 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters27);
            } else {
                moduleDefinitionBuilder3 = moduleDefinitionBuilder13;
            }
            anyTypeArr28[0] = anyType60;
            AnyType anyType61 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType61 == null) {
                anyType61 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters27);
            }
            anyTypeArr28[1] = anyType61;
            AnyType anyType62 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Map.class), false));
            if (anyType62 == null) {
                anyType62 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Map.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Map.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.nullableTypeOf(Object.class)));
                    }
                }), converters27);
            }
            anyTypeArr28[2] = anyType62;
            AnyType anyType63 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Map.class), false));
            if (anyType63 == null) {
                anyType63 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Map.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Map.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)), KTypeProjection.INSTANCE.invariant(Reflection.typeOf(byte[].class)));
                    }
                }), converters27);
            }
            anyTypeArr28[3] = anyType63;
            AnyType anyType64 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), false));
            if (anyType64 == null) {
                anyType64 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Boolean.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Boolean.TYPE);
                    }
                }), converters27);
            }
            anyTypeArr28[4] = anyType64;
            ReturnTypeProvider returnTypeProvider14 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType14 = returnTypeProvider14.getTypes().get(Reflection.getOrCreateKotlinClass(Map.class));
            if (returnType14 == null) {
                returnType14 = new ReturnType(Reflection.getOrCreateKotlinClass(Map.class));
                returnTypeProvider14.getTypes().put(Reflection.getOrCreateKotlinClass(Map.class), returnType14);
            }
            classComponentBuilder35.getSyncFunctions().put("runSync", new SyncFunctionComponent("runSync", anyTypeArr28, returnType14, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    Object obj5 = objArr[3];
                    boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
                    Map map = (Map) obj4;
                    NativeDatabase nativeDatabase = (NativeDatabase) obj3;
                    NativeStatement nativeStatement = (NativeStatement) obj2;
                    return this.this$0.run(nativeStatement, nativeDatabase, map, (Map) obj5, zBooleanValue);
                }
            }));
            ClassComponentBuilder classComponentBuilder36 = classComponentBuilder33;
            TypeConverterProvider converters28 = classComponentBuilder36.getConverters();
            AnyType[] anyTypeArr29 = new AnyType[2];
            AnyType anyType65 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType65 == null) {
                anyType65 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters28);
            }
            anyTypeArr29[0] = anyType65;
            AnyType anyType66 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType66 == null) {
                anyType66 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$8
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters28);
            }
            anyTypeArr29[1] = anyType66;
            UntypedAsyncFunctionComponent untypedAsyncFunctionComponent26 = new UntypedAsyncFunctionComponent("stepAsync", anyTypeArr29, new Function1<Object[], ArrayList<Object>>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$9
                @Override // kotlin.jvm.functions.Function1
                public final ArrayList<Object> invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    NativeDatabase nativeDatabase = (NativeDatabase) objArr[1];
                    return this.this$0.step((NativeStatement) obj2, nativeDatabase);
                }
            });
            classComponentBuilder36.getAsyncFunctions().put("stepAsync", untypedAsyncFunctionComponent26);
            untypedAsyncFunctionComponent26.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder37 = classComponentBuilder33;
            TypeConverterProvider converters29 = classComponentBuilder37.getConverters();
            AnyType[] anyTypeArr30 = new AnyType[2];
            AnyType anyType67 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType67 == null) {
                classComponentBuilder10 = classComponentBuilder37;
                anyType67 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters29);
            } else {
                classComponentBuilder10 = classComponentBuilder37;
            }
            anyTypeArr30[0] = anyType67;
            AnyType anyType68 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType68 == null) {
                anyType68 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$8
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters29);
            }
            anyTypeArr30[1] = anyType68;
            ReturnTypeProvider returnTypeProvider15 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType15 = returnTypeProvider15.getTypes().get(Reflection.getOrCreateKotlinClass(ArrayList.class));
            if (returnType15 == null) {
                returnType15 = new ReturnType(Reflection.getOrCreateKotlinClass(ArrayList.class));
                returnTypeProvider15.getTypes().put(Reflection.getOrCreateKotlinClass(ArrayList.class), returnType15);
            }
            classComponentBuilder10.getSyncFunctions().put("stepSync", new SyncFunctionComponent("stepSync", anyTypeArr30, returnType15, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    NativeDatabase nativeDatabase = (NativeDatabase) objArr[1];
                    return this.this$0.step((NativeStatement) obj2, nativeDatabase);
                }
            }));
            ClassComponentBuilder classComponentBuilder38 = classComponentBuilder33;
            TypeConverterProvider converters30 = classComponentBuilder38.getConverters();
            AnyType[] anyTypeArr31 = new AnyType[2];
            AnyType anyType69 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType69 == null) {
                anyType69 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters30);
            }
            anyTypeArr31[0] = anyType69;
            AnyType anyType70 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType70 == null) {
                anyType70 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters30);
            }
            anyTypeArr31[1] = anyType70;
            Function1<Object[], List<? extends ArrayList<Object>>> function115 = new Function1<Object[], List<? extends ArrayList<Object>>>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$12
                @Override // kotlin.jvm.functions.Function1
                public final List<? extends ArrayList<Object>> invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    NativeDatabase nativeDatabase = (NativeDatabase) objArr[1];
                    return this.this$0.getAll((NativeStatement) obj2, nativeDatabase);
                }
            };
            if (!Intrinsics.areEqual(List.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(List.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(List.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(List.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(List.class, String.class)) {
                                untypedAsyncFunctionComponent15 = new StringAsyncFunctionComponent("getAllAsync", anyTypeArr31, function115);
                            } else {
                                untypedAsyncFunctionComponent15 = new UntypedAsyncFunctionComponent("getAllAsync", anyTypeArr31, function115);
                            }
                        } else {
                            untypedAsyncFunctionComponent15 = new FloatAsyncFunctionComponent("getAllAsync", anyTypeArr31, function115);
                        }
                    } else {
                        untypedAsyncFunctionComponent15 = new DoubleAsyncFunctionComponent("getAllAsync", anyTypeArr31, function115);
                    }
                } else {
                    untypedAsyncFunctionComponent15 = new BoolAsyncFunctionComponent("getAllAsync", anyTypeArr31, function115);
                }
            } else {
                untypedAsyncFunctionComponent15 = new IntAsyncFunctionComponent("getAllAsync", anyTypeArr31, function115);
            }
            classComponentBuilder38.getAsyncFunctions().put("getAllAsync", untypedAsyncFunctionComponent15);
            untypedAsyncFunctionComponent15.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder39 = classComponentBuilder33;
            TypeConverterProvider converters31 = classComponentBuilder39.getConverters();
            AnyType[] anyTypeArr32 = new AnyType[2];
            AnyType anyType71 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType71 == null) {
                classComponentBuilder11 = classComponentBuilder39;
                anyType71 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters31);
            } else {
                classComponentBuilder11 = classComponentBuilder39;
            }
            anyTypeArr32[0] = anyType71;
            AnyType anyType72 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType72 == null) {
                anyType72 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters31);
            }
            anyTypeArr32[1] = anyType72;
            ReturnTypeProvider returnTypeProvider16 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType16 = returnTypeProvider16.getTypes().get(Reflection.getOrCreateKotlinClass(List.class));
            if (returnType16 == null) {
                returnType16 = new ReturnType(Reflection.getOrCreateKotlinClass(List.class));
                returnTypeProvider16.getTypes().put(Reflection.getOrCreateKotlinClass(List.class), returnType16);
            }
            classComponentBuilder11.getSyncFunctions().put("getAllSync", new SyncFunctionComponent("getAllSync", anyTypeArr32, returnType16, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    NativeDatabase nativeDatabase = (NativeDatabase) objArr[1];
                    return this.this$0.getAll((NativeStatement) obj2, nativeDatabase);
                }
            }));
            ClassComponentBuilder classComponentBuilder40 = classComponentBuilder33;
            TypeConverterProvider converters32 = classComponentBuilder40.getConverters();
            AnyType[] anyTypeArr33 = new AnyType[2];
            AnyType anyType73 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType73 == null) {
                anyType73 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters32);
            }
            anyTypeArr33[0] = anyType73;
            AnyType anyType74 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType74 == null) {
                anyType74 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters32);
            }
            anyTypeArr33[1] = anyType74;
            Function1<Object[], Unit> function116 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$15
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    NativeDatabase nativeDatabase = (NativeDatabase) objArr[1];
                    this.this$0.reset((NativeStatement) obj2, nativeDatabase);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent16 = new StringAsyncFunctionComponent("resetAsync", anyTypeArr33, function116);
                            } else {
                                untypedAsyncFunctionComponent16 = new UntypedAsyncFunctionComponent("resetAsync", anyTypeArr33, function116);
                            }
                        } else {
                            untypedAsyncFunctionComponent16 = new FloatAsyncFunctionComponent("resetAsync", anyTypeArr33, function116);
                        }
                    } else {
                        untypedAsyncFunctionComponent16 = new DoubleAsyncFunctionComponent("resetAsync", anyTypeArr33, function116);
                    }
                } else {
                    untypedAsyncFunctionComponent16 = new BoolAsyncFunctionComponent("resetAsync", anyTypeArr33, function116);
                }
            } else {
                untypedAsyncFunctionComponent16 = new IntAsyncFunctionComponent("resetAsync", anyTypeArr33, function116);
            }
            classComponentBuilder40.getAsyncFunctions().put("resetAsync", untypedAsyncFunctionComponent16);
            untypedAsyncFunctionComponent16.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder41 = classComponentBuilder33;
            TypeConverterProvider converters33 = classComponentBuilder41.getConverters();
            AnyType[] anyTypeArr34 = new AnyType[2];
            AnyType anyType75 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType75 == null) {
                classComponentBuilder12 = classComponentBuilder41;
                anyType75 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters33);
            } else {
                classComponentBuilder12 = classComponentBuilder41;
            }
            anyTypeArr34[0] = anyType75;
            AnyType anyType76 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType76 == null) {
                anyType76 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters33);
            }
            anyTypeArr34[1] = anyType76;
            ReturnTypeProvider returnTypeProvider17 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType17 = returnTypeProvider17.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType17 == null) {
                returnType17 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider17.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType17);
            }
            classComponentBuilder12.getSyncFunctions().put("resetSync", new SyncFunctionComponent("resetSync", anyTypeArr34, returnType17, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    NativeDatabase nativeDatabase = (NativeDatabase) objArr[1];
                    this.this$0.reset((NativeStatement) obj2, nativeDatabase);
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder42 = classComponentBuilder33;
            if (Intrinsics.areEqual(NativeStatement.class, Promise.class)) {
                asyncFunctionWithPromiseComponent5 = new AsyncFunctionWithPromiseComponent("getColumnNamesAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$16
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws AccessClosedResourceException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        NativeStatement nativeStatement = (NativeStatement) promise;
                        this.this$0.maybeThrowForFinalizedStatement(nativeStatement);
                        nativeStatement.getRef().getColumnNames();
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws AccessClosedResourceException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters34 = classComponentBuilder42.getConverters();
                AnyType[] anyTypeArr35 = new AnyType[1];
                AnyType anyType77 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
                if (anyType77 == null) {
                    anyType77 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$17
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(NativeStatement.class);
                        }
                    }), converters34);
                }
                anyTypeArr35[0] = anyType77;
                Function1<Object[], ArrayList<String>> function117 = new Function1<Object[], ArrayList<String>>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$18
                    @Override // kotlin.jvm.functions.Function1
                    public final ArrayList<String> invoke(Object[] objArr) throws AccessClosedResourceException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        NativeStatement nativeStatement = (NativeStatement) objArr[0];
                        this.this$0.maybeThrowForFinalizedStatement(nativeStatement);
                        return nativeStatement.getRef().getColumnNames();
                    }
                };
                if (!Intrinsics.areEqual(ArrayList.class, Integer.TYPE)) {
                    if (!Intrinsics.areEqual(ArrayList.class, Boolean.TYPE)) {
                        if (!Intrinsics.areEqual(ArrayList.class, Double.TYPE)) {
                            if (!Intrinsics.areEqual(ArrayList.class, Float.TYPE)) {
                                if (Intrinsics.areEqual(ArrayList.class, String.class)) {
                                    untypedAsyncFunctionComponent17 = new StringAsyncFunctionComponent("getColumnNamesAsync", anyTypeArr35, function117);
                                } else {
                                    untypedAsyncFunctionComponent17 = new UntypedAsyncFunctionComponent("getColumnNamesAsync", anyTypeArr35, function117);
                                }
                            } else {
                                untypedAsyncFunctionComponent17 = new FloatAsyncFunctionComponent("getColumnNamesAsync", anyTypeArr35, function117);
                            }
                        } else {
                            untypedAsyncFunctionComponent17 = new DoubleAsyncFunctionComponent("getColumnNamesAsync", anyTypeArr35, function117);
                        }
                    } else {
                        untypedAsyncFunctionComponent17 = new BoolAsyncFunctionComponent("getColumnNamesAsync", anyTypeArr35, function117);
                    }
                } else {
                    untypedAsyncFunctionComponent17 = new IntAsyncFunctionComponent("getColumnNamesAsync", anyTypeArr35, function117);
                }
                asyncFunctionWithPromiseComponent5 = untypedAsyncFunctionComponent17;
            }
            classComponentBuilder42.getAsyncFunctions().put("getColumnNamesAsync", asyncFunctionWithPromiseComponent5);
            asyncFunctionWithPromiseComponent5.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder43 = classComponentBuilder33;
            TypeConverterProvider converters35 = classComponentBuilder43.getConverters();
            AnyType[] anyTypeArr36 = new AnyType[1];
            AnyType anyType78 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType78 == null) {
                classComponentBuilder13 = classComponentBuilder43;
                anyType78 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$16
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters35);
            } else {
                classComponentBuilder13 = classComponentBuilder43;
            }
            anyTypeArr36[0] = anyType78;
            ReturnTypeProvider returnTypeProvider18 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType18 = returnTypeProvider18.getTypes().get(Reflection.getOrCreateKotlinClass(ArrayList.class));
            if (returnType18 == null) {
                returnType18 = new ReturnType(Reflection.getOrCreateKotlinClass(ArrayList.class));
                returnTypeProvider18.getTypes().put(Reflection.getOrCreateKotlinClass(ArrayList.class), returnType18);
            }
            classComponentBuilder13.getSyncFunctions().put("getColumnNamesSync", new SyncFunctionComponent("getColumnNamesSync", anyTypeArr36, returnType18, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    NativeStatement nativeStatement = (NativeStatement) objArr[0];
                    this.this$0.maybeThrowForFinalizedStatement(nativeStatement);
                    return nativeStatement.getRef().getColumnNames();
                }
            }));
            ClassComponentBuilder classComponentBuilder44 = classComponentBuilder33;
            TypeConverterProvider converters36 = classComponentBuilder44.getConverters();
            AnyType[] anyTypeArr37 = new AnyType[2];
            AnyType anyType79 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType79 == null) {
                anyType79 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$19
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters36);
            }
            anyTypeArr37[0] = anyType79;
            AnyType anyType80 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType80 == null) {
                anyType80 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$20
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters36);
            }
            anyTypeArr37[1] = anyType80;
            Function1<Object[], Unit> function118 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$AsyncFunction$21
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    NativeDatabase nativeDatabase = (NativeDatabase) objArr[1];
                    this.this$0.finalize((NativeStatement) obj2, nativeDatabase);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent18 = new StringAsyncFunctionComponent("finalizeAsync", anyTypeArr37, function118);
                            } else {
                                untypedAsyncFunctionComponent18 = new UntypedAsyncFunctionComponent("finalizeAsync", anyTypeArr37, function118);
                            }
                        } else {
                            untypedAsyncFunctionComponent18 = new FloatAsyncFunctionComponent("finalizeAsync", anyTypeArr37, function118);
                        }
                    } else {
                        untypedAsyncFunctionComponent18 = new DoubleAsyncFunctionComponent("finalizeAsync", anyTypeArr37, function118);
                    }
                } else {
                    untypedAsyncFunctionComponent18 = new BoolAsyncFunctionComponent("finalizeAsync", anyTypeArr37, function118);
                }
            } else {
                untypedAsyncFunctionComponent18 = new IntAsyncFunctionComponent("finalizeAsync", anyTypeArr37, function118);
            }
            classComponentBuilder44.getAsyncFunctions().put("finalizeAsync", untypedAsyncFunctionComponent18);
            untypedAsyncFunctionComponent18.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder45 = classComponentBuilder33;
            TypeConverterProvider converters37 = classComponentBuilder45.getConverters();
            AnyType[] anyTypeArr38 = new AnyType[2];
            AnyType anyType81 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeStatement.class), false));
            if (anyType81 == null) {
                classComponentBuilder14 = classComponentBuilder45;
                anyType81 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeStatement.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$18
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeStatement.class);
                    }
                }), converters37);
            } else {
                classComponentBuilder14 = classComponentBuilder45;
            }
            anyTypeArr38[0] = anyType81;
            AnyType anyType82 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType82 == null) {
                anyType82 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$19
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters37);
            }
            anyTypeArr38[1] = anyType82;
            ReturnTypeProvider returnTypeProvider19 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType19 = returnTypeProvider19.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType19 == null) {
                returnType19 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider19.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType19);
            }
            classComponentBuilder14.getSyncFunctions().put("finalizeSync", new SyncFunctionComponent("finalizeSync", anyTypeArr38, returnType19, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$45$$inlined$Function$20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    NativeDatabase nativeDatabase = (NativeDatabase) objArr[1];
                    this.this$0.finalize((NativeStatement) obj2, nativeDatabase);
                    return Unit.INSTANCE;
                }
            }));
            moduleDefinitionBuilder3.getClassData().add(classComponentBuilder33.buildClass());
            ModuleDefinitionBuilder moduleDefinitionBuilder14 = moduleDefinitionBuilder2;
            KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(NativeSession.class);
            Module module3 = moduleDefinitionBuilder14.getModule();
            if (module3 == null) {
                throw new IllegalArgumentException(obj.toString());
            }
            AppContext appContext3 = module3.getAppContext();
            String simpleName3 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass3).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
            AnyType anyType83 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            ClassComponentBuilder classComponentBuilder46 = new ClassComponentBuilder(appContext3, simpleName3, orCreateKotlinClass3, anyType83 == null ? new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$$inlined$Class$3
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(NativeSession.class);
                }
            }), null) : anyType83, moduleDefinitionBuilder14.getConverters());
            AnyType[] anyTypeArr39 = new AnyType[0];
            ReturnTypeProvider returnTypeProvider20 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType20 = returnTypeProvider20.getTypes().get(Reflection.getOrCreateKotlinClass(Object.class));
            if (returnType20 == null) {
                returnType20 = new ReturnType(Reflection.getOrCreateKotlinClass(Object.class));
                returnTypeProvider20.getTypes().put(Reflection.getOrCreateKotlinClass(Object.class), returnType20);
            }
            classComponentBuilder46.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr39, returnType20, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Constructor$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new NativeSession();
                }
            }));
            ClassComponentBuilder classComponentBuilder47 = classComponentBuilder46;
            TypeConverterProvider converters38 = classComponentBuilder47.getConverters();
            AnyType[] anyTypeArr40 = new AnyType[3];
            AnyType anyType84 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType84 == null) {
                anyType84 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters38);
            }
            anyTypeArr40[0] = anyType84;
            AnyType anyType85 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType85 == null) {
                anyType85 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters38);
            }
            anyTypeArr40[1] = anyType85;
            AnyType anyType86 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), true));
            if (anyType86 == null) {
                anyType86 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), true, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(String.class);
                    }
                }), converters38);
            }
            anyTypeArr40[2] = anyType86;
            Function1<Object[], Unit> function119 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$4
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    String str = (String) objArr[2];
                    this.this$0.sessionAttach((NativeDatabase) obj3, (NativeSession) obj2, str);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent19 = new StringAsyncFunctionComponent("attachAsync", anyTypeArr40, function119);
                            } else {
                                untypedAsyncFunctionComponent19 = new UntypedAsyncFunctionComponent("attachAsync", anyTypeArr40, function119);
                            }
                        } else {
                            untypedAsyncFunctionComponent19 = new FloatAsyncFunctionComponent("attachAsync", anyTypeArr40, function119);
                        }
                    } else {
                        untypedAsyncFunctionComponent19 = new DoubleAsyncFunctionComponent("attachAsync", anyTypeArr40, function119);
                    }
                } else {
                    untypedAsyncFunctionComponent19 = new BoolAsyncFunctionComponent("attachAsync", anyTypeArr40, function119);
                }
            } else {
                untypedAsyncFunctionComponent19 = new IntAsyncFunctionComponent("attachAsync", anyTypeArr40, function119);
            }
            classComponentBuilder47.getAsyncFunctions().put("attachAsync", untypedAsyncFunctionComponent19);
            untypedAsyncFunctionComponent19.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder48 = classComponentBuilder46;
            TypeConverterProvider converters39 = classComponentBuilder48.getConverters();
            AnyType[] anyTypeArr41 = new AnyType[3];
            AnyType anyType87 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType87 == null) {
                anyType87 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters39);
            }
            anyTypeArr41[0] = anyType87;
            AnyType anyType88 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType88 == null) {
                anyType88 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters39);
            }
            anyTypeArr41[1] = anyType88;
            AnyType anyType89 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), true));
            if (anyType89 == null) {
                anyType89 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), true, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(String.class);
                    }
                }), converters39);
            }
            anyTypeArr41[2] = anyType89;
            ReturnTypeProvider returnTypeProvider21 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType21 = returnTypeProvider21.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType21 == null) {
                returnType21 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider21.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType21);
            }
            classComponentBuilder48.getSyncFunctions().put("attachSync", new SyncFunctionComponent("attachSync", anyTypeArr41, returnType21, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    String str = (String) objArr[2];
                    this.this$0.sessionAttach((NativeDatabase) obj3, (NativeSession) obj2, str);
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder49 = classComponentBuilder46;
            TypeConverterProvider converters40 = classComponentBuilder49.getConverters();
            AnyType[] anyTypeArr42 = new AnyType[3];
            AnyType anyType90 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType90 == null) {
                anyType90 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters40);
            }
            anyTypeArr42[0] = anyType90;
            AnyType anyType91 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType91 == null) {
                anyType91 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters40);
            }
            anyTypeArr42[1] = anyType91;
            AnyType anyType92 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), false));
            if (anyType92 == null) {
                anyType92 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Boolean.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Boolean.TYPE);
                    }
                }), converters40);
            }
            anyTypeArr42[2] = anyType92;
            Function1<Object[], Unit> function120 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$8
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                    this.this$0.sessionEnable((NativeDatabase) obj3, (NativeSession) obj2, zBooleanValue);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent20 = new StringAsyncFunctionComponent("enableAsync", anyTypeArr42, function120);
                            } else {
                                untypedAsyncFunctionComponent20 = new UntypedAsyncFunctionComponent("enableAsync", anyTypeArr42, function120);
                            }
                        } else {
                            untypedAsyncFunctionComponent20 = new FloatAsyncFunctionComponent("enableAsync", anyTypeArr42, function120);
                        }
                    } else {
                        untypedAsyncFunctionComponent20 = new DoubleAsyncFunctionComponent("enableAsync", anyTypeArr42, function120);
                    }
                } else {
                    untypedAsyncFunctionComponent20 = new BoolAsyncFunctionComponent("enableAsync", anyTypeArr42, function120);
                }
            } else {
                untypedAsyncFunctionComponent20 = new IntAsyncFunctionComponent("enableAsync", anyTypeArr42, function120);
            }
            classComponentBuilder49.getAsyncFunctions().put("enableAsync", untypedAsyncFunctionComponent20);
            untypedAsyncFunctionComponent20.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder50 = classComponentBuilder46;
            TypeConverterProvider converters41 = classComponentBuilder50.getConverters();
            AnyType[] anyTypeArr43 = new AnyType[3];
            AnyType anyType93 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType93 == null) {
                anyType93 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters41);
            }
            anyTypeArr43[0] = anyType93;
            AnyType anyType94 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType94 == null) {
                anyType94 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$6
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters41);
            }
            anyTypeArr43[1] = anyType94;
            AnyType anyType95 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), false));
            if (anyType95 == null) {
                anyType95 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Boolean.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Boolean.TYPE);
                    }
                }), converters41);
            }
            anyTypeArr43[2] = anyType95;
            ReturnTypeProvider returnTypeProvider22 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType22 = returnTypeProvider22.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType22 == null) {
                returnType22 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider22.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType22);
            }
            classComponentBuilder50.getSyncFunctions().put("enableSync", new SyncFunctionComponent("enableSync", anyTypeArr43, returnType22, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                    this.this$0.sessionEnable((NativeDatabase) obj3, (NativeSession) obj2, zBooleanValue);
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder51 = classComponentBuilder46;
            TypeConverterProvider converters42 = classComponentBuilder51.getConverters();
            AnyType[] anyTypeArr44 = new AnyType[2];
            AnyType anyType96 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType96 == null) {
                anyType96 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$9
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters42);
            }
            anyTypeArr44[0] = anyType96;
            AnyType anyType97 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType97 == null) {
                anyType97 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters42);
            }
            anyTypeArr44[1] = anyType97;
            Function1<Object[], Unit> function121 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$11
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    this.this$0.sessionClose((NativeDatabase) objArr[1], (NativeSession) obj2);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent21 = new StringAsyncFunctionComponent("closeAsync", anyTypeArr44, function121);
                            } else {
                                untypedAsyncFunctionComponent21 = new UntypedAsyncFunctionComponent("closeAsync", anyTypeArr44, function121);
                            }
                        } else {
                            untypedAsyncFunctionComponent21 = new FloatAsyncFunctionComponent("closeAsync", anyTypeArr44, function121);
                        }
                    } else {
                        untypedAsyncFunctionComponent21 = new DoubleAsyncFunctionComponent("closeAsync", anyTypeArr44, function121);
                    }
                } else {
                    untypedAsyncFunctionComponent21 = new BoolAsyncFunctionComponent("closeAsync", anyTypeArr44, function121);
                }
            } else {
                untypedAsyncFunctionComponent21 = new IntAsyncFunctionComponent("closeAsync", anyTypeArr44, function121);
            }
            classComponentBuilder51.getAsyncFunctions().put("closeAsync", untypedAsyncFunctionComponent21);
            untypedAsyncFunctionComponent21.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder52 = classComponentBuilder46;
            TypeConverterProvider converters43 = classComponentBuilder52.getConverters();
            AnyType[] anyTypeArr45 = new AnyType[2];
            AnyType anyType98 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType98 == null) {
                anyType98 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$9
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters43);
            }
            anyTypeArr45[0] = anyType98;
            AnyType anyType99 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType99 == null) {
                anyType99 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters43);
            }
            anyTypeArr45[1] = anyType99;
            ReturnTypeProvider returnTypeProvider23 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType23 = returnTypeProvider23.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType23 == null) {
                returnType23 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider23.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType23);
            }
            classComponentBuilder52.getSyncFunctions().put("closeSync", new SyncFunctionComponent("closeSync", anyTypeArr45, returnType23, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    this.this$0.sessionClose((NativeDatabase) objArr[1], (NativeSession) obj2);
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder53 = classComponentBuilder46;
            TypeConverterProvider converters44 = classComponentBuilder53.getConverters();
            AnyType[] anyTypeArr46 = new AnyType[2];
            AnyType anyType100 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType100 == null) {
                anyType100 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$12
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters44);
            }
            anyTypeArr46[0] = anyType100;
            AnyType anyType101 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType101 == null) {
                anyType101 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters44);
            }
            anyTypeArr46[1] = anyType101;
            Function1<Object[], byte[]> function122 = new Function1<Object[], byte[]>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$14
                @Override // kotlin.jvm.functions.Function1
                public final byte[] invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    return this.this$0.sessionCreateChangeset((NativeDatabase) objArr[1], (NativeSession) obj2);
                }
            };
            if (Intrinsics.areEqual(byte[].class, Integer.TYPE)) {
                untypedAsyncFunctionComponent22 = new IntAsyncFunctionComponent("createChangesetAsync", anyTypeArr46, function122);
            } else if (Intrinsics.areEqual(byte[].class, Boolean.TYPE)) {
                untypedAsyncFunctionComponent22 = new BoolAsyncFunctionComponent("createChangesetAsync", anyTypeArr46, function122);
            } else if (Intrinsics.areEqual(byte[].class, Double.TYPE)) {
                untypedAsyncFunctionComponent22 = new DoubleAsyncFunctionComponent("createChangesetAsync", anyTypeArr46, function122);
            } else if (Intrinsics.areEqual(byte[].class, Float.TYPE)) {
                untypedAsyncFunctionComponent22 = new FloatAsyncFunctionComponent("createChangesetAsync", anyTypeArr46, function122);
            } else if (Intrinsics.areEqual(byte[].class, String.class)) {
                untypedAsyncFunctionComponent22 = new StringAsyncFunctionComponent("createChangesetAsync", anyTypeArr46, function122);
            } else {
                untypedAsyncFunctionComponent22 = new UntypedAsyncFunctionComponent("createChangesetAsync", anyTypeArr46, function122);
            }
            classComponentBuilder53.getAsyncFunctions().put("createChangesetAsync", untypedAsyncFunctionComponent22);
            untypedAsyncFunctionComponent22.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder54 = classComponentBuilder46;
            TypeConverterProvider converters45 = classComponentBuilder54.getConverters();
            AnyType[] anyTypeArr47 = new AnyType[2];
            AnyType anyType102 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType102 == null) {
                anyType102 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$12
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters45);
            }
            anyTypeArr47[0] = anyType102;
            AnyType anyType103 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType103 == null) {
                anyType103 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters45);
            }
            anyTypeArr47[1] = anyType103;
            ReturnTypeProvider returnTypeProvider24 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType24 = returnTypeProvider24.getTypes().get(Reflection.getOrCreateKotlinClass(byte[].class));
            if (returnType24 == null) {
                returnType24 = new ReturnType(Reflection.getOrCreateKotlinClass(byte[].class));
                returnTypeProvider24.getTypes().put(Reflection.getOrCreateKotlinClass(byte[].class), returnType24);
            }
            classComponentBuilder54.getSyncFunctions().put("createChangesetSync", new SyncFunctionComponent("createChangesetSync", anyTypeArr47, returnType24, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    return this.this$0.sessionCreateChangeset((NativeDatabase) objArr[1], (NativeSession) obj2);
                }
            }));
            ClassComponentBuilder classComponentBuilder55 = classComponentBuilder46;
            TypeConverterProvider converters46 = classComponentBuilder55.getConverters();
            AnyType[] anyTypeArr48 = new AnyType[2];
            AnyType anyType104 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType104 == null) {
                anyType104 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$15
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters46);
            }
            anyTypeArr48[0] = anyType104;
            AnyType anyType105 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType105 == null) {
                anyType105 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$16
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters46);
            }
            anyTypeArr48[1] = anyType105;
            Function1<Object[], byte[]> function123 = new Function1<Object[], byte[]>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$17
                @Override // kotlin.jvm.functions.Function1
                public final byte[] invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    return this.this$0.sessionCreateInvertedChangeset((NativeDatabase) objArr[1], (NativeSession) obj2);
                }
            };
            if (Intrinsics.areEqual(byte[].class, Integer.TYPE)) {
                untypedAsyncFunctionComponent23 = new IntAsyncFunctionComponent("createInvertedChangesetAsync", anyTypeArr48, function123);
            } else if (Intrinsics.areEqual(byte[].class, Boolean.TYPE)) {
                untypedAsyncFunctionComponent23 = new BoolAsyncFunctionComponent("createInvertedChangesetAsync", anyTypeArr48, function123);
            } else if (Intrinsics.areEqual(byte[].class, Double.TYPE)) {
                untypedAsyncFunctionComponent23 = new DoubleAsyncFunctionComponent("createInvertedChangesetAsync", anyTypeArr48, function123);
            } else if (Intrinsics.areEqual(byte[].class, Float.TYPE)) {
                untypedAsyncFunctionComponent23 = new FloatAsyncFunctionComponent("createInvertedChangesetAsync", anyTypeArr48, function123);
            } else if (Intrinsics.areEqual(byte[].class, String.class)) {
                untypedAsyncFunctionComponent23 = new StringAsyncFunctionComponent("createInvertedChangesetAsync", anyTypeArr48, function123);
            } else {
                untypedAsyncFunctionComponent23 = new UntypedAsyncFunctionComponent("createInvertedChangesetAsync", anyTypeArr48, function123);
            }
            classComponentBuilder55.getAsyncFunctions().put("createInvertedChangesetAsync", untypedAsyncFunctionComponent23);
            untypedAsyncFunctionComponent23.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder56 = classComponentBuilder46;
            TypeConverterProvider converters47 = classComponentBuilder56.getConverters();
            AnyType[] anyTypeArr49 = new AnyType[2];
            AnyType anyType106 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType106 == null) {
                anyType106 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$15
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters47);
            }
            anyTypeArr49[0] = anyType106;
            AnyType anyType107 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType107 == null) {
                anyType107 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$16
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters47);
            }
            anyTypeArr49[1] = anyType107;
            ReturnTypeProvider returnTypeProvider25 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType25 = returnTypeProvider25.getTypes().get(Reflection.getOrCreateKotlinClass(byte[].class));
            if (returnType25 == null) {
                returnType25 = new ReturnType(Reflection.getOrCreateKotlinClass(byte[].class));
                returnTypeProvider25.getTypes().put(Reflection.getOrCreateKotlinClass(byte[].class), returnType25);
            }
            classComponentBuilder56.getSyncFunctions().put("createInvertedChangesetSync", new SyncFunctionComponent("createInvertedChangesetSync", anyTypeArr49, returnType25, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    return this.this$0.sessionCreateInvertedChangeset((NativeDatabase) objArr[1], (NativeSession) obj2);
                }
            }));
            ClassComponentBuilder classComponentBuilder57 = classComponentBuilder46;
            TypeConverterProvider converters48 = classComponentBuilder57.getConverters();
            AnyType[] anyTypeArr50 = new AnyType[3];
            AnyType anyType108 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType108 == null) {
                anyType108 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$18
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters48);
            }
            anyTypeArr50[0] = anyType108;
            AnyType anyType109 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType109 == null) {
                anyType109 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$19
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters48);
            }
            anyTypeArr50[1] = anyType109;
            AnyType anyType110 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(byte[].class), false));
            if (anyType110 == null) {
                anyType110 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(byte[].class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$20
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(byte[].class);
                    }
                }), converters48);
            }
            anyTypeArr50[2] = anyType110;
            Function1<Object[], Unit> function124 = new Function1<Object[], Unit>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$21
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    byte[] bArr = (byte[]) objArr[2];
                    this.this$0.sessionApplyChangeset((NativeDatabase) obj3, (NativeSession) obj2, bArr);
                    return Unit.INSTANCE;
                }
            };
            if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            if (Intrinsics.areEqual(Unit.class, String.class)) {
                                untypedAsyncFunctionComponent24 = new StringAsyncFunctionComponent("applyChangesetAsync", anyTypeArr50, function124);
                            } else {
                                untypedAsyncFunctionComponent24 = new UntypedAsyncFunctionComponent("applyChangesetAsync", anyTypeArr50, function124);
                            }
                        } else {
                            untypedAsyncFunctionComponent24 = new FloatAsyncFunctionComponent("applyChangesetAsync", anyTypeArr50, function124);
                        }
                    } else {
                        untypedAsyncFunctionComponent24 = new DoubleAsyncFunctionComponent("applyChangesetAsync", anyTypeArr50, function124);
                    }
                } else {
                    untypedAsyncFunctionComponent24 = new BoolAsyncFunctionComponent("applyChangesetAsync", anyTypeArr50, function124);
                }
            } else {
                untypedAsyncFunctionComponent24 = new IntAsyncFunctionComponent("applyChangesetAsync", anyTypeArr50, function124);
            }
            classComponentBuilder57.getAsyncFunctions().put("applyChangesetAsync", untypedAsyncFunctionComponent24);
            untypedAsyncFunctionComponent24.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder58 = classComponentBuilder46;
            TypeConverterProvider converters49 = classComponentBuilder58.getConverters();
            AnyType[] anyTypeArr51 = new AnyType[3];
            AnyType anyType111 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType111 == null) {
                anyType111 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$18
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters49);
            }
            anyTypeArr51[0] = anyType111;
            AnyType anyType112 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType112 == null) {
                anyType112 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$19
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters49);
            }
            anyTypeArr51[1] = anyType112;
            AnyType anyType113 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(byte[].class), false));
            if (anyType113 == null) {
                anyType113 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(byte[].class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$20
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(byte[].class);
                    }
                }), converters49);
            }
            anyTypeArr51[2] = anyType113;
            ReturnTypeProvider returnTypeProvider26 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType26 = returnTypeProvider26.getTypes().get(Reflection.getOrCreateKotlinClass(Unit.class));
            if (returnType26 == null) {
                returnType26 = new ReturnType(Reflection.getOrCreateKotlinClass(Unit.class));
                returnTypeProvider26.getTypes().put(Reflection.getOrCreateKotlinClass(Unit.class), returnType26);
            }
            classComponentBuilder58.getSyncFunctions().put("applyChangesetSync", new SyncFunctionComponent("applyChangesetSync", anyTypeArr51, returnType26, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$21
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) throws AccessClosedResourceException, SQLiteErrorException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    byte[] bArr = (byte[]) objArr[2];
                    this.this$0.sessionApplyChangeset((NativeDatabase) obj3, (NativeSession) obj2, bArr);
                    return Unit.INSTANCE;
                }
            }));
            ClassComponentBuilder classComponentBuilder59 = classComponentBuilder46;
            TypeConverterProvider converters50 = classComponentBuilder59.getConverters();
            AnyType[] anyTypeArr52 = new AnyType[3];
            AnyType anyType114 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType114 == null) {
                anyType114 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$22
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters50);
            }
            anyTypeArr52[0] = anyType114;
            AnyType anyType115 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType115 == null) {
                anyType115 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$23
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters50);
            }
            anyTypeArr52[1] = anyType115;
            AnyType anyType116 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(byte[].class), false));
            if (anyType116 == null) {
                anyType116 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(byte[].class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$24
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(byte[].class);
                    }
                }), converters50);
            }
            anyTypeArr52[2] = anyType116;
            Function1<Object[], byte[]> function125 = new Function1<Object[], byte[]>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$AsyncFunction$25
                @Override // kotlin.jvm.functions.Function1
                public final byte[] invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    byte[] bArr = (byte[]) objArr[2];
                    return this.this$0.sessionInvertChangeset((NativeDatabase) obj3, (NativeSession) obj2, bArr);
                }
            };
            if (Intrinsics.areEqual(byte[].class, Integer.TYPE)) {
                untypedAsyncFunctionComponent25 = new IntAsyncFunctionComponent("invertChangesetAsync", anyTypeArr52, function125);
            } else if (Intrinsics.areEqual(byte[].class, Boolean.TYPE)) {
                untypedAsyncFunctionComponent25 = new BoolAsyncFunctionComponent("invertChangesetAsync", anyTypeArr52, function125);
            } else if (Intrinsics.areEqual(byte[].class, Double.TYPE)) {
                untypedAsyncFunctionComponent25 = new DoubleAsyncFunctionComponent("invertChangesetAsync", anyTypeArr52, function125);
            } else if (Intrinsics.areEqual(byte[].class, Float.TYPE)) {
                untypedAsyncFunctionComponent25 = new FloatAsyncFunctionComponent("invertChangesetAsync", anyTypeArr52, function125);
            } else if (Intrinsics.areEqual(byte[].class, String.class)) {
                untypedAsyncFunctionComponent25 = new StringAsyncFunctionComponent("invertChangesetAsync", anyTypeArr52, function125);
            } else {
                untypedAsyncFunctionComponent25 = new UntypedAsyncFunctionComponent("invertChangesetAsync", anyTypeArr52, function125);
            }
            classComponentBuilder59.getAsyncFunctions().put("invertChangesetAsync", untypedAsyncFunctionComponent25);
            untypedAsyncFunctionComponent25.runOnQueue(this.moduleCoroutineScope);
            ClassComponentBuilder classComponentBuilder60 = classComponentBuilder46;
            TypeConverterProvider converters51 = classComponentBuilder60.getConverters();
            AnyType[] anyTypeArr53 = new AnyType[3];
            AnyType anyType117 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeSession.class), false));
            if (anyType117 == null) {
                anyType117 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeSession.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$22
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeSession.class);
                    }
                }), converters51);
            }
            anyTypeArr53[0] = anyType117;
            AnyType anyType118 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false));
            if (anyType118 == null) {
                anyType118 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeDatabase.class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$23
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeDatabase.class);
                    }
                }), converters51);
            }
            anyTypeArr53[1] = anyType118;
            AnyType anyType119 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(byte[].class), false));
            if (anyType119 == null) {
                anyType119 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(byte[].class), false, new Function0<KType>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$24
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(byte[].class);
                    }
                }), converters51);
            }
            anyTypeArr53[2] = anyType119;
            ReturnTypeProvider returnTypeProvider27 = ReturnTypeProvider.INSTANCE;
            ReturnType returnType27 = returnTypeProvider27.getTypes().get(Reflection.getOrCreateKotlinClass(byte[].class));
            if (returnType27 == null) {
                returnType27 = new ReturnType(Reflection.getOrCreateKotlinClass(byte[].class));
                returnTypeProvider27.getTypes().put(Reflection.getOrCreateKotlinClass(byte[].class), returnType27);
            }
            classComponentBuilder60.getSyncFunctions().put("invertChangesetSync", new SyncFunctionComponent("invertChangesetSync", anyTypeArr53, returnType27, new Function1<Object[], Object>() { // from class: expo.modules.sqlite.SQLiteModule$definition$lambda$62$lambda$61$$inlined$Function$25
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    byte[] bArr = (byte[]) objArr[2];
                    return this.this$0.sessionInvertChangeset((NativeDatabase) obj3, (NativeSession) obj2, bArr);
                }
            }));
            moduleDefinitionBuilder14.getClassData().add(classComponentBuilder46.buildClass());
            return moduleDefinitionBuilder2.buildModule();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String ensureDatabasePathExists(String databasePath) throws OpenDatabaseException {
        if (Intrinsics.areEqual(databasePath, ":memory:")) {
            return databasePath;
        }
        try {
            String path = Uri.parse(databasePath).getPath();
            if (path == null) {
                throw new IOException("Couldn't parse Uri - " + databasePath);
            }
            File file = new File(path);
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                throw new IOException("Parent directory is null for path '" + file + "'.");
            }
            SQLiteHelpersKt.ensureDirExists(parentFile);
            String canonicalPath = file.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
            return canonicalPath;
        } catch (IOException e) {
            throw new OpenDatabaseException(databasePath, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NativeDatabase deserializeDatabase(byte[] serializedData, OpenDatabaseOptions options) throws OpenDatabaseException, SQLiteErrorException {
        NativeDatabase nativeDatabase = new NativeDatabase(":memory:", options);
        if (nativeDatabase.getRef().sqlite3_open(":memory:") != 0) {
            throw new OpenDatabaseException(":memory:", null, 2, null);
        }
        if (nativeDatabase.getRef().sqlite3_deserialize("main", serializedData) == 0) {
            return nativeDatabase;
        }
        throw new SQLiteErrorException(nativeDatabase.getRef().convertSqlLiteErrorToString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initDb(NativeDatabase database) throws AccessClosedResourceException {
        maybeThrowForClosedDatabase(database);
        if (database.getOpenOptions().getEnableChangeListener()) {
            addUpdateHook(database);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void exec(NativeDatabase database, String source) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        database.getRef().sqlite3_exec(source);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] serialize(NativeDatabase database, String databaseName) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        return database.getRef().sqlite3_serialize(databaseName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareStatement(NativeDatabase database, NativeStatement statement, String source) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        maybeThrowForFinalizedStatement(statement);
        if (database.getRef().sqlite3_prepare_v2(source, statement.getRef()) != 0) {
            throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> run(NativeStatement statement, NativeDatabase database, Map<String, ? extends Object> bindParams, Map<String, byte[]> bindBlobParams, boolean shouldPassAsArray) throws AccessClosedResourceException, SQLiteErrorException {
        ArrayList<Object> arrayList;
        Map<String, Object> mapMapOf;
        maybeThrowForClosedDatabase(database);
        maybeThrowForFinalizedStatement(statement);
        synchronized (statement) {
            statement.getRef().sqlite3_reset();
            statement.getRef().sqlite3_clear_bindings();
            for (Map.Entry<String, ? extends Object> entry : bindParams.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                int bindParamIndex = getBindParamIndex(statement, key, shouldPassAsArray);
                if (bindParamIndex > 0) {
                    if ((value instanceof Double) && ((Number) value).doubleValue() % 1.0d == 0.0d) {
                        value = Long.valueOf((long) ((Number) value).doubleValue());
                    }
                    statement.getRef().bindStatementParam(bindParamIndex, value);
                }
            }
            for (Map.Entry<String, byte[]> entry2 : bindBlobParams.entrySet()) {
                String key2 = entry2.getKey();
                byte[] value2 = entry2.getValue();
                int bindParamIndex2 = getBindParamIndex(statement, key2, shouldPassAsArray);
                if (bindParamIndex2 > 0) {
                    statement.getRef().bindStatementParam(bindParamIndex2, value2);
                }
            }
            int iSqlite3_step = statement.getRef().sqlite3_step();
            if (iSqlite3_step != 100 && iSqlite3_step != 101) {
                throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
            }
            if (iSqlite3_step == 100) {
                arrayList = statement.getRef().getColumnValues();
            } else {
                arrayList = new ArrayList<>();
            }
            mapMapOf = MapsKt.mapOf(TuplesKt.to("lastInsertRowId", Integer.valueOf((int) database.getRef().sqlite3_last_insert_rowid())), TuplesKt.to("changes", Integer.valueOf(database.getRef().sqlite3_changes())), TuplesKt.to("firstRowValues", arrayList));
        }
        return mapMapOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<Object> step(NativeStatement statement, NativeDatabase database) throws AccessClosedResourceException, SQLiteErrorException, InvalidConvertibleException {
        maybeThrowForClosedDatabase(database);
        maybeThrowForFinalizedStatement(statement);
        int iSqlite3_step = statement.getRef().sqlite3_step();
        if (iSqlite3_step == 100) {
            return statement.getRef().getColumnValues();
        }
        if (iSqlite3_step == 101) {
            return null;
        }
        throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ArrayList<Object>> getAll(NativeStatement statement, NativeDatabase database) throws AccessClosedResourceException, SQLiteErrorException, InvalidConvertibleException {
        int iSqlite3_step;
        maybeThrowForClosedDatabase(database);
        maybeThrowForFinalizedStatement(statement);
        ArrayList arrayList = new ArrayList();
        while (true) {
            iSqlite3_step = statement.getRef().sqlite3_step();
            if (iSqlite3_step != 100) {
                break;
            }
            arrayList.add(statement.getRef().getColumnValues());
        }
        if (iSqlite3_step == 101) {
            return arrayList;
        }
        throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reset(NativeStatement statement, NativeDatabase database) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        maybeThrowForFinalizedStatement(statement);
        if (statement.getRef().sqlite3_reset() != 0) {
            throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finalize(NativeStatement statement, NativeDatabase database) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        maybeThrowForFinalizedStatement(statement);
        if (statement.getRef().sqlite3_finalize() != 0) {
            throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
        }
        statement.setFinalized(true);
    }

    private final void addUpdateHook(final NativeDatabase database) {
        database.getRef().enableUpdateHook(new Function4() { // from class: expo.modules.sqlite.SQLiteModule$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return SQLiteModule.addUpdateHook$lambda$64(this.f$0, database, (String) obj, (String) obj2, ((Integer) obj3).intValue(), ((Long) obj4).longValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addUpdateHook$lambda$64(SQLiteModule sQLiteModule, NativeDatabase nativeDatabase, String databaseName, String tableName, int i, long j) {
        Intrinsics.checkNotNullParameter(databaseName, "databaseName");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        if (!sQLiteModule.hasListeners) {
            return Unit.INSTANCE;
        }
        sQLiteModule.sendEvent("onDatabaseChange", BundleKt.bundleOf(TuplesKt.to("databaseName", databaseName), TuplesKt.to("databaseFilePath", nativeDatabase.getRef().sqlite3_db_filename(databaseName)), TuplesKt.to("tableName", tableName), TuplesKt.to("rowId", Long.valueOf(j)), TuplesKt.to("typeId", SQLAction.INSTANCE.fromCode(i).getValue())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadExtension(NativeDatabase database, String libPath, String entryPoint) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        database.getRef().sqlite3_enable_load_extension(1);
        NativeDatabaseBinding ref = database.getRef();
        if (entryPoint == null) {
            entryPoint = "";
        }
        if (ref.sqlite3_load_extension(libPath, entryPoint) != 0) {
            throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeDatabase(NativeDatabase database) throws AccessClosedResourceException, SQLiteErrorException {
        maybeFinalizeAllStatements(database);
        if (database.getRef().sqlite3_close() != 0) {
            throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
        }
        database.setClosed(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteDatabase(final String databasePath) throws DatabaseNotFoundException, DeleteDatabaseFileException, DeleteDatabaseException {
        if (findCachedDatabase(new Function1() { // from class: expo.modules.sqlite.SQLiteModule$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SQLiteModule.deleteDatabase$lambda$65(databasePath, (NativeDatabase) obj));
            }
        }) != null) {
            throw new DeleteDatabaseException(databasePath);
        }
        if (Intrinsics.areEqual(databasePath, ":memory:")) {
            return;
        }
        File file = new File(ensureDatabasePathExists(databasePath));
        if (!file.exists()) {
            throw new DatabaseNotFoundException(databasePath);
        }
        if (!file.delete()) {
            throw new DeleteDatabaseFileException(databasePath);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deleteDatabase$lambda$65(String str, NativeDatabase it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getDatabasePath(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void backupDatabase(NativeDatabase destDatabase, String destDatabaseName, NativeDatabase sourceDatabase, String sourceDatabaseName) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(destDatabase);
        maybeThrowForClosedDatabase(sourceDatabase);
        NativeDatabaseBinding.INSTANCE.sqlite3_backup(destDatabase.getRef(), destDatabaseName, sourceDatabase.getRef(), sourceDatabaseName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void maybeThrowForClosedDatabase(NativeDatabase database) throws AccessClosedResourceException {
        if (database.getIsClosed()) {
            throw new AccessClosedResourceException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void maybeThrowForFinalizedStatement(NativeStatement statement) throws AccessClosedResourceException {
        if (statement.getIsFinalized()) {
            throw new AccessClosedResourceException();
        }
    }

    private final int getBindParamIndex(NativeStatement statement, String key, boolean shouldPassAsArray) throws InvalidBindParameterException {
        if (shouldPassAsArray) {
            Integer intOrNull = StringsKt.toIntOrNull(key);
            if (intOrNull != null) {
                return intOrNull.intValue() + 1;
            }
            throw new InvalidBindParameterException();
        }
        return statement.getRef().sqlite3_bind_parameter_index(key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void addCachedDatabase(NativeDatabase database) {
        this.cachedDatabases.add(database);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized NativeDatabase removeCachedDatabase(NativeDatabase database) {
        int iIndexOf = this.cachedDatabases.indexOf(database);
        if (iIndexOf >= 0) {
            NativeDatabase nativeDatabase = this.cachedDatabases.get(iIndexOf);
            if (nativeDatabase.release$expo_sqlite_release() == 0) {
                this.cachedDatabases.remove(iIndexOf);
                return nativeDatabase;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized NativeDatabase findCachedDatabase(Function1<? super NativeDatabase, Boolean> predicate) {
        Object next;
        Iterator<T> it = this.cachedDatabases.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (predicate.invoke(next).booleanValue()) {
                break;
            }
        }
        return (NativeDatabase) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized List<NativeDatabase> removeAllCachedDatabases() {
        List<NativeDatabase> list;
        list = this.cachedDatabases;
        list.clear();
        return list;
    }

    private final synchronized void maybeFinalizeAllStatements(NativeDatabase database) {
        if (database.getOpenOptions().getFinalizeUnusedStatementsBeforeClosing()) {
            database.getRef().sqlite3_finalize_all_statement();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sessionCreate(NativeDatabase database, NativeSession session, String dbName) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        if (session.getRef().sqlite3session_create(database.getRef(), dbName) != 0) {
            throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sessionAttach(NativeDatabase database, NativeSession session, String table) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        if (session.getRef().sqlite3session_attach(table) != 0) {
            throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sessionEnable(NativeDatabase database, NativeSession session, boolean enabled) throws AccessClosedResourceException {
        maybeThrowForClosedDatabase(database);
        session.getRef().sqlite3session_enable(enabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sessionClose(NativeDatabase database, NativeSession session) throws AccessClosedResourceException {
        maybeThrowForClosedDatabase(database);
        session.getRef().sqlite3session_delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] sessionCreateChangeset(NativeDatabase database, NativeSession session) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        byte[] bArrSqlite3session_changeset = session.getRef().sqlite3session_changeset();
        if (bArrSqlite3session_changeset != null) {
            return bArrSqlite3session_changeset;
        }
        throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] sessionCreateInvertedChangeset(NativeDatabase database, NativeSession session) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        byte[] bArrSqlite3session_changeset_inverted = session.getRef().sqlite3session_changeset_inverted();
        if (bArrSqlite3session_changeset_inverted != null) {
            return bArrSqlite3session_changeset_inverted;
        }
        throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sessionApplyChangeset(NativeDatabase database, NativeSession session, byte[] changeset) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        if (session.getRef().sqlite3changeset_apply(database.getRef(), changeset) != 0) {
            throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] sessionInvertChangeset(NativeDatabase database, NativeSession session, byte[] changeset) throws AccessClosedResourceException, SQLiteErrorException {
        maybeThrowForClosedDatabase(database);
        byte[] bArrSqlite3changeset_invert = session.getRef().sqlite3changeset_invert(changeset);
        if (bArrSqlite3changeset_invert != null) {
            return bArrSqlite3changeset_invert;
        }
        throw new SQLiteErrorException(database.getRef().convertSqlLiteErrorToString());
    }
}
