// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x34 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ u54 c;

    public /* synthetic */ x34(u54 u54Var, boolean z, byte b) {
        this.a = b;
        this.c = u54Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u54 u54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    u54Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    u54Var.H.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
