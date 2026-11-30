// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch4 b;

    public /* synthetic */ wg4(ch4 ch4Var, byte b) {
        this.a = b;
        this.b = ch4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ch4 ch4Var = this.b;
        switch (b) {
            case 0:
                if (ch4Var.D0 == animator) {
                    ch4Var.D0 = null;
                    break;
                }
                break;
            default:
                ch4Var.W = ch4Var.e0;
                ch4Var.d0 = ch4Var.h0;
                ch4Var.a0 = ch4Var.f0;
                ch4Var.b0 = ch4Var.g0;
                ch4Var.e0 = -1;
                ch4Var.f0 = -1;
                ch4Var.g0 = -1;
                ch4Var.h0 = -1;
                break;
        }
    }
}
