package expo.modules.sqlite;

import expo.modules.kotlin.sharedobjects.SharedRef;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeStatement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0013\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lexpo/modules/sqlite/NativeStatement;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Lexpo/modules/sqlite/NativeStatementBinding;", "<init>", "()V", "isFinalized", "", "()Z", "setFinalized", "(Z)V", "sharedObjectDidRelease", "", "equals", "other", "", "hashCode", "", "expo-sqlite_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeStatement extends SharedRef<NativeStatementBinding> {
    private boolean isFinalized;

    public NativeStatement() {
        super(new NativeStatementBinding(), null, 2, null);
    }

    /* JADX INFO: renamed from: isFinalized, reason: from getter */
    public final boolean getIsFinalized() {
        return this.isFinalized;
    }

    public final void setFinalized(boolean z) {
        this.isFinalized = z;
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void sharedObjectDidRelease() {
        super.sharedObjectDidRelease();
        getRef().close();
    }

    public boolean equals(Object other) {
        return (other instanceof NativeStatement) && Intrinsics.areEqual(getRef(), ((NativeStatement) other).getRef());
    }

    public int hashCode() {
        return getRef().hashCode();
    }
}
