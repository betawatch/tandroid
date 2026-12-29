// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn5 b;

    public /* synthetic */ xm5(bn5 bn5Var, byte b) {
        this.a = b;
        this.b = bn5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn5 bn5Var = this.b;
        switch (b) {
            case 0:
                bn5Var.d = null;
                s45 s45Var = new s45(this, (byte) 22);
                bn5Var.e = s45Var;
                nm.i3(s45Var, bn5Var.w);
                break;
            default:
                bn5Var.setVisibility(4);
                bn5Var.c = null;
                bn5Var.d = null;
                break;
        }
    }
}
