package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import d.j;
import m0.a;

/* loaded from: classes.dex */
class l {

    /* renamed from: a  reason: collision with root package name */
    private final EditText f1048a;

    /* renamed from: b  reason: collision with root package name */
    private final a f1049b;

    /* INFO: Access modifiers changed from: package-private */
    public l(EditText editText) {
        this.f1048a = editText;
        this.f1049b = new a(editText, false);
    }

    /* INFO: Access modifiers changed from: package-private */
    public KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f1049b.a(keyListener) : keyListener;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Finally extract failed */
    public void c(AttributeSet attributeSet, int i8) {
        TypedArray obtainStyledAttributes = this.f1048a.getContext().obtainStyledAttributes(attributeSet, j.f5494g0, i8, 0);
        try {
            int i9 = j.f5564u0;
            boolean z7 = true;
            if (obtainStyledAttributes.hasValue(i9)) {
                z7 = obtainStyledAttributes.getBoolean(i9, true);
            }
            obtainStyledAttributes.recycle();
            e(z7);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public InputConnection d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f1049b.b(inputConnection, editorInfo);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(boolean z7) {
        this.f1049b.c(z7);
    }
}
