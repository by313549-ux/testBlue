package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import d.j;
import m0.f;

/* loaded from: classes.dex */
class m {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f1074a;

    /* renamed from: b  reason: collision with root package name */
    private final f f1075b;

    /* INFO: Access modifiers changed from: package-private */
    public m(TextView textView) {
        this.f1074a = textView;
        this.f1075b = new f(textView, false);
    }

    /* INFO: Access modifiers changed from: package-private */
    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f1075b.a(inputFilterArr);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Finally extract failed */
    public void b(AttributeSet attributeSet, int i8) {
        TypedArray obtainStyledAttributes = this.f1074a.getContext().obtainStyledAttributes(attributeSet, j.f5494g0, i8, 0);
        try {
            int i9 = j.f5564u0;
            boolean z7 = true;
            if (obtainStyledAttributes.hasValue(i9)) {
                z7 = obtainStyledAttributes.getBoolean(i9, true);
            }
            obtainStyledAttributes.recycle();
            d(z7);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(boolean z7) {
        this.f1075b.b(z7);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(boolean z7) {
        this.f1075b.c(z7);
    }
}
