package org.spongycastle.jcajce.provider.util;

import javax.crypto.BadPaddingException;

/* loaded from: classes.dex */
public class d extends BadPaddingException {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f9295a;

    public d(String str, Throwable th) {
        super(str);
        this.f9295a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f9295a;
    }
}
