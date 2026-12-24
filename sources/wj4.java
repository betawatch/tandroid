// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck4 b;

    public /* synthetic */ wj4(ck4 ck4Var, byte b) {
        this.a = b;
        this.b = ck4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ck4 ck4Var = this.b;
        switch (b) {
            case 0:
                if (ck4Var.D0 == animator) {
                    ck4Var.D0 = null;
                    break;
                }
                break;
            default:
                ck4Var.W = ck4Var.e0;
                ck4Var.d0 = ck4Var.h0;
                ck4Var.a0 = ck4Var.f0;
                ck4Var.b0 = ck4Var.g0;
                ck4Var.e0 = -1;
                ck4Var.f0 = -1;
                ck4Var.g0 = -1;
                ck4Var.h0 = -1;
                break;
        }
    }
}
