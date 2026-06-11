package v0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Build;
import java.util.ArrayList;

/* loaded from: classes.dex */
class a {

    /* renamed from: v0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    interface AbstractC0151a {
        void onAnimationPause(Animator animator);

        void onAnimationResume(Animator animator);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void a(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        if (Build.VERSION.SDK_INT >= 19) {
            animator.addPauseListener(animatorListenerAdapter);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void b(Animator animator) {
        if (Build.VERSION.SDK_INT >= 19) {
            animator.pause();
            return;
        }
        ArrayList<Animator.AnimatorListener> listeners = animator.getListeners();
        if (listeners != null) {
            int size = listeners.size();
            for (int i8 = 0; i8 < size; i8++) {
                Animator.AnimatorListener animatorListener = listeners.get(i8);
                if (animatorListener instanceof AbstractC0151a) {
                    ((AbstractC0151a) animatorListener).onAnimationPause(animator);
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void c(Animator animator) {
        if (Build.VERSION.SDK_INT >= 19) {
            animator.resume();
            return;
        }
        ArrayList<Animator.AnimatorListener> listeners = animator.getListeners();
        if (listeners != null) {
            int size = listeners.size();
            for (int i8 = 0; i8 < size; i8++) {
                Animator.AnimatorListener animatorListener = listeners.get(i8);
                if (animatorListener instanceof AbstractC0151a) {
                    ((AbstractC0151a) animatorListener).onAnimationResume(animator);
                }
            }
        }
    }
}
