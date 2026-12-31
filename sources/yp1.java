// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yp1 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wu1 d;

    public yp1(wu1 wu1Var, boolean z, boolean z2, boolean z3) {
        this.d = wu1Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wu1 wu1Var = this.d;
        wu1Var.f3 = null;
        wu1Var.c3.setVisibility(this.a ? 0 : 4);
        wu1Var.e3.setVisibility(this.b ? 0 : 4);
        wu1Var.d3.setVisibility(this.c ? 0 : 4);
    }
}
