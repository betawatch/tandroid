// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xmb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zmb c;

    public /* synthetic */ xmb(zmb zmbVar, boolean z, byte b) {
        this.a = b;
        this.c = zmbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zmb zmbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    zmbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    zmbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        zmb zmbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    zmbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    zmbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
