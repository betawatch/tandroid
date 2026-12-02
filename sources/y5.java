// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public y5(nab nabVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = nabVar;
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
                w22 w22Var = (w22) obj;
                if (animator.equals(w22Var.V1)) {
                    w22Var.V1 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((sl6) obj).L;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((nab) obj).y1;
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
        k22 k22Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                ura[] uraVarArr = aVar.n;
                ura uraVar = uraVarArr[1];
                if (uraVar != null && uraVar.getParent() != null) {
                    ((ViewGroup) uraVarArr[1].getParent()).removeView(uraVarArr[1]);
                }
                uraVarArr[1] = null;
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
                lc0 lc0Var = (lc0) obj;
                lc0Var.H = null;
                boolean z2 = this.b;
                lc0Var.n0(false, z2 ? 1.0f : 0.0f);
                if (z) {
                    cc0 cc0Var = lc0Var.a;
                    cc0Var.x = -1.0f;
                    cc0Var.setExpanded(z2);
                    break;
                }
                break;
            case 3:
                boolean z3 = this.b;
                w22 w22Var = (w22) obj;
                if (animator.equals(w22Var.V1)) {
                    if (!z3) {
                        if (!w22Var.O0) {
                            w22Var.M1.setVisibility(4);
                        }
                        w22Var.Q1.setVisibility(4);
                    } else if (w22Var.b2 && ((k22Var = w22Var.H1) == null || k22Var.X())) {
                        w22Var.B2.setVisibility(4);
                    }
                    if (z) {
                        w22Var.w1();
                        w22Var.X1.setVisibility(z3 ? 0 : 8);
                    }
                    w22Var.V1 = null;
                    break;
                }
                break;
            case 4:
                sl6 sl6Var = (sl6) obj;
                AnimatorSet[] animatorSetArr = sl6Var.L;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && sl6Var.N.getAlpha() != 1.0f) {
                    sl6Var.N.setAlpha(1.0f);
                    sl6Var.N.setScaleX(1.0f);
                    sl6Var.N.setScaleY(1.0f);
                    sl6Var.N.setVisibility(0);
                    break;
                }
                break;
            default:
                nab nabVar = (nab) obj;
                AnimatorSet[] animatorSetArr2 = nabVar.y1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        nabVar.z1[z5 ? 1 : 0].setVisibility(4);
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
