// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wy extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ wy(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b32Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b32Var.y = null;
                    b32Var.E = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = b32Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    b32Var.y = null;
                    b32Var.E = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        jxa jxaVar;
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b32Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b32Var.y = null;
                    b32Var.E = (byte) 0;
                    ul.e3(new c1(this, (byte) 28));
                }
                yt7.e().k(yt7.m1, 512);
                break;
            case 1:
                if (b32Var.A3 == animator) {
                    b32Var.A3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = b32Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (jxaVar = b32Var.R3) != null && !jxaVar.f) {
                    to1 to1Var = b32Var.T3;
                    b32Var.T3 = null;
                    if (to1Var != null) {
                        to1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
