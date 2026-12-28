// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zm3 c;

    public /* synthetic */ zl3(zm3 zm3Var, boolean z, byte b) {
        this.a = b;
        this.c = zm3Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                zm3 zm3Var = this.c;
                zm3Var.u3.e();
                if (zm3Var.B1 == animator) {
                    ym3[] ym3VarArr = zm3Var.i0;
                    if (this.b) {
                        ym3VarArr[0].a.i1();
                    } else {
                        vm3 vm3Var = ym3VarArr[0].a;
                        if (vm3Var.k1) {
                            vm3Var.k1 = false;
                            vm3Var.R0(false);
                        }
                    }
                    zm3Var.B1 = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        r7 r7Var;
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        zm3 zm3Var = this.c;
        switch (b) {
            case 0:
                zm3Var.u3.e();
                if (zm3Var.B1 == animator) {
                    zm3Var.c5(false, true);
                    if (z) {
                        zm3Var.i0[0].a.i1();
                        ql3 ql3Var = zm3Var.I0;
                        if (ql3Var != null) {
                            ql3Var.setVisibility(8);
                        }
                        zm3Var.w3 = true;
                        Activity parentActivity = zm3Var.getParentActivity();
                        i = ((e) zm3Var).classGuid;
                        nm.a3(parentActivity, i);
                        zm3Var.n0.setVisibility(8);
                        tl3 tl3Var = zm3Var.K3;
                        if (tl3Var != null) {
                            tl3Var.setVisibility(8);
                        }
                    } else {
                        zm3Var.x3 = false;
                        hm3 hm3Var = zm3Var.G0;
                        if (hm3Var != null) {
                            hm3Var.setVisibility(8);
                        }
                        mm3 mm3Var = zm3Var.b0;
                        if (mm3Var != null) {
                            mm3Var.d();
                        }
                        hm3 hm3Var2 = zm3Var.G0;
                        if (hm3Var2 != null) {
                            hm3Var2.G0.clear();
                            hm3Var2.L();
                        }
                        vm3 vm3Var = zm3Var.i0[0].a;
                        if (vm3Var.k1) {
                            vm3Var.k1 = false;
                            vm3Var.R0(false);
                        }
                        zm3Var.w3 = false;
                        tl3 tl3Var2 = zm3Var.K3;
                        if (tl3Var2 != null) {
                            tl3Var2.setVisibility(0);
                        }
                    }
                    View view = zm3Var.fragmentView;
                    if (view != null) {
                        view.requestLayout();
                    }
                    zm3Var.f5(z ? 1.0f : 0.0f);
                    zm3Var.i0[0].a.setVerticalScrollBarEnabled(true);
                    hm3 hm3Var3 = zm3Var.G0;
                    if (hm3Var3 != null) {
                        hm3Var3.setBackground(null);
                    }
                    zm3Var.B1 = null;
                    break;
                }
                break;
            case 1:
                zm3Var.Y3 = null;
                if (!z && (r7Var = zm3Var.q0) != null) {
                    r7Var.setVisibility(8);
                    break;
                }
                break;
            default:
                zm3Var.M = null;
                zm3Var.O = z;
                if (!z && !zm3Var.P) {
                    zm3Var.I0.setVisibility(8);
                }
                if (z) {
                    zm3Var.D3 = -nm.M(81.0f);
                    zm3Var.e5(-zm3Var.y3());
                } else {
                    zm3Var.e5(0.0f);
                    zm3Var.D3 = nm.M(81.0f);
                }
                while (true) {
                    ym3[] ym3VarArr = zm3Var.i0;
                    if (i2 >= ym3VarArr.length) {
                        View view2 = zm3Var.fragmentView;
                        if (view2 != null) {
                            view2.requestLayout();
                            break;
                        }
                    } else {
                        ym3 ym3Var = ym3VarArr[i2];
                        if (ym3Var != null) {
                            ym3Var.a.requestLayout();
                        }
                        i2++;
                    }
                }
                break;
        }
    }
}
