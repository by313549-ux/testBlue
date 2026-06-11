package org.spongycastle.crypto.ec;

import z5.g;

/* loaded from: classes.dex */
public class ECPair {

    /* renamed from: x  reason: collision with root package name */
    private final g f9161x;

    /* renamed from: y  reason: collision with root package name */
    private final g f9162y;

    public ECPair(g gVar, g gVar2) {
        this.f9161x = gVar;
        this.f9162y = gVar2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPair) {
            return equals((ECPair) obj);
        }
        return false;
    }

    public boolean equals(ECPair eCPair) {
        return eCPair.getX().e(getX()) && eCPair.getY().e(getY());
    }

    public g getX() {
        return this.f9161x;
    }

    public g getY() {
        return this.f9162y;
    }

    public int hashCode() {
        return this.f9161x.hashCode() + (this.f9162y.hashCode() * 37);
    }
}
