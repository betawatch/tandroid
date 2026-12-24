// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class x0d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z0d b;

    public /* synthetic */ x0d(z0d z0dVar, byte b) {
        this.a = b;
        this.b = z0dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                z0dVar.r = 0;
                z0dVar.invalidate();
                break;
            default:
                z0dVar.s = 0;
                z0dVar.invalidate();
                break;
        }
    }
}
