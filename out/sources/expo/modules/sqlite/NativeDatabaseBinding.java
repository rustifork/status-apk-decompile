package expo.modules.sqlite;

import com.facebook.jni.HybridData;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeDatabaseBinding.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0001\u0018\u0000 :2\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0011H\u0016Jl\u0010\u0014\u001a\u00020\u00112d\u0010\u0015\u001a`\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0007j\u0002`\u0012J\u0006\u0010\u0016\u001a\u00020\u0011J\t\u0010\u0017\u001a\u00020\rH\u0086 J\t\u0010\u0018\u001a\u00020\u0011H\u0086 J\t\u0010\u0019\u001a\u00020\rH\u0086 J\u0011\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0086 J\u0011\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rH\u0086 J\u0011\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\bH\u0086 J\t\u0010\u001f\u001a\u00020\rH\u0086 J\t\u0010 \u001a\u00020\u000fH\u0086 J\u0019\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bH\u0086 J\u0011\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\bH\u0086 J\u0019\u0010&\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010'\u001a\u00020(H\u0086 J\u0011\u0010)\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020\bH\u0086 J\u0019\u0010+\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010,\u001a\u00020*H\u0086 J\u0011\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020/H\u0082 J\u0019\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\bH\u0086 J!\u00103\u001a\u00020\r2\u0006\u0010%\u001a\u00020\b2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\bH\u0086 J\t\u00104\u001a\u00020\rH\u0086 J\t\u00105\u001a\u00020\bH\u0086 J\t\u00106\u001a\u00020\u0005H\u0082 J(\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u00109\u001a\u00020\u000fH\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000Rp\u0010\u0006\u001ad\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0007j\u0004\u0018\u0001`\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lexpo/modules/sqlite/NativeDatabaseBinding;", "Ljava/io/Closeable;", "<init>", "()V", "mHybridData", "Lcom/facebook/jni/HybridData;", "mUpdateListener", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "databaseName", "tableName", "", "operationType", "", "rowID", "", "Lexpo/modules/sqlite/UpdateListener;", "close", "enableUpdateHook", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "disableUpdateHook", "sqlite3_changes", "sqlite3_finalize_all_statement", "sqlite3_close", "sqlite3_db_filename", "sqlite3_enable_load_extension", "onoff", "sqlite3_exec", "source", "sqlite3_get_autocommit", "sqlite3_last_insert_rowid", "sqlite3_load_extension", "libPath", "entryPoint", "sqlite3_open", "dbPath", "sqlite3_prepare_v2", "statement", "Lexpo/modules/sqlite/NativeStatementBinding;", "sqlite3_serialize", "", "sqlite3_deserialize", "serializedData", "sqlite3_update_hook", "enabled", "", "libsql_open_remote", "url", "authToken", "libsql_open", "libsql_sync", "convertSqlLiteErrorToString", "initHybrid", "onUpdate", "action", "rowId", "Companion", "expo-sqlite_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeDatabaseBinding implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int SQLITE_DONE = 101;
    public static final int SQLITE_OK = 0;
    public static final int SQLITE_ROW = 100;
    private final HybridData mHybridData = initHybrid();
    private Function4<? super String, ? super String, ? super Integer, ? super Long, Unit> mUpdateListener;

    private final native HybridData initHybrid();

    @JvmStatic
    public static final native int sqlite3_backup(NativeDatabaseBinding nativeDatabaseBinding, String str, NativeDatabaseBinding nativeDatabaseBinding2, String str2);

    private final native void sqlite3_update_hook(boolean enabled);

    public final native String convertSqlLiteErrorToString();

    public final native int libsql_open(String dbPath, String url, String authToken);

    public final native int libsql_open_remote(String url, String authToken);

    public final native int libsql_sync();

    public final native int sqlite3_changes();

    public final native int sqlite3_close();

    public final native String sqlite3_db_filename(String databaseName);

    public final native int sqlite3_deserialize(String databaseName, byte[] serializedData);

    public final native int sqlite3_enable_load_extension(int onoff);

    public final native int sqlite3_exec(String source);

    public final native void sqlite3_finalize_all_statement();

    public final native int sqlite3_get_autocommit();

    public final native long sqlite3_last_insert_rowid();

    public final native int sqlite3_load_extension(String libPath, String entryPoint);

    public final native int sqlite3_open(String dbPath);

    public final native int sqlite3_prepare_v2(String source, NativeStatementBinding statement);

    public final native byte[] sqlite3_serialize(String databaseName);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mHybridData.resetNative();
    }

    public final void enableUpdateHook(Function4<? super String, ? super String, ? super Integer, ? super Long, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        sqlite3_update_hook(true);
        this.mUpdateListener = listener;
    }

    public final void disableUpdateHook() {
        this.mUpdateListener = null;
        sqlite3_update_hook(false);
    }

    private final void onUpdate(int action, String databaseName, String tableName, long rowId) {
        Function4<? super String, ? super String, ? super Integer, ? super Long, Unit> function4 = this.mUpdateListener;
        if (function4 != null) {
            function4.invoke(databaseName, tableName, Integer.valueOf(action), Long.valueOf(rowId));
        }
    }

    /* JADX INFO: compiled from: NativeDatabaseBinding.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0087 R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lexpo/modules/sqlite/NativeDatabaseBinding$Companion;", "", "<init>", "()V", "sqlite3_backup", "", "destDatabase", "Lexpo/modules/sqlite/NativeDatabaseBinding;", "destDatabaseName", "", "sourceDatabase", "sourceDatabaseName", "SQLITE_OK", "SQLITE_ROW", "SQLITE_DONE", "expo-sqlite_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int sqlite3_backup(NativeDatabaseBinding destDatabase, String destDatabaseName, NativeDatabaseBinding sourceDatabase, String sourceDatabaseName) {
            return NativeDatabaseBinding.sqlite3_backup(destDatabase, destDatabaseName, sourceDatabase, sourceDatabaseName);
        }

        private Companion() {
        }
    }

    static {
        System.loadLibrary("expo-sqlite");
    }
}
