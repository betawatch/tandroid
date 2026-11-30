// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x04 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ a34 c;

    public /* synthetic */ x04(a34 a34Var, boolean z, byte b) {
        this.a = b;
        this.c = a34Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a34 a34Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a34Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    a34Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
