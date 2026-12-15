// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x9a b;

    public /* synthetic */ v9a(x9a x9aVar, byte b) {
        this.a = b;
        this.b = x9aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x9a x9aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                x9aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                x9aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                x9aVar.O = 0.0f;
                x9aVar.J = null;
                x9aVar.N = false;
                x9aVar.d(true, false);
                break;
        }
    }
}
