// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zr1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ qx1 d;

    public zr1(qx1 qx1Var, boolean z, boolean z2, boolean z3) {
        this.d = qx1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        qx1 qx1Var = this.d;
        qx1Var.f3 = null;
        qx1Var.c3.setVisibility(this.a ? 0 : 4);
        qx1Var.e3.setVisibility(this.b ? 0 : 4);
        qx1Var.d3.setVisibility(this.c ? 0 : 4);
    }
}
