package com.amazon.a.a.o.c.a;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: RegexpClassNameMatcher.java */
/* JADX INFO: loaded from: classes7.dex */
final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f4375a;

    public e(String str) {
        this(Pattern.compile(str));
    }

    public e(Pattern pattern) {
        if (pattern == null) {
            throw new IllegalArgumentException("Null pattern");
        }
        this.f4375a = pattern;
    }

    @Override // com.amazon.a.a.o.c.a.a
    public boolean a(String str) {
        return this.f4375a.matcher(str).matches();
    }
}
