package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import androidx.core.view.y;
import d.a;

/* loaded from: classes.dex */
public class q extends MultiAutoCompleteTextView implements y {

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f1098e = {16843126};

    /* renamed from: a  reason: collision with root package name */
    private final e f1099a;

    /* renamed from: c  reason: collision with root package name */
    private final a0 f1100c;

    /* renamed from: d  reason: collision with root package name */
    private final l f1101d;

    public q(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.f5437p);
    }

    public q(Context context, AttributeSet attributeSet, int i8) {
        super(v0.b(context), attributeSet, i8);
        t0.a(this, getContext());
        y0 v7 = y0.v(getContext(), attributeSet, f1098e, i8, 0);
        if (v7.s(0)) {
            setDropDownBackgroundDrawable(v7.g(0));
        }
        v7.w();
        e eVar = new e(this);
        this.f1099a = eVar;
        eVar.e(attributeSet, i8);
        a0 a0Var = new a0(this);
        this.f1100c = a0Var;
        a0Var.m(attributeSet, i8);
        a0Var.b();
        l lVar = new l(this);
        this.f1101d = lVar;
        lVar.c(attributeSet, i8);
        a(lVar);
    }

    void a(l lVar) {
        KeyListener keyListener = getKeyListener();
        if (lVar.b(keyListener)) {
            boolean isFocusable = super.isFocusable();
            int inputType = super.getInputType();
            KeyListener a8 = lVar.a(keyListener);
            if (a8 != keyListener) {
                super.setKeyListener(a8);
                super.setRawInputType(inputType);
                super.setFocusable(isFocusable);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f1099a;
        if (eVar != null) {
            eVar.b();
        }
        a0 a0Var = this.f1100c;
        if (a0Var != null) {
            a0Var.b();
        }
    }

    @Override // androidx.core.view.y
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f1099a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.y
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f1099a;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f1101d.d(n.a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f1099a;
        if (eVar != null) {
            eVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        e eVar = this.f1099a;
        if (eVar != null) {
            eVar.g(i8);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i8) {
        setDropDownBackgroundDrawable(f.a.b(getContext(), i8));
    }

    public void setEmojiCompatEnabled(boolean z7) {
        this.f1101d.e(z7);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f1101d.a(keyListener));
    }

    @Override // androidx.core.view.y
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f1099a;
        if (eVar != null) {
            eVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.y
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f1099a;
        if (eVar != null) {
            eVar.j(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        a0 a0Var = this.f1100c;
        if (a0Var != null) {
            a0Var.q(context, i8);
        }
    }
}
