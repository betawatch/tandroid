// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vyc extends AnimatorListenerAdapter {
    public final /* synthetic */ wyc a;

    public vyc(wyc wycVar) {
        this.a = wycVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        wyc wycVar = this.a;
        wycVar.e = wycVar.c;
        wycVar.f = wycVar.d;
        SecureRandom secureRandom = Utilities.b;
        wycVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        wycVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = wycVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
