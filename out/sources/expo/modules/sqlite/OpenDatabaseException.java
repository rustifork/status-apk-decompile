package expo.modules.sqlite;

import com.mbridge.msdk.MBridgeConstans;
import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SQLExceptions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lexpo/modules/sqlite/OpenDatabaseException;", "Lexpo/modules/kotlin/exception/CodedException;", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "additionalInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "expo-sqlite_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenDatabaseException extends CodedException {
    public /* synthetic */ OpenDatabaseException(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenDatabaseException(String path, String str) {
        super(StringsKt.trim((CharSequence) ("Could not open database " + path + ". " + (str == null ? "" : str))).toString(), null, 2, null);
        Intrinsics.checkNotNullParameter(path, "path");
    }
}
