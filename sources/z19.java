// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z19 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a29 b;

    public /* synthetic */ z19(a29 a29Var, byte b) {
        this.a = b;
        this.b = a29Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        a29 a29Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = a29Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    a29Var.s = null;
                    a29Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = a29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a29Var.s = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a29 a29Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = a29Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    a29Var.h = null;
                }
                ws7.e().k(ws7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = a29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a29Var.s = null;
                    if (a29Var.x) {
                        a29Var.setLayerType(0, null);
                    }
                }
                ws7.e().k(ws7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = a29Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    a29Var.s = null;
                    pm.h3(new nv8(this, (byte) 10));
                }
                ws7.e().k(ws7.m1, 512);
                break;
        }
    }
}
