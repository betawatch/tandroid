// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xue extends AnimatorListenerAdapter {
    public final /* synthetic */ yue a;

    public xue(yue yueVar) {
        this.a = yueVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        yue yueVar = this.a;
        yueVar.e = yueVar.c;
        yueVar.f = yueVar.d;
        SecureRandom secureRandom = Utilities.b;
        yueVar.c = an.M(12.0f) + secureRandom.nextInt(an.M(16.0f));
        yueVar.d = an.M(12.0f) + secureRandom.nextInt(an.M(16.0f));
        ValueAnimator valueAnimator = yueVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
