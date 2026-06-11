package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    private int f2082a;

    /* renamed from: b  reason: collision with root package name */
    private int f2083b;

    public s(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f2082a | this.f2083b;
    }

    public void b(View view, View view2, int i8) {
        c(view, view2, i8, 0);
    }

    public void c(View view, View view2, int i8, int i9) {
        if (i9 == 1) {
            this.f2083b = i8;
        } else {
            this.f2082a = i8;
        }
    }

    public void d(View view) {
        e(view, 0);
    }

    public void e(View view, int i8) {
        if (i8 == 1) {
            this.f2083b = 0;
        } else {
            this.f2082a = 0;
        }
    }
}
