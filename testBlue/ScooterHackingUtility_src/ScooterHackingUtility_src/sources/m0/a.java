package m0;

import android.os.Build;
import android.text.method.KeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import e0.h;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b f8169a;

    /* renamed from: b  reason: collision with root package name */
    private int f8170b = Integer.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private int f8171c = 0;

    /* renamed from: m0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0122a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final EditText f8172a;

        /* renamed from: b  reason: collision with root package name */
        private final g f8173b;

        C0122a(EditText editText, boolean z7) {
            this.f8172a = editText;
            g gVar = new g(editText, z7);
            this.f8173b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(b.getInstance());
        }

        @Override // m0.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return new e(keyListener);
        }

        @Override // m0.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f8172a, inputConnection, editorInfo);
        }

        @Override // m0.a.b
        void c(boolean z7) {
            this.f8173b.c(z7);
        }
    }

    /* loaded from: classes.dex */
    static class b {
        b() {
        }

        KeyListener a(KeyListener keyListener) {
            return keyListener;
        }

        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection;
        }

        void c(boolean z7) {
        }
    }

    public a(EditText editText, boolean z7) {
        h.h(editText, "editText cannot be null");
        if (Build.VERSION.SDK_INT < 19) {
            this.f8169a = new b();
        } else {
            this.f8169a = new C0122a(editText, z7);
        }
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f8169a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f8169a.b(inputConnection, editorInfo);
    }

    public void c(boolean z7) {
        this.f8169a.c(z7);
    }
}
