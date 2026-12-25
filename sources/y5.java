// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public y5(jnb jnbVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = jnbVar;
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
                y42 y42Var = (y42) obj;
                if (animator.equals(y42Var.Y1)) {
                    y42Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((bv6) obj).O;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((jnb) obj).B1;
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
        m42 m42Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                q4b[] q4bVarArr = aVar.n;
                q4b q4bVar = q4bVarArr[1];
                if (q4bVar != null && q4bVar.getParent() != null) {
                    ((ViewGroup) q4bVarArr[1].getParent()).removeView(q4bVarArr[1]);
                }
                q4bVarArr[1] = null;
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
                ie0 ie0Var = (ie0) obj;
                ie0Var.K = null;
                boolean z2 = this.b;
                ie0Var.x0(false, z2 ? 1.0f : 0.0f);
                if (z) {
                    zd0 zd0Var = ie0Var.a;
                    zd0Var.x = -1.0f;
                    zd0Var.setExpanded(z2);
                    break;
                }
                break;
            case 3:
                boolean z3 = this.b;
                y42 y42Var = (y42) obj;
                if (animator.equals(y42Var.Y1)) {
                    if (!z3) {
                        if (!y42Var.R0) {
                            y42Var.P1.setVisibility(4);
                        }
                        y42Var.T1.setVisibility(4);
                    } else if (y42Var.e2 && ((m42Var = y42Var.K1) == null || m42Var.X())) {
                        y42Var.E2.setVisibility(4);
                    }
                    if (z) {
                        y42Var.w1();
                        y42Var.a2.setVisibility(z3 ? 0 : 8);
                    }
                    y42Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                bv6 bv6Var = (bv6) obj;
                AnimatorSet[] animatorSetArr = bv6Var.O;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && bv6Var.Q.getAlpha() != 1.0f) {
                    bv6Var.Q.setAlpha(1.0f);
                    bv6Var.Q.setScaleX(1.0f);
                    bv6Var.Q.setScaleY(1.0f);
                    bv6Var.Q.setVisibility(0);
                    break;
                }
                break;
            default:
                jnb jnbVar = (jnb) obj;
                AnimatorSet[] animatorSetArr2 = jnbVar.B1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jnbVar.C1[z5 ? 1 : 0].setVisibility(4);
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
