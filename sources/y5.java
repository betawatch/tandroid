// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public y5(cnb cnbVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = cnbVar;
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
                s42 s42Var = (s42) obj;
                if (animator.equals(s42Var.Y1)) {
                    s42Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((vu6) obj).O;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((cnb) obj).B1;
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
        g42 g42Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                j4b[] j4bVarArr = aVar.n;
                j4b j4bVar = j4bVarArr[1];
                if (j4bVar != null && j4bVar.getParent() != null) {
                    ((ViewGroup) j4bVarArr[1].getParent()).removeView(j4bVarArr[1]);
                }
                j4bVarArr[1] = null;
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
                s42 s42Var = (s42) obj;
                if (animator.equals(s42Var.Y1)) {
                    if (!z3) {
                        if (!s42Var.R0) {
                            s42Var.P1.setVisibility(4);
                        }
                        s42Var.T1.setVisibility(4);
                    } else if (s42Var.e2 && ((g42Var = s42Var.K1) == null || g42Var.X())) {
                        s42Var.E2.setVisibility(4);
                    }
                    if (z) {
                        s42Var.w1();
                        s42Var.a2.setVisibility(z3 ? 0 : 8);
                    }
                    s42Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                vu6 vu6Var = (vu6) obj;
                AnimatorSet[] animatorSetArr = vu6Var.O;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && vu6Var.Q.getAlpha() != 1.0f) {
                    vu6Var.Q.setAlpha(1.0f);
                    vu6Var.Q.setScaleX(1.0f);
                    vu6Var.Q.setScaleY(1.0f);
                    vu6Var.Q.setVisibility(0);
                    break;
                }
                break;
            default:
                cnb cnbVar = (cnb) obj;
                AnimatorSet[] animatorSetArr2 = cnbVar.B1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        cnbVar.C1[z5 ? 1 : 0].setVisibility(4);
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
