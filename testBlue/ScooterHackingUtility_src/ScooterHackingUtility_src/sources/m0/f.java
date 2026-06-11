package m0;

import android.os.Build;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.emoji2.text.d;
import e0.h;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final b f8185a;

    /* loaded from: classes.dex */
    private static class a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final TextView f8186a;

        /* renamed from: b  reason: collision with root package name */
        private final d f8187b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f8188c = true;

        a(TextView textView) {
            this.f8186a = textView;
            this.f8187b = new d(textView);
        }

        private InputFilter[] d(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f8187b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f8187b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> e(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i8 = 0; i8 < inputFilterArr.length; i8++) {
                if (inputFilterArr[i8] instanceof d) {
                    sparseArray.put(i8, inputFilterArr[i8]);
                }
            }
            return sparseArray;
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> e8 = e(inputFilterArr);
            if (e8.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - e8.size()];
            int i8 = 0;
            for (int i9 = 0; i9 < length; i9++) {
                if (e8.indexOfKey(i9) < 0) {
                    inputFilterArr2[i8] = inputFilterArr[i9];
                    i8++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod h(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void i() {
            this.f8186a.setFilters(a(this.f8186a.getFilters()));
        }

        private TransformationMethod k(TransformationMethod transformationMethod) {
            return (!(transformationMethod instanceof h) && !(transformationMethod instanceof PasswordTransformationMethod)) ? new h(transformationMethod) : transformationMethod;
        }

        @Override // m0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f8188c ? f(inputFilterArr) : d(inputFilterArr);
        }

        @Override // m0.f.b
        void b(boolean z7) {
            if (z7) {
                j();
            }
        }

        @Override // m0.f.b
        void c(boolean z7) {
            this.f8188c = z7;
            j();
            i();
        }

        void g(boolean z7) {
            this.f8188c = z7;
        }

        void j() {
            this.f8186a.setTransformationMethod(l(this.f8186a.getTransformationMethod()));
        }

        TransformationMethod l(TransformationMethod transformationMethod) {
            return this.f8188c ? k(transformationMethod) : h(transformationMethod);
        }
    }

    /* loaded from: classes.dex */
    static class b {
        b() {
        }

        InputFilter[] a(InputFilter[] inputFilterArr) {
            return inputFilterArr;
        }

        void b(boolean z7) {
        }

        void c(boolean z7) {
        }
    }

    /* loaded from: classes.dex */
    private static class c extends b {

        /* renamed from: a  reason: collision with root package name */
        private final a f8189a;

        c(TextView textView) {
            this.f8189a = new a(textView);
        }

        private boolean d() {
            return !d.h();
        }

        @Override // m0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return d() ? inputFilterArr : this.f8189a.a(inputFilterArr);
        }

        @Override // m0.f.b
        void b(boolean z7) {
            if (!d()) {
                this.f8189a.b(z7);
            }
        }

        @Override // m0.f.b
        void c(boolean z7) {
            if (d()) {
                this.f8189a.g(z7);
            } else {
                this.f8189a.c(z7);
            }
        }
    }

    public f(TextView textView, boolean z7) {
        h.h(textView, "textView cannot be null");
        if (Build.VERSION.SDK_INT < 19) {
            this.f8185a = new b();
        } else {
            this.f8185a = !z7 ? new c(textView) : new a(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f8185a.a(inputFilterArr);
    }

    public void b(boolean z7) {
        this.f8185a.b(z7);
    }

    public void c(boolean z7) {
        this.f8185a.c(z7);
    }
}
