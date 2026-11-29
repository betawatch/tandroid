// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public y5(p7b p7bVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = p7bVar;
        this.b = i;
        this.c = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 1:
                this.b = true;
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                actionBarLayout.k1 = false;
                actionBarLayout.s.setAlpha(1.0f);
                actionBarLayout.O(true);
                actionBarLayout.o1 = null;
                break;
            case 2:
            default:
                super.onAnimationCancel(animator);
                break;
            case 3:
                o22 o22Var = (o22) obj;
                if (animator.equals(o22Var.J2)) {
                    o22Var.J2 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((rj6) obj).L;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((p7b) obj).C1;
                boolean z = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    animatorSetArr2[z ? 1 : 0] = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g22 g22Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                yoa[] yoaVarArr = aVar.n;
                yoa yoaVar = yoaVarArr[1];
                if (yoaVar != null && yoaVar.getParent() != null) {
                    ((ViewGroup) yoaVarArr[1].getParent()).removeView(yoaVarArr[1]);
                }
                yoaVarArr[1] = null;
                aVar.y0 = false;
                if (this.b && z) {
                    aVar.r.setVisibility(8);
                }
                aVar.requestLayout();
                break;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                if (!this.b) {
                    actionBarLayout.k1 = false;
                    actionBarLayout.s.setAlpha(1.0f);
                    actionBarLayout.O(z);
                    actionBarLayout.o1 = null;
                    break;
                }
                break;
            case 2:
                oc0 oc0Var = (oc0) obj;
                oc0Var.H = null;
                boolean z2 = this.b;
                oc0Var.n0(false, z2 ? 1.0f : 0.0f);
                if (z) {
                    fc0 fc0Var = oc0Var.a;
                    fc0Var.x = -1.0f;
                    fc0Var.setExpanded(z2);
                    break;
                }
                break;
            case 3:
                boolean z3 = this.b;
                o22 o22Var = (o22) obj;
                if (animator.equals(o22Var.J2)) {
                    if (!z3) {
                        if (!o22Var.H1) {
                            o22Var.A2.setVisibility(4);
                        }
                        o22Var.E2.setVisibility(4);
                    } else if (o22Var.P2 && ((g22Var = o22Var.v2) == null || g22Var.M())) {
                        o22Var.u3.setVisibility(4);
                    }
                    if (z) {
                        o22Var.M1();
                        o22Var.L2.setVisibility(z3 ? 0 : 8);
                    }
                    o22Var.J2 = null;
                    break;
                }
                break;
            case 4:
                rj6 rj6Var = (rj6) obj;
                AnimatorSet[] animatorSetArr = rj6Var.L;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && rj6Var.N.getAlpha() != 1.0f) {
                    rj6Var.N.setAlpha(1.0f);
                    rj6Var.N.setScaleX(1.0f);
                    rj6Var.N.setScaleY(1.0f);
                    rj6Var.N.setVisibility(0);
                    break;
                }
                break;
            default:
                p7b p7bVar = (p7b) obj;
                AnimatorSet[] animatorSetArr2 = p7bVar.C1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        p7bVar.D1[z5 ? 1 : 0].setVisibility(4);
                    }
                    animatorSetArr2[z5 ? 1 : 0] = null;
                    break;
                }
                break;
        }
    }

    public y5(ActionBarLayout actionBarLayout, boolean z) {
        this.a = (byte) 1;
        this.d = actionBarLayout;
        this.c = z;
    }

    public /* synthetic */ y5(Object obj, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = z2;
    }
}
