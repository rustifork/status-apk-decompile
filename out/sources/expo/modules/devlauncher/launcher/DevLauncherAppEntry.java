package expo.modules.devlauncher.launcher;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevLauncherRecentlyOpenedAppsRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003JR\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0007\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, d2 = {"Lexpo/modules/devlauncher/launcher/DevLauncherAppEntry;", "", "timestamp", "", "name", "", "url", "isEASUpdate", "", "updateMessage", "branchName", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getTimestamp", "()J", "getName", "()Ljava/lang/String;", "getUrl", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUpdateMessage", "getBranchName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lexpo/modules/devlauncher/launcher/DevLauncherAppEntry;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "expo-dev-launcher_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DevLauncherAppEntry {
    public static final int $stable = 0;
    private final String branchName;
    private final Boolean isEASUpdate;
    private final String name;
    private final long timestamp;
    private final String updateMessage;
    private final String url;

    public static /* synthetic */ DevLauncherAppEntry copy$default(DevLauncherAppEntry devLauncherAppEntry, long j, String str, String str2, Boolean bool, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = devLauncherAppEntry.timestamp;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = devLauncherAppEntry.name;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = devLauncherAppEntry.url;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            bool = devLauncherAppEntry.isEASUpdate;
        }
        Boolean bool2 = bool;
        if ((i & 16) != 0) {
            str3 = devLauncherAppEntry.updateMessage;
        }
        String str7 = str3;
        if ((i & 32) != 0) {
            str4 = devLauncherAppEntry.branchName;
        }
        return devLauncherAppEntry.copy(j2, str5, str6, bool2, str7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsEASUpdate() {
        return this.isEASUpdate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUpdateMessage() {
        return this.updateMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBranchName() {
        return this.branchName;
    }

    public final DevLauncherAppEntry copy(long timestamp, String name, String url, Boolean isEASUpdate, String updateMessage, String branchName) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new DevLauncherAppEntry(timestamp, name, url, isEASUpdate, updateMessage, branchName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DevLauncherAppEntry)) {
            return false;
        }
        DevLauncherAppEntry devLauncherAppEntry = (DevLauncherAppEntry) other;
        return this.timestamp == devLauncherAppEntry.timestamp && Intrinsics.areEqual(this.name, devLauncherAppEntry.name) && Intrinsics.areEqual(this.url, devLauncherAppEntry.url) && Intrinsics.areEqual(this.isEASUpdate, devLauncherAppEntry.isEASUpdate) && Intrinsics.areEqual(this.updateMessage, devLauncherAppEntry.updateMessage) && Intrinsics.areEqual(this.branchName, devLauncherAppEntry.branchName);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.timestamp) * 31;
        String str = this.name;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.url.hashCode()) * 31;
        Boolean bool = this.isEASUpdate;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.updateMessage;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.branchName;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "DevLauncherAppEntry(timestamp=" + this.timestamp + ", name=" + this.name + ", url=" + this.url + ", isEASUpdate=" + this.isEASUpdate + ", updateMessage=" + this.updateMessage + ", branchName=" + this.branchName + ")";
    }

    public DevLauncherAppEntry(long j, String str, String url, Boolean bool, String str2, String str3) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.timestamp = j;
        this.name = str;
        this.url = url;
        this.isEASUpdate = bool;
        this.updateMessage = str2;
        this.branchName = str3;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Boolean isEASUpdate() {
        return this.isEASUpdate;
    }

    public final String getUpdateMessage() {
        return this.updateMessage;
    }

    public final String getBranchName() {
        return this.branchName;
    }
}
