// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ywc extends AnimatorListenerAdapter {
    public final /* synthetic */ zwc a;

    public ywc(zwc zwcVar) {
        this.a = zwcVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        zwc zwcVar = this.a;
        zwcVar.e = zwcVar.c;
        zwcVar.f = zwcVar.d;
        SecureRandom secureRandom = Utilities.b;
        zwcVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        zwcVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = zwcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
