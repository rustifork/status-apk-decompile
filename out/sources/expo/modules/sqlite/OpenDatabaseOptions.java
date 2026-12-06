package expo.modules.sqlite;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SQLiteOptions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JI\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u000f¨\u0006("}, d2 = {"Lexpo/modules/sqlite/OpenDatabaseOptions;", "Lexpo/modules/kotlin/records/Record;", "enableChangeListener", "", "useNewConnection", "finalizeUnusedStatementsBeforeClosing", "libSQLUrl", "", "libSQLAuthToken", "libSQLRemoteOnly", "<init>", "(ZZZLjava/lang/String;Ljava/lang/String;Z)V", "getEnableChangeListener$annotations", "()V", "getEnableChangeListener", "()Z", "getUseNewConnection$annotations", "getUseNewConnection", "getFinalizeUnusedStatementsBeforeClosing$annotations", "getFinalizeUnusedStatementsBeforeClosing", "getLibSQLUrl$annotations", "getLibSQLUrl", "()Ljava/lang/String;", "getLibSQLAuthToken$annotations", "getLibSQLAuthToken", "getLibSQLRemoteOnly$annotations", "getLibSQLRemoteOnly", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "expo-sqlite_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenDatabaseOptions implements Record {
    private final boolean enableChangeListener;
    private final boolean finalizeUnusedStatementsBeforeClosing;
    private final String libSQLAuthToken;
    private final boolean libSQLRemoteOnly;
    private final String libSQLUrl;
    private final boolean useNewConnection;

    public OpenDatabaseOptions() {
        this(false, false, false, null, null, false, 63, null);
    }

    public static /* synthetic */ OpenDatabaseOptions copy$default(OpenDatabaseOptions openDatabaseOptions, boolean z, boolean z2, boolean z3, String str, String str2, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = openDatabaseOptions.enableChangeListener;
        }
        if ((i & 2) != 0) {
            z2 = openDatabaseOptions.useNewConnection;
        }
        if ((i & 4) != 0) {
            z3 = openDatabaseOptions.finalizeUnusedStatementsBeforeClosing;
        }
        if ((i & 8) != 0) {
            str = openDatabaseOptions.libSQLUrl;
        }
        if ((i & 16) != 0) {
            str2 = openDatabaseOptions.libSQLAuthToken;
        }
        if ((i & 32) != 0) {
            z4 = openDatabaseOptions.libSQLRemoteOnly;
        }
        String str3 = str2;
        boolean z5 = z4;
        return openDatabaseOptions.copy(z, z2, z3, str, str3, z5);
    }

    @Field
    public static /* synthetic */ void getEnableChangeListener$annotations() {
    }

    @Field
    public static /* synthetic */ void getFinalizeUnusedStatementsBeforeClosing$annotations() {
    }

    @Field
    public static /* synthetic */ void getLibSQLAuthToken$annotations() {
    }

    @Field
    public static /* synthetic */ void getLibSQLRemoteOnly$annotations() {
    }

    @Field
    public static /* synthetic */ void getLibSQLUrl$annotations() {
    }

    @Field
    public static /* synthetic */ void getUseNewConnection$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnableChangeListener() {
        return this.enableChangeListener;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUseNewConnection() {
        return this.useNewConnection;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFinalizeUnusedStatementsBeforeClosing() {
        return this.finalizeUnusedStatementsBeforeClosing;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLibSQLUrl() {
        return this.libSQLUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLibSQLAuthToken() {
        return this.libSQLAuthToken;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getLibSQLRemoteOnly() {
        return this.libSQLRemoteOnly;
    }

    public final OpenDatabaseOptions copy(boolean enableChangeListener, boolean useNewConnection, boolean finalizeUnusedStatementsBeforeClosing, String libSQLUrl, String libSQLAuthToken, boolean libSQLRemoteOnly) {
        return new OpenDatabaseOptions(enableChangeListener, useNewConnection, finalizeUnusedStatementsBeforeClosing, libSQLUrl, libSQLAuthToken, libSQLRemoteOnly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenDatabaseOptions)) {
            return false;
        }
        OpenDatabaseOptions openDatabaseOptions = (OpenDatabaseOptions) other;
        return this.enableChangeListener == openDatabaseOptions.enableChangeListener && this.useNewConnection == openDatabaseOptions.useNewConnection && this.finalizeUnusedStatementsBeforeClosing == openDatabaseOptions.finalizeUnusedStatementsBeforeClosing && Intrinsics.areEqual(this.libSQLUrl, openDatabaseOptions.libSQLUrl) && Intrinsics.areEqual(this.libSQLAuthToken, openDatabaseOptions.libSQLAuthToken) && this.libSQLRemoteOnly == openDatabaseOptions.libSQLRemoteOnly;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.enableChangeListener) * 31) + Boolean.hashCode(this.useNewConnection)) * 31) + Boolean.hashCode(this.finalizeUnusedStatementsBeforeClosing)) * 31;
        String str = this.libSQLUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.libSQLAuthToken;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.libSQLRemoteOnly);
    }

    public String toString() {
        return "OpenDatabaseOptions(enableChangeListener=" + this.enableChangeListener + ", useNewConnection=" + this.useNewConnection + ", finalizeUnusedStatementsBeforeClosing=" + this.finalizeUnusedStatementsBeforeClosing + ", libSQLUrl=" + this.libSQLUrl + ", libSQLAuthToken=" + this.libSQLAuthToken + ", libSQLRemoteOnly=" + this.libSQLRemoteOnly + ")";
    }

    public OpenDatabaseOptions(boolean z, boolean z2, boolean z3, String str, String str2, boolean z4) {
        this.enableChangeListener = z;
        this.useNewConnection = z2;
        this.finalizeUnusedStatementsBeforeClosing = z3;
        this.libSQLUrl = str;
        this.libSQLAuthToken = str2;
        this.libSQLRemoteOnly = z4;
    }

    public /* synthetic */ OpenDatabaseOptions(boolean z, boolean z2, boolean z3, String str, String str2, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? false : z4);
    }

    public final boolean getEnableChangeListener() {
        return this.enableChangeListener;
    }

    public final boolean getUseNewConnection() {
        return this.useNewConnection;
    }

    public final boolean getFinalizeUnusedStatementsBeforeClosing() {
        return this.finalizeUnusedStatementsBeforeClosing;
    }

    public final String getLibSQLUrl() {
        return this.libSQLUrl;
    }

    public final String getLibSQLAuthToken() {
        return this.libSQLAuthToken;
    }

    public final boolean getLibSQLRemoteOnly() {
        return this.libSQLRemoteOnly;
    }
}
