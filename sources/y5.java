// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public y5(lmb lmbVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = lmbVar;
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
                actionBarLayout.n1 = false;
                actionBarLayout.s.setAlpha(1.0f);
                actionBarLayout.N(true);
                actionBarLayout.r1 = null;
                break;
            case 2:
            default:
                super.onAnimationCancel(animator);
                break;
            case 3:
                d42 d42Var = (d42) obj;
                if (animator.equals(d42Var.Y1)) {
                    d42Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((ut6) obj).O;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((lmb) obj).B1;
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
        r32 r32Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                t3b[] t3bVarArr = aVar.n;
                t3b t3bVar = t3bVarArr[1];
                if (t3bVar != null && t3bVar.getParent() != null) {
                    ((ViewGroup) t3bVarArr[1].getParent()).removeView(t3bVarArr[1]);
                }
                t3bVarArr[1] = null;
                aVar.B0 = false;
                if (this.b && z) {
                    aVar.r.setVisibility(8);
                }
                aVar.requestLayout();
                break;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                if (!this.b) {
                    actionBarLayout.n1 = false;
                    actionBarLayout.s.setAlpha(1.0f);
                    actionBarLayout.N(z);
                    actionBarLayout.r1 = null;
                    break;
                }
                break;
            case 2:
                id0 id0Var = (id0) obj;
                id0Var.K = null;
                boolean z2 = this.b;
                id0Var.w0(false, z2 ? 1.0f : 0.0f);
                if (z) {
                    zc0 zc0Var = id0Var.a;
                    zc0Var.x = -1.0f;
                    zc0Var.setExpanded(z2);
                    break;
                }
                break;
            case 3:
                boolean z3 = this.b;
                d42 d42Var = (d42) obj;
                if (animator.equals(d42Var.Y1)) {
                    if (!z3) {
                        if (!d42Var.R0) {
                            d42Var.P1.setVisibility(4);
                        }
                        d42Var.T1.setVisibility(4);
                    } else if (d42Var.e2 && ((r32Var = d42Var.K1) == null || r32Var.X())) {
                        d42Var.E2.setVisibility(4);
                    }
                    if (z) {
                        d42Var.w1();
                        d42Var.a2.setVisibility(z3 ? 0 : 8);
                    }
                    d42Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                ut6 ut6Var = (ut6) obj;
                AnimatorSet[] animatorSetArr = ut6Var.O;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && ut6Var.Q.getAlpha() != 1.0f) {
                    ut6Var.Q.setAlpha(1.0f);
                    ut6Var.Q.setScaleX(1.0f);
                    ut6Var.Q.setScaleY(1.0f);
                    ut6Var.Q.setVisibility(0);
                    break;
                }
                break;
            default:
                lmb lmbVar = (lmb) obj;
                AnimatorSet[] animatorSetArr2 = lmbVar.B1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        lmbVar.C1[z5 ? 1 : 0].setVisibility(4);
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
