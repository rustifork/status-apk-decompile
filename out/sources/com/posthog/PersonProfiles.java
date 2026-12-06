package com.posthog;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PersonProfiles.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/posthog/PersonProfiles;", "", "<init>", "(Ljava/lang/String;I)V", "NEVER", "ALWAYS", "IDENTIFIED_ONLY", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PersonProfiles {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PersonProfiles[] $VALUES;
    public static final PersonProfiles NEVER = new PersonProfiles("NEVER", 0);
    public static final PersonProfiles ALWAYS = new PersonProfiles("ALWAYS", 1);
    public static final PersonProfiles IDENTIFIED_ONLY = new PersonProfiles("IDENTIFIED_ONLY", 2);

    private static final /* synthetic */ PersonProfiles[] $values() {
        return new PersonProfiles[]{NEVER, ALWAYS, IDENTIFIED_ONLY};
    }

    public static EnumEntries<PersonProfiles> getEntries() {
        return $ENTRIES;
    }

    private PersonProfiles(String str, int i) {
    }

    static {
        PersonProfiles[] personProfilesArr$values = $values();
        $VALUES = personProfilesArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(personProfilesArr$values);
    }

    public static PersonProfiles valueOf(String str) {
        return (PersonProfiles) Enum.valueOf(PersonProfiles.class, str);
    }

    public static PersonProfiles[] values() {
        return (PersonProfiles[]) $VALUES.clone();
    }
}
