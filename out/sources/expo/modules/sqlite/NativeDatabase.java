package expo.modules.sqlite;

import expo.modules.kotlin.sharedobjects.SharedRef;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016J\r\u0010\u0017\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0018J\u0013\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lexpo/modules/sqlite/NativeDatabase;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Lexpo/modules/sqlite/NativeDatabaseBinding;", "databasePath", "", "openOptions", "Lexpo/modules/sqlite/OpenDatabaseOptions;", "<init>", "(Ljava/lang/String;Lexpo/modules/sqlite/OpenDatabaseOptions;)V", "getDatabasePath", "()Ljava/lang/String;", "getOpenOptions", "()Lexpo/modules/sqlite/OpenDatabaseOptions;", "isClosed", "", "()Z", "setClosed", "(Z)V", "refCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "addRef", "", "addRef$expo_sqlite_release", "release", "release$expo_sqlite_release", "equals", "other", "", "hashCode", "sharedObjectDidRelease", "", "expo-sqlite_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeDatabase extends SharedRef<NativeDatabaseBinding> {
    private final String databasePath;
    private boolean isClosed;
    private final OpenDatabaseOptions openOptions;
    private final AtomicInteger refCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeDatabase(String databasePath, OpenDatabaseOptions openOptions) {
        super(new NativeDatabaseBinding(), null, 2, null);
        Intrinsics.checkNotNullParameter(databasePath, "databasePath");
        Intrinsics.checkNotNullParameter(openOptions, "openOptions");
        this.databasePath = databasePath;
        this.openOptions = openOptions;
        this.refCount = new AtomicInteger(1);
    }

    public final String getDatabasePath() {
        return this.databasePath;
    }

    public final OpenDatabaseOptions getOpenOptions() {
        return this.openOptions;
    }

    /* JADX INFO: renamed from: isClosed, reason: from getter */
    public final boolean getIsClosed() {
        return this.isClosed;
    }

    public final void setClosed(boolean z) {
        this.isClosed = z;
    }

    public final int addRef$expo_sqlite_release() {
        return this.refCount.incrementAndGet();
    }

    public final int release$expo_sqlite_release() {
        return this.refCount.decrementAndGet();
    }

    public boolean equals(Object other) {
        return (other instanceof NativeDatabase) && Intrinsics.areEqual(getRef(), ((NativeDatabase) other).getRef());
    }

    public int hashCode() {
        return getRef().hashCode();
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void sharedObjectDidRelease() {
        super.sharedObjectDidRelease();
        getRef().close();
    }
}
