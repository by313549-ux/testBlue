package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* loaded from: classes.dex */
class n implements o {

    /* renamed from: a  reason: collision with root package name */
    private final ViewOverlay f4889a;

    /* INFO: Access modifiers changed from: package-private */
    public n(View view) {
        this.f4889a = view.getOverlay();
    }

    @Override // com.google.android.material.internal.o
    public void a(Drawable drawable) {
        this.f4889a.add(drawable);
    }

    @Override // com.google.android.material.internal.o
    public void b(Drawable drawable) {
        this.f4889a.remove(drawable);
    }
}
