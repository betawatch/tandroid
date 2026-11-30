// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public y5(i7b i7bVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = i7bVar;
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
                s12 s12Var = (s12) obj;
                if (animator.equals(s12Var.J2)) {
                    s12Var.J2 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((vi6) obj).L;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((i7b) obj).C1;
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
        k12 k12Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                qoa[] qoaVarArr = aVar.n;
                qoa qoaVar = qoaVarArr[1];
                if (qoaVar != null && qoaVar.getParent() != null) {
                    ((ViewGroup) qoaVarArr[1].getParent()).removeView(qoaVarArr[1]);
                }
                qoaVarArr[1] = null;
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
                ob0 ob0Var = (ob0) obj;
                ob0Var.H = null;
                boolean z2 = this.b;
                ob0Var.l0(false, z2 ? 1.0f : 0.0f);
                if (z) {
                    fb0 fb0Var = ob0Var.a;
                    fb0Var.x = -1.0f;
                    fb0Var.setExpanded(z2);
                    break;
                }
                break;
            case 3:
                boolean z3 = this.b;
                s12 s12Var = (s12) obj;
                if (animator.equals(s12Var.J2)) {
                    if (!z3) {
                        if (!s12Var.H1) {
                            s12Var.A2.setVisibility(4);
                        }
                        s12Var.E2.setVisibility(4);
                    } else if (s12Var.P2 && ((k12Var = s12Var.v2) == null || k12Var.M())) {
                        s12Var.u3.setVisibility(4);
                    }
                    if (z) {
                        s12Var.M1();
                        s12Var.L2.setVisibility(z3 ? 0 : 8);
                    }
                    s12Var.J2 = null;
                    break;
                }
                break;
            case 4:
                vi6 vi6Var = (vi6) obj;
                AnimatorSet[] animatorSetArr = vi6Var.L;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && vi6Var.N.getAlpha() != 1.0f) {
                    vi6Var.N.setAlpha(1.0f);
                    vi6Var.N.setScaleX(1.0f);
                    vi6Var.N.setScaleY(1.0f);
                    vi6Var.N.setVisibility(0);
                    break;
                }
                break;
            default:
                i7b i7bVar = (i7b) obj;
                AnimatorSet[] animatorSetArr2 = i7bVar.C1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        i7bVar.D1[z5 ? 1 : 0].setVisibility(4);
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
