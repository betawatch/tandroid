// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vva extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z58 b;
    public final /* synthetic */ sxa c;

    /* JADX WARN: Multi-variable type inference failed */
    public vva(sxa sxaVar, int i, z58 z58Var) {
        this.c = sxaVar;
        this.a = i;
        this.b = z58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        sxa sxaVar = this.c;
        sxaVar.P1();
        bwa bwaVar = sxaVar.b2;
        byte b = this.a;
        bwaVar.setVisibility(b == 0 ? 0 : 8);
        sxaVar.n2.setVisibility(b == 1 ? 0 : 8);
        sxaVar.w2.setVisibility(b == 2 ? 0 : 8);
        sxaVar.y2.setVisibility(b == 3 ? 0 : 8);
        sxaVar.C2();
        sxaVar.X2 = null;
        z58 z58Var = this.b;
        if (z58Var != null) {
            z58Var.run();
        }
    }
}
