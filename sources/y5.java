// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public y5(u9b u9bVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = u9bVar;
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
                j22 j22Var = (j22) obj;
                if (animator.equals(j22Var.V1)) {
                    j22Var.V1 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((xk6) obj).L;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((u9b) obj).y1;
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
        x12 x12Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                era[] eraVarArr = aVar.n;
                era eraVar = eraVarArr[1];
                if (eraVar != null && eraVar.getParent() != null) {
                    ((ViewGroup) eraVarArr[1].getParent()).removeView(eraVarArr[1]);
                }
                eraVarArr[1] = null;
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
                yb0 yb0Var = (yb0) obj;
                yb0Var.H = null;
                boolean z2 = this.b;
                yb0Var.n0(false, z2 ? 1.0f : 0.0f);
                if (z) {
                    pb0 pb0Var = yb0Var.a;
                    pb0Var.x = -1.0f;
                    pb0Var.setExpanded(z2);
                    break;
                }
                break;
            case 3:
                boolean z3 = this.b;
                j22 j22Var = (j22) obj;
                if (animator.equals(j22Var.V1)) {
                    if (!z3) {
                        if (!j22Var.O0) {
                            j22Var.M1.setVisibility(4);
                        }
                        j22Var.Q1.setVisibility(4);
                    } else if (j22Var.b2 && ((x12Var = j22Var.H1) == null || x12Var.X())) {
                        j22Var.B2.setVisibility(4);
                    }
                    if (z) {
                        j22Var.w1();
                        j22Var.X1.setVisibility(z3 ? 0 : 8);
                    }
                    j22Var.V1 = null;
                    break;
                }
                break;
            case 4:
                xk6 xk6Var = (xk6) obj;
                AnimatorSet[] animatorSetArr = xk6Var.L;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && xk6Var.N.getAlpha() != 1.0f) {
                    xk6Var.N.setAlpha(1.0f);
                    xk6Var.N.setScaleX(1.0f);
                    xk6Var.N.setScaleY(1.0f);
                    xk6Var.N.setVisibility(0);
                    break;
                }
                break;
            default:
                u9b u9bVar = (u9b) obj;
                AnimatorSet[] animatorSetArr2 = u9bVar.y1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        u9bVar.z1[z5 ? 1 : 0].setVisibility(4);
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
