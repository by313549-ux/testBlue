package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class b extends e.b {

    /* renamed from: d  reason: collision with root package name */
    final AlertController f352d = new AlertController(getContext(), this, getWindow());

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final AlertController.f f353a;

        /* renamed from: b  reason: collision with root package name */
        private final int f354b;

        public a(Context context) {
            this(context, b.g(context, 0));
        }

        public a(Context context, int i8) {
            this.f353a = new AlertController.f(new ContextThemeWrapper(context, b.g(context, i8)));
            this.f354b = i8;
        }

        public b a() {
            b bVar = new b(this.f353a.f312a, this.f354b);
            this.f353a.a(bVar.f352d);
            bVar.setCancelable(this.f353a.f329r);
            if (this.f353a.f329r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f353a.f330s);
            bVar.setOnDismissListener(this.f353a.f331t);
            DialogInterface.OnKeyListener onKeyListener = this.f353a.f332u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public Context b() {
            return this.f353a.f312a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f353a;
            fVar.f334w = listAdapter;
            fVar.f335x = onClickListener;
            return this;
        }

        public a d(boolean z7) {
            this.f353a.f329r = z7;
            return this;
        }

        public a e(View view) {
            this.f353a.f318g = view;
            return this;
        }

        public a f(Drawable drawable) {
            this.f353a.f315d = drawable;
            return this;
        }

        public a g(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f353a;
            fVar.f333v = charSequenceArr;
            fVar.f335x = onClickListener;
            return this;
        }

        public a h(CharSequence charSequence) {
            this.f353a.f319h = charSequence;
            return this;
        }

        public a i(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f353a;
            fVar.f323l = charSequence;
            fVar.f325n = onClickListener;
            return this;
        }

        public a j(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f353a;
            fVar.f326o = charSequence;
            fVar.f328q = onClickListener;
            return this;
        }

        public a k(DialogInterface.OnKeyListener onKeyListener) {
            this.f353a.f332u = onKeyListener;
            return this;
        }

        public a l(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f353a;
            fVar.f320i = charSequence;
            fVar.f322k = onClickListener;
            return this;
        }

        public a m(ListAdapter listAdapter, int i8, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f353a;
            fVar.f334w = listAdapter;
            fVar.f335x = onClickListener;
            fVar.I = i8;
            fVar.H = true;
            return this;
        }

        public a n(CharSequence[] charSequenceArr, int i8, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f353a;
            fVar.f333v = charSequenceArr;
            fVar.f335x = onClickListener;
            fVar.I = i8;
            fVar.H = true;
            return this;
        }

        public a o(CharSequence charSequence) {
            this.f353a.f317f = charSequence;
            return this;
        }

        public a p(View view) {
            AlertController.f fVar = this.f353a;
            fVar.f337z = view;
            fVar.f336y = 0;
            fVar.E = false;
            return this;
        }

        public b q() {
            b a8 = a();
            a8.show();
            return a8;
        }
    }

    protected b(Context context, int i8) {
        super(context, g(context, i8));
    }

    static int g(Context context, int i8) {
        if (((i8 >>> 24) & 255) >= 1) {
            return i8;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(d.a.o_res_0x7f04002a, typedValue, true);
        return typedValue.resourceId;
    }

    public Button e(int i8) {
        return this.f352d.c(i8);
    }

    public ListView f() {
        return this.f352d.e();
    }

    public void i(int i8, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f352d.l(i8, charSequence, onClickListener, null, null);
    }

    public void j(View view) {
        this.f352d.m(view);
    }

    public void k(CharSequence charSequence) {
        this.f352d.p(charSequence);
    }

    @Override // e.b, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f352d.f();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (this.f352d.h(i8, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i8, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i8, KeyEvent keyEvent) {
        if (this.f352d.i(i8, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i8, keyEvent);
    }

    @Override // e.b, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f352d.r(charSequence);
    }
}
