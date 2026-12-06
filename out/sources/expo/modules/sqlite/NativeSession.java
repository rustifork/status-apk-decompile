package expo.modules.sqlite;

import expo.modules.kotlin.sharedobjects.SharedRef;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lexpo/modules/sqlite/NativeSession;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Lexpo/modules/sqlite/NativeSessionBinding;", "<init>", "()V", "sharedObjectDidRelease", "", "equals", "", "other", "", "hashCode", "", "expo-sqlite_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeSession extends SharedRef<NativeSessionBinding> {
    public NativeSession() {
        super(new NativeSessionBinding(), null, 2, null);
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public void sharedObjectDidRelease() {
        super.sharedObjectDidRelease();
        getRef().close();
    }

    public boolean equals(Object other) {
        return (other instanceof NativeSession) && Intrinsics.areEqual(getRef(), ((NativeSession) other).getRef());
    }

    public int hashCode() {
        return getRef().hashCode();
    }
}
