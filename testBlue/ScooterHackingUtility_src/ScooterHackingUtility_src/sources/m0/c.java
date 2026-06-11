package m0;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji2.text.d;

/* loaded from: classes.dex */
final class c extends InputConnectionWrapper {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f8177a;

    /* renamed from: b  reason: collision with root package name */
    private final a f8178b;

    /* loaded from: classes.dex */
    public static class a {
        public boolean a(InputConnection inputConnection, Editable editable, int i8, int i9, boolean z7) {
            return d.e(inputConnection, editable, i8, i9, z7);
        }

        public void b(EditorInfo editorInfo) {
            if (d.h()) {
                d.b().u(editorInfo);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new a());
    }

    c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo, a aVar) {
        super(inputConnection, false);
        this.f8177a = textView;
        this.f8178b = aVar;
        aVar.b(editorInfo);
    }

    private Editable a() {
        return this.f8177a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i8, int i9) {
        return this.f8178b.a(this, a(), i8, i9, false) || super.deleteSurroundingText(i8, i9);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i8, int i9) {
        return this.f8178b.a(this, a(), i8, i9, true) || super.deleteSurroundingTextInCodePoints(i8, i9);
    }
}
