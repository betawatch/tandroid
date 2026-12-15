// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zz9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f0a b;

    public /* synthetic */ zz9(f0a f0aVar, byte b) {
        this.a = b;
        this.b = f0aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f0a f0aVar = this.b;
        switch (b) {
            case 0:
                f0aVar.Y = null;
                break;
            case 1:
                f0aVar.V = null;
                break;
            default:
                f0aVar.p0 = null;
                break;
        }
    }
}
