package m0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.d;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class g implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    private final EditText f8190a;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f8191c;

    /* renamed from: d  reason: collision with root package name */
    private d.e f8192d;

    /* renamed from: e  reason: collision with root package name */
    private int f8193e = Integer.MAX_VALUE;

    /* renamed from: g  reason: collision with root package name */
    private int f8194g = 0;

    /* renamed from: h  reason: collision with root package name */
    private boolean f8195h = true;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a extends d.e {

        /* renamed from: a  reason: collision with root package name */
        private final Reference<EditText> f8196a;

        a(EditText editText) {
            this.f8196a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.d.e
        public void b() {
            super.b();
            g.b(this.f8196a.get(), 1);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public g(EditText editText, boolean z7) {
        this.f8190a = editText;
        this.f8191c = z7;
    }

    private d.e a() {
        if (this.f8192d == null) {
            this.f8192d = new a(this.f8190a);
        }
        return this.f8192d;
    }

    static void b(EditText editText, int i8) {
        if (i8 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            d.b().o(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        return !this.f8195h || (!this.f8191c && !d.h());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
    }

    public void c(boolean z7) {
        if (this.f8195h != z7) {
            if (this.f8192d != null) {
                d.b().t(this.f8192d);
            }
            this.f8195h = z7;
            if (z7) {
                b(this.f8190a, d.b().d());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        if (!this.f8190a.isInEditMode() && !d() && i9 <= i10 && (charSequence instanceof Spannable)) {
            int d8 = d.b().d();
            if (d8 != 0) {
                if (d8 == 1) {
                    d.b().r((Spannable) charSequence, i8, i8 + i10, this.f8193e, this.f8194g);
                    return;
                } else if (d8 != 3) {
                    return;
                }
            }
            d.b().s(a());
        }
    }
}
