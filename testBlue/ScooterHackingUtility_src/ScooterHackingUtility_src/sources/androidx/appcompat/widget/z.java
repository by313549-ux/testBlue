package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import e0.h;

/* loaded from: classes.dex */
final class z {

    /* renamed from: a  reason: collision with root package name */
    private TextView f1207a;

    /* renamed from: b  reason: collision with root package name */
    private TextClassifier f1208b;

    /* INFO: Access modifiers changed from: package-private */
    public z(TextView textView) {
        this.f1207a = (TextView) h.g(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1208b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f1207a.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    public void b(TextClassifier textClassifier) {
        this.f1208b = textClassifier;
    }
}
