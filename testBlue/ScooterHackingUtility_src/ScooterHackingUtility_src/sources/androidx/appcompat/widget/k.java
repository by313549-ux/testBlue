package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.core.view.a0;
import androidx.core.view.c;
import androidx.core.view.v;
import androidx.core.view.y;
import androidx.core.widget.j;
import d.a;
import h0.b;

/* loaded from: classes.dex */
public class k extends EditText implements y, v {

    /* renamed from: a  reason: collision with root package name */
    private final e f1028a;

    /* renamed from: c  reason: collision with root package name */
    private final a0 f1029c;

    /* renamed from: d  reason: collision with root package name */
    private final z f1030d;

    /* renamed from: e  reason: collision with root package name */
    private final androidx.core.widget.k f1031e;

    /* renamed from: g  reason: collision with root package name */
    private final l f1032g;

    public k(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.B);
    }

    public k(Context context, AttributeSet attributeSet, int i8) {
        super(v0.b(context), attributeSet, i8);
        t0.a(this, getContext());
        e eVar = new e(this);
        this.f1028a = eVar;
        eVar.e(attributeSet, i8);
        a0 a0Var = new a0(this);
        this.f1029c = a0Var;
        a0Var.m(attributeSet, i8);
        a0Var.b();
        this.f1030d = new z(this);
        this.f1031e = new androidx.core.widget.k();
        l lVar = new l(this);
        this.f1032g = lVar;
        lVar.c(attributeSet, i8);
        b(lVar);
    }

    @Override // androidx.core.view.v
    public c a(c cVar) {
        return this.f1031e.a(this, cVar);
    }

    void b(l lVar) {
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
        e eVar = this.f1028a;
        if (eVar != null) {
            eVar.b();
        }
        a0 a0Var = this.f1029c;
        if (a0Var != null) {
            a0Var.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return j.s(super.getCustomSelectionActionModeCallback());
    }

    @Override // androidx.core.view.y
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f1028a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.y
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f1028a;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        z zVar;
        return (Build.VERSION.SDK_INT >= 28 || (zVar = this.f1030d) == null) ? super.getTextClassifier() : zVar.a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] J;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1029c.r(this, onCreateInputConnection, editorInfo);
        InputConnection a8 = n.a(onCreateInputConnection, editorInfo, this);
        if (!(a8 == null || Build.VERSION.SDK_INT > 30 || (J = a0.J(this)) == null)) {
            h0.a.d(editorInfo, J);
            a8 = b.b(this, a8, editorInfo);
        }
        return this.f1032g.d(a8, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (v.a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.TextView
    public boolean onTextContextMenuItem(int i8) {
        if (v.b(this, i8)) {
            return true;
        }
        return super.onTextContextMenuItem(i8);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f1028a;
        if (eVar != null) {
            eVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        e eVar = this.f1028a;
        if (eVar != null) {
            eVar.g(i8);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j.t(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z7) {
        this.f1032g.e(z7);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f1032g.a(keyListener));
    }

    @Override // androidx.core.view.y
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f1028a;
        if (eVar != null) {
            eVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.y
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f1028a;
        if (eVar != null) {
            eVar.j(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        a0 a0Var = this.f1029c;
        if (a0Var != null) {
            a0Var.q(context, i8);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        z zVar;
        if (Build.VERSION.SDK_INT >= 28 || (zVar = this.f1030d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            zVar.b(textClassifier);
        }
    }
}
