// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public x5(tcb tcbVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = tcbVar;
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
                v22 v22Var = (v22) obj;
                if (animator.equals(v22Var.Y1)) {
                    v22Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((po6) obj).O;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((tcb) obj).B1;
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
        j22 j22Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                hua[] huaVarArr = aVar.n;
                hua huaVar = huaVarArr[1];
                if (huaVar != null && huaVar.getParent() != null) {
                    ((ViewGroup) huaVarArr[1].getParent()).removeView(huaVarArr[1]);
                }
                huaVarArr[1] = null;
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
                qd0 qd0Var = (qd0) obj;
                qd0Var.K = null;
                boolean z2 = this.b;
                qd0Var.x0(false, z2 ? 1.0f : 0.0f);
                if (z) {
                    hd0 hd0Var = qd0Var.a;
                    hd0Var.x = -1.0f;
                    hd0Var.setExpanded(z2);
                    break;
                }
                break;
            case 3:
                boolean z3 = this.b;
                v22 v22Var = (v22) obj;
                if (animator.equals(v22Var.Y1)) {
                    if (!z3) {
                        if (!v22Var.R0) {
                            v22Var.P1.setVisibility(4);
                        }
                        v22Var.T1.setVisibility(4);
                    } else if (v22Var.e2 && ((j22Var = v22Var.K1) == null || j22Var.X())) {
                        v22Var.E2.setVisibility(4);
                    }
                    if (z) {
                        v22Var.w1();
                        v22Var.a2.setVisibility(z3 ? 0 : 8);
                    }
                    v22Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                po6 po6Var = (po6) obj;
                AnimatorSet[] animatorSetArr = po6Var.O;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && po6Var.Q.getAlpha() != 1.0f) {
                    po6Var.Q.setAlpha(1.0f);
                    po6Var.Q.setScaleX(1.0f);
                    po6Var.Q.setScaleY(1.0f);
                    po6Var.Q.setVisibility(0);
                    break;
                }
                break;
            default:
                tcb tcbVar = (tcb) obj;
                AnimatorSet[] animatorSetArr2 = tcbVar.B1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        tcbVar.C1[z5 ? 1 : 0].setVisibility(4);
                    }
                    animatorSetArr2[z5 ? 1 : 0] = null;
                    break;
                }
                break;
        }
    }

    public x5(ActionBarLayout actionBarLayout, boolean z) {
        this.a = (byte) 1;
        this.d = actionBarLayout;
        this.c = z;
    }

    public /* synthetic */ x5(Object obj, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = z2;
    }
}
