// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public y5(qeb qebVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = qebVar;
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
                actionBarLayout.N(true);
                actionBarLayout.o1 = null;
                break;
            case 2:
            default:
                super.onAnimationCancel(animator);
                break;
            case 3:
                b32 b32Var = (b32) obj;
                if (animator.equals(b32Var.V1)) {
                    b32Var.V1 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((lo6) obj).L;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((qeb) obj).y1;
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
        p22 p22Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                wva[] wvaVarArr = aVar.n;
                wva wvaVar = wvaVarArr[1];
                if (wvaVar != null && wvaVar.getParent() != null) {
                    ((ViewGroup) wvaVarArr[1].getParent()).removeView(wvaVarArr[1]);
                }
                wvaVarArr[1] = null;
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
                    actionBarLayout.N(z);
                    actionBarLayout.o1 = null;
                    break;
                }
                break;
            case 2:
                xc0 xc0Var = (xc0) obj;
                xc0Var.H = null;
                boolean z2 = this.b;
                xc0Var.q0(false, z2 ? 1.0f : 0.0f);
                if (z) {
                    oc0 oc0Var = xc0Var.a;
                    oc0Var.x = -1.0f;
                    oc0Var.setExpanded(z2);
                    break;
                }
                break;
            case 3:
                boolean z3 = this.b;
                b32 b32Var = (b32) obj;
                if (animator.equals(b32Var.V1)) {
                    if (!z3) {
                        if (!b32Var.O0) {
                            b32Var.M1.setVisibility(4);
                        }
                        b32Var.Q1.setVisibility(4);
                    } else if (b32Var.b2 && ((p22Var = b32Var.H1) == null || p22Var.Y())) {
                        b32Var.B2.setVisibility(4);
                    }
                    if (z) {
                        b32Var.w1();
                        b32Var.X1.setVisibility(z3 ? 0 : 8);
                    }
                    b32Var.V1 = null;
                    break;
                }
                break;
            case 4:
                lo6 lo6Var = (lo6) obj;
                AnimatorSet[] animatorSetArr = lo6Var.L;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && lo6Var.N.getAlpha() != 1.0f) {
                    lo6Var.N.setAlpha(1.0f);
                    lo6Var.N.setScaleX(1.0f);
                    lo6Var.N.setScaleY(1.0f);
                    lo6Var.N.setVisibility(0);
                    break;
                }
                break;
            default:
                qeb qebVar = (qeb) obj;
                AnimatorSet[] animatorSetArr2 = qebVar.y1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        qebVar.z1[z5 ? 1 : 0].setVisibility(4);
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
