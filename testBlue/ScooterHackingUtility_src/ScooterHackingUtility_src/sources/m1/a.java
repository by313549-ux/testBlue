package m1;

import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    private final Dialog f8198a;

    /* renamed from: c  reason: collision with root package name */
    private final int f8199c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8200d;

    /* renamed from: e  reason: collision with root package name */
    private final int f8201e;

    public a(Dialog dialog, Rect rect) {
        this.f8198a = dialog;
        this.f8199c = rect.left;
        this.f8200d = rect.top;
        this.f8201e = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(16908290);
        int left = this.f8199c + findViewById.getLeft();
        int width = findViewById.getWidth() + left;
        int top = this.f8200d + findViewById.getTop();
        if (new RectF(left, top, width, findViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i8 = this.f8201e;
            obtain.setLocation((-i8) - 1, (-i8) - 1);
        }
        view.performClick();
        return this.f8198a.onTouchEvent(obtain);
    }
}
