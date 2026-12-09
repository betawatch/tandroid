// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x24 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ a54 c;

    public /* synthetic */ x24(a54 a54Var, boolean z, byte b) {
        this.a = b;
        this.c = a54Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a54 a54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a54Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    a54Var.E.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
