// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public z5(i2b i2bVar, int i, boolean z) {
        this.a = (byte) 5;
        this.d = i2bVar;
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
                f12 f12Var = (f12) obj;
                if (animator.equals(f12Var.Y1)) {
                    f12Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr = ((pj6) obj).O;
                int i = !this.b ? 1 : 0;
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[i] = null;
                    break;
                }
                break;
            case 5:
                AnimatorSet[] animatorSetArr2 = ((i2b) obj).B1;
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
        t02 t02Var;
        byte b = this.a;
        boolean z = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                nka[] nkaVarArr = aVar.n;
                nka nkaVar = nkaVarArr[1];
                if (nkaVar != null && nkaVar.getParent() != null) {
                    ((ViewGroup) nkaVarArr[1].getParent()).removeView(nkaVarArr[1]);
                }
                nkaVarArr[1] = null;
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
                kd0 kd0Var = (kd0) obj;
                kd0Var.K = null;
                boolean z2 = this.b;
                kd0Var.x0(false, z2 ? 1.0f : 0.0f);
                if (z) {
                    bd0 bd0Var = kd0Var.a;
                    bd0Var.x = -1.0f;
                    bd0Var.setExpanded(z2);
                    break;
                }
                break;
            case 3:
                boolean z3 = this.b;
                f12 f12Var = (f12) obj;
                if (animator.equals(f12Var.Y1)) {
                    if (!z3) {
                        if (!f12Var.R0) {
                            f12Var.P1.setVisibility(4);
                        }
                        f12Var.T1.setVisibility(4);
                    } else if (f12Var.e2 && ((t02Var = f12Var.K1) == null || t02Var.X())) {
                        f12Var.E2.setVisibility(4);
                    }
                    if (z) {
                        f12Var.w1();
                        f12Var.a2.setVisibility(z3 ? 0 : 8);
                    }
                    f12Var.Y1 = null;
                    break;
                }
                break;
            case 4:
                pj6 pj6Var = (pj6) obj;
                AnimatorSet[] animatorSetArr = pj6Var.O;
                boolean z4 = this.b;
                AnimatorSet animatorSet = animatorSetArr[!z4 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator) && !z && z4 && pj6Var.Q.getAlpha() != 1.0f) {
                    pj6Var.Q.setAlpha(1.0f);
                    pj6Var.Q.setScaleX(1.0f);
                    pj6Var.Q.setScaleY(1.0f);
                    pj6Var.Q.setVisibility(0);
                    break;
                }
                break;
            default:
                i2b i2bVar = (i2b) obj;
                AnimatorSet[] animatorSetArr2 = i2bVar.B1;
                boolean z5 = this.b;
                AnimatorSet animatorSet2 = animatorSetArr2[z5 ? 1 : 0];
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        i2bVar.C1[z5 ? 1 : 0].setVisibility(4);
                    }
                    animatorSetArr2[z5 ? 1 : 0] = null;
                    break;
                }
                break;
        }
    }

    public z5(ActionBarLayout actionBarLayout, boolean z) {
        this.a = (byte) 1;
        this.d = actionBarLayout;
        this.c = z;
    }

    public /* synthetic */ z5(Object obj, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = z2;
    }
}
