// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xs1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public xs1(xe2 xe2Var, qo9 qo9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = xe2Var;
        this.c = qo9Var;
        this.b = i;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                if (this.b != 0) {
                    ((View) this.d).setTranslationY(0.0f);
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
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                qx1 qx1Var = (qx1) obj;
                qx1Var.l6 = true;
                ((e) qx1Var).fragmentBeginToShow = true;
                qx1Var.Ea = null;
                an.i3(new sq1(this, (byte) 5), 32L);
                super.onAnimationEnd(animator);
                qx1Var.q1.invalidate();
                qx1Var.q1.setSkipBackgroundDrawing(false);
                qx1Var.Ba = false;
                qx1 qx1Var2 = (qx1) obj2;
                qx1Var2.Da = 0.0f;
                qx1Var2.fragmentView.invalidate();
                qx1Var2.E0.invalidate();
                qx1Var2.Ca = null;
                qx1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                qx1Var.t1.setTranslationY(0.0f);
                qx1Var2.t1.setTranslationY(0.0f);
                qx1Var2.t1.getAvatarImageView().setTranslationY(0.0f);
                qx1Var.t1.getAvatarImageView().setScaleX(1.0f);
                qx1Var.t1.getAvatarImageView().setScaleY(1.0f);
                qx1Var.t1.getAvatarImageView().setAlpha(1.0f);
                qx1Var2.t1.getAvatarImageView().setScaleX(1.0f);
                qx1Var2.t1.getAvatarImageView().setScaleY(1.0f);
                qx1Var2.t1.getAvatarImageView().setAlpha(1.0f);
                u22 u22Var = qx1Var2.f1;
                if (u22Var != null) {
                    u22Var.setAlpha(1.0f);
                    break;
                }
                break;
            case 1:
                animator.removeAllListeners();
                xe2 xe2Var = (xe2) obj3;
                qo9 qo9Var = (qo9) obj2;
                xe2Var.X(qo9Var.a);
                View view = qo9Var.a;
                if (view instanceof vf2) {
                    vf2 vf2Var = (vf2) view;
                    if (vf2Var.Nb) {
                        vf2Var.Nb = false;
                        vf2Var.setVisibility(0);
                    }
                    ch7 currentMessagesGroup = vf2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        bh7 bh7Var = currentMessagesGroup.m;
                        bh7Var.n = 1.0f;
                        bh7Var.h = 0.0f;
                        bh7Var.f = 0.0f;
                        bh7Var.g = 0.0f;
                        bh7Var.e = 0.0f;
                        bh7Var.j = false;
                    }
                }
                if (xe2Var.z.remove(qo9Var)) {
                    xe2Var.v(qo9Var);
                    xe2Var.G();
                    break;
                }
                break;
            case 2:
                s65 s65Var = (s65) obj3;
                s65Var.g0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                s65Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                s65Var.h.scrollTo(0, this.b);
                s65Var.H.set(s65Var.i0);
                s65Var.requestLayout();
                s65Var.invalidate();
                break;
            case 3:
                pb6 pb6Var = (pb6) obj3;
                pb6Var.K0 = pb6Var.L0;
                pb6Var.L0 = -1;
                pb6Var.J0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == pb6Var.N0) {
                    pb6Var.N0 = null;
                    break;
                }
                break;
            default:
                sc8 sc8Var = (sc8) obj3;
                sc8Var.C0 = sc8Var.D0;
                sc8Var.D0 = -1;
                sc8Var.A0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == sc8Var.F0) {
                    sc8Var.F0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                super.onAnimationStart(animator);
                i = ((e) ((qx1) obj3)).currentAccount;
                this.b = q28.f(i).p(null, this.b, true);
                break;
            case 1:
                break;
            case 2:
            default:
                super.onAnimationStart(animator);
                break;
            case 3:
                pb6 pb6Var = (pb6) obj2;
                vc8 vc8Var = pb6Var.P0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b != 2) {
                    o31 currentBrush = pb6Var.A0.getCurrentBrush();
                    if (!(currentBrush instanceof i31) && !(currentBrush instanceof k31)) {
                        vc8Var.b(0.05f, 1.0f);
                        break;
                    } else {
                        vc8Var.b(0.4f, 1.75f);
                        break;
                    }
                } else {
                    pb6Var.setTextWeightRange(pb6Var.w0);
                    break;
                }
                break;
            case 4:
                sc8 sc8Var = (sc8) obj2;
                vc8 vc8Var2 = sc8Var.H0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b != 2) {
                    o31 currentBrush2 = sc8Var.s0.getCurrentBrush();
                    if (!(currentBrush2 instanceof i31) && !(currentBrush2 instanceof k31)) {
                        vc8Var2.b(0.05f, 1.0f);
                        break;
                    } else {
                        vc8Var2.b(0.4f, 1.75f);
                        break;
                    }
                } else {
                    sc8Var.setTextWeightRange(sc8Var.n0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xs1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public xs1(qx1 qx1Var, qx1 qx1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = qx1Var;
        this.c = qx1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
