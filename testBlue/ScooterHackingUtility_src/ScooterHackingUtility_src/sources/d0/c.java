package d0;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes.dex */
public class c implements Spannable {

    /* renamed from: e  reason: collision with root package name */
    private static final Object f5612e = new Object();

    /* renamed from: a  reason: collision with root package name */
    private final Spannable f5613a;

    /* renamed from: c  reason: collision with root package name */
    private final a f5614c;

    /* renamed from: d  reason: collision with root package name */
    private final PrecomputedText f5615d;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final TextPaint f5616a;

        /* renamed from: b  reason: collision with root package name */
        private final TextDirectionHeuristic f5617b;

        /* renamed from: c  reason: collision with root package name */
        private final int f5618c;

        /* renamed from: d  reason: collision with root package name */
        private final int f5619d;

        /* renamed from: e  reason: collision with root package name */
        final PrecomputedText.Params f5620e;

        /* renamed from: d0.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0080a {

            /* renamed from: a  reason: collision with root package name */
            private final TextPaint f5621a;

            /* renamed from: b  reason: collision with root package name */
            private TextDirectionHeuristic f5622b;

            /* renamed from: c  reason: collision with root package name */
            private int f5623c;

            /* renamed from: d  reason: collision with root package name */
            private int f5624d;

            public C0080a(TextPaint textPaint) {
                this.f5621a = textPaint;
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 23) {
                    this.f5623c = 1;
                    this.f5624d = 1;
                } else {
                    this.f5624d = 0;
                    this.f5623c = 0;
                }
                this.f5622b = i8 >= 18 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : null;
            }

            public a a() {
                return new a(this.f5621a, this.f5622b, this.f5623c, this.f5624d);
            }

            public C0080a b(int i8) {
                this.f5623c = i8;
                return this;
            }

            public C0080a c(int i8) {
                this.f5624d = i8;
                return this;
            }

            public C0080a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f5622b = textDirectionHeuristic;
                return this;
            }
        }

        public a(PrecomputedText.Params params) {
            this.f5616a = params.getTextPaint();
            this.f5617b = params.getTextDirection();
            this.f5618c = params.getBreakStrategy();
            this.f5619d = params.getHyphenationFrequency();
            this.f5620e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i8, int i9) {
            this.f5620e = Build.VERSION.SDK_INT >= 29 ? new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i8).setHyphenationFrequency(i9).setTextDirection(textDirectionHeuristic).build() : null;
            this.f5616a = textPaint;
            this.f5617b = textDirectionHeuristic;
            this.f5618c = i8;
            this.f5619d = i9;
        }

        public boolean a(a aVar) {
            int i8 = Build.VERSION.SDK_INT;
            if ((i8 >= 23 && (this.f5618c != aVar.b() || this.f5619d != aVar.c())) || this.f5616a.getTextSize() != aVar.e().getTextSize() || this.f5616a.getTextScaleX() != aVar.e().getTextScaleX() || this.f5616a.getTextSkewX() != aVar.e().getTextSkewX()) {
                return false;
            }
            if ((i8 >= 21 && (this.f5616a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f5616a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()))) || this.f5616a.getFlags() != aVar.e().getFlags()) {
                return false;
            }
            if (i8 >= 24) {
                if (!this.f5616a.getTextLocales().equals(aVar.e().getTextLocales())) {
                    return false;
                }
            } else if (i8 >= 17 && !this.f5616a.getTextLocale().equals(aVar.e().getTextLocale())) {
                return false;
            }
            return this.f5616a.getTypeface() == null ? aVar.e().getTypeface() == null : this.f5616a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f5618c;
        }

        public int c() {
            return this.f5619d;
        }

        public TextDirectionHeuristic d() {
            return this.f5617b;
        }

        public TextPaint e() {
            return this.f5616a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!a(aVar)) {
                return false;
            }
            return Build.VERSION.SDK_INT < 18 || this.f5617b == aVar.d();
        }

        public int hashCode() {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 24) {
                return e0.c.b(Float.valueOf(this.f5616a.getTextSize()), Float.valueOf(this.f5616a.getTextScaleX()), Float.valueOf(this.f5616a.getTextSkewX()), Float.valueOf(this.f5616a.getLetterSpacing()), Integer.valueOf(this.f5616a.getFlags()), this.f5616a.getTextLocales(), this.f5616a.getTypeface(), Boolean.valueOf(this.f5616a.isElegantTextHeight()), this.f5617b, Integer.valueOf(this.f5618c), Integer.valueOf(this.f5619d));
            }
            if (i8 >= 21) {
                return e0.c.b(Float.valueOf(this.f5616a.getTextSize()), Float.valueOf(this.f5616a.getTextScaleX()), Float.valueOf(this.f5616a.getTextSkewX()), Float.valueOf(this.f5616a.getLetterSpacing()), Integer.valueOf(this.f5616a.getFlags()), this.f5616a.getTextLocale(), this.f5616a.getTypeface(), Boolean.valueOf(this.f5616a.isElegantTextHeight()), this.f5617b, Integer.valueOf(this.f5618c), Integer.valueOf(this.f5619d));
            }
            if (i8 < 18 && i8 < 17) {
                return e0.c.b(Float.valueOf(this.f5616a.getTextSize()), Float.valueOf(this.f5616a.getTextScaleX()), Float.valueOf(this.f5616a.getTextSkewX()), Integer.valueOf(this.f5616a.getFlags()), this.f5616a.getTypeface(), this.f5617b, Integer.valueOf(this.f5618c), Integer.valueOf(this.f5619d));
            }
            return e0.c.b(Float.valueOf(this.f5616a.getTextSize()), Float.valueOf(this.f5616a.getTextScaleX()), Float.valueOf(this.f5616a.getTextSkewX()), Integer.valueOf(this.f5616a.getFlags()), this.f5616a.getTextLocale(), this.f5616a.getTypeface(), this.f5617b, Integer.valueOf(this.f5618c), Integer.valueOf(this.f5619d));
        }

        /* WARN: Removed duplicated region for block: B:14:0x00df  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                Method dump skipped, instructions count: 325
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: d0.c.a.toString():java.lang.String");
        }
    }

    public a a() {
        return this.f5614c;
    }

    public PrecomputedText b() {
        Spannable spannable = this.f5613a;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i8) {
        return this.f5613a.charAt(i8);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f5613a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f5613a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f5613a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i8, int i9, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f5615d.getSpans(i8, i9, cls) : (T[]) this.f5613a.getSpans(i8, i9, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f5613a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i8, int i9, Class cls) {
        return this.f5613a.nextSpanTransition(i8, i9, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f5615d.removeSpan(obj);
        } else {
            this.f5613a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i8, int i9, int i10) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f5615d.setSpan(obj, i8, i9, i10);
        } else {
            this.f5613a.setSpan(obj, i8, i9, i10);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i8, int i9) {
        return this.f5613a.subSequence(i8, i9);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f5613a.toString();
    }
}
