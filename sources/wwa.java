// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wwa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x68 b;
    public final /* synthetic */ sya c;

    /* JADX WARN: Multi-variable type inference failed */
    public wwa(sya syaVar, int i, x68 x68Var) {
        this.c = syaVar;
        this.a = i;
        this.b = x68Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        sya syaVar = this.c;
        syaVar.P1();
        cxa cxaVar = syaVar.b2;
        byte b = this.a;
        cxaVar.setVisibility(b == 0 ? 0 : 8);
        syaVar.n2.setVisibility(b == 1 ? 0 : 8);
        syaVar.w2.setVisibility(b == 2 ? 0 : 8);
        syaVar.y2.setVisibility(b == 3 ? 0 : 8);
        syaVar.C2();
        syaVar.X2 = null;
        x68 x68Var = this.b;
        if (x68Var != null) {
            x68Var.run();
        }
    }
}
