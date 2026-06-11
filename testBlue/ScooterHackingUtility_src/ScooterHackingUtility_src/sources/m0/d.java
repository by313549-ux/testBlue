package m0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.d;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class d implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f8179a;

    /* renamed from: b  reason: collision with root package name */
    private d.e f8180b;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a extends d.e {

        /* renamed from: a  reason: collision with root package name */
        private final Reference<TextView> f8181a;

        /* renamed from: b  reason: collision with root package name */
        private final Reference<d> f8182b;

        a(TextView textView, d dVar) {
            this.f8181a = new WeakReference(textView);
            this.f8182b = new WeakReference(dVar);
        }

        private boolean c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.d.e
        public void b() {
            super.b();
            TextView textView = this.f8181a.get();
            if (c(textView, this.f8182b.get()) && textView.isAttachedToWindow()) {
                CharSequence o8 = androidx.emoji2.text.d.b().o(textView.getText());
                int selectionStart = Selection.getSelectionStart(o8);
                int selectionEnd = Selection.getSelectionEnd(o8);
                textView.setText(o8);
                if (o8 instanceof Spannable) {
                    d.b((Spannable) o8, selectionStart, selectionEnd);
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public d(TextView textView) {
        this.f8179a = textView;
    }

    private d.e a() {
        if (this.f8180b == null) {
            this.f8180b = new a(this.f8179a, this);
        }
        return this.f8180b;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void b(Spannable spannable, int i8, int i9) {
        if (i8 >= 0 && i9 >= 0) {
            Selection.setSelection(spannable, i8, i9);
        } else if (i8 >= 0) {
            Selection.setSelection(spannable, i8);
        } else if (i9 >= 0) {
            Selection.setSelection(spannable, i9);
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i8, int i9, Spanned spanned, int i10, int i11) {
        if (this.f8179a.isInEditMode()) {
            return charSequence;
        }
        int d8 = androidx.emoji2.text.d.b().d();
        if (d8 != 0) {
            boolean z7 = true;
            if (d8 == 1) {
                if (i11 == 0 && i10 == 0 && spanned.length() == 0 && charSequence == this.f8179a.getText()) {
                    z7 = false;
                }
                if (!z7 || charSequence == null) {
                    return charSequence;
                }
                if (!(i8 == 0 && i9 == charSequence.length())) {
                    charSequence = charSequence.subSequence(i8, i9);
                }
                return androidx.emoji2.text.d.b().p(charSequence, 0, charSequence.length());
            } else if (d8 != 3) {
                return charSequence;
            }
        }
        androidx.emoji2.text.d.b().s(a());
        return charSequence;
    }
}
