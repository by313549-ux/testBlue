package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import r.e;

/* loaded from: classes.dex */
public class g extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f1580a;

    /* renamed from: c  reason: collision with root package name */
    private View f1581c;

    /* renamed from: d  reason: collision with root package name */
    private int f1582d;

    public void a(ConstraintLayout constraintLayout) {
        if (this.f1581c != null) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
            ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f1581c.getLayoutParams();
            bVar2.f1411v0.g1(0);
            e.b y7 = bVar.f1411v0.y();
            e.b bVar3 = e.b.FIXED;
            if (y7 != bVar3) {
                bVar.f1411v0.h1(bVar2.f1411v0.U());
            }
            if (bVar.f1411v0.R() != bVar3) {
                bVar.f1411v0.I0(bVar2.f1411v0.v());
            }
            bVar2.f1411v0.g1(8);
        }
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f1580a == -1 && !isInEditMode()) {
            setVisibility(this.f1582d);
        }
        View findViewById = constraintLayout.findViewById(this.f1580a);
        this.f1581c = findViewById;
        if (findViewById != null) {
            ((ConstraintLayout.b) findViewById.getLayoutParams()).f1387j0 = true;
            this.f1581c.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f1581c;
    }

    public int getEmptyVisibility() {
        return this.f1582d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((width / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((height / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i8) {
        View findViewById;
        if (this.f1580a != i8) {
            View view = this.f1581c;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.b) this.f1581c.getLayoutParams()).f1387j0 = false;
                this.f1581c = null;
            }
            this.f1580a = i8;
            if (i8 != -1 && (findViewById = ((View) getParent()).findViewById(i8)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    public void setEmptyVisibility(int i8) {
        this.f1582d = i8;
    }
}
