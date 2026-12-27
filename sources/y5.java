// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public y5(bob bobVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = bobVar;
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
                actionBarLayout.O(true);
                actionBarLayout.r1 = null;
                break;
            case 2:
            default:
                super.onAnimationCancel(animator);
                break;
            case 3:
                t42 t42Var = (t42) obj;
                if (animator.equals(t42Var.Y1)) {
                    t42Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((xu6) obj).O;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((bob) obj).B1;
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
        h42 h42Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                i5b[] i5bVarArr = aVar.n;
                i5b i5bVar = i5bVarArr[1];
                if (i5bVar != null && i5bVar.getParent() != null) {
                    ((ViewGroup) i5bVarArr[1].getParent()).removeView(i5bVarArr[1]);
                }
                i5bVarArr[1] = null;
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
                    actionBarLayout.O(z);
                    actionBarLayout.r1 = null;
                    break;
                }
                break;
            case 2:
                ge0 ge0Var = (ge0) obj;
                ge0Var.K = null;
                boolean z2 = this.b;
                ge0Var.x0(false, z2 ? 1.0f : 0.0f);
                if (z) {
                    xd0 xd0Var = ge0Var.a;
                    xd0Var.x = -1.0f;
                    xd0Var.setExpanded(z2);
                    break;
                }
                break;
            case 3:
                boolean z3 = this.b;
                t42 t42Var = (t42) obj;
                if (animator.equals(t42Var.Y1)) {
                    if (!z3) {
                        if (!t42Var.R0) {
                            t42Var.P1.setVisibility(4);
                        }
                        t42Var.T1.setVisibility(4);
                    } else if (t42Var.e2 && ((h42Var = t42Var.K1) == null || h42Var.X())) {
                        t42Var.E2.setVisibility(4);
                    }
                    if (z) {
                        t42Var.w1();
                        t42Var.a2.setVisibility(z3 ? 0 : 8);
                    }
                    t42Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                xu6 xu6Var = (xu6) obj;
                AnimatorSet[] animatorSetArr = xu6Var.O;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && xu6Var.Q.getAlpha() != 1.0f) {
                    xu6Var.Q.setAlpha(1.0f);
                    xu6Var.Q.setScaleX(1.0f);
                    xu6Var.Q.setScaleY(1.0f);
                    xu6Var.Q.setVisibility(0);
                    break;
                }
                break;
            default:
                bob bobVar = (bob) obj;
                AnimatorSet[] animatorSetArr2 = bobVar.B1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        bobVar.C1[z5 ? 1 : 0].setVisibility(4);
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
