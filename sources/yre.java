// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yre extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zre b;

    public /* synthetic */ yre(zre zreVar, byte b) {
        this.a = b;
        this.b = zreVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zre zreVar = this.b;
        switch (b) {
            case 0:
                zreVar.b.s.setVisibility(8);
                break;
            default:
                zreVar.b.a.setVisibility(8);
                break;
        }
    }
}
