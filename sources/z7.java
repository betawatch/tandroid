// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.p;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z7(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                AnimatorSet[] animatorSetArr = ((qd) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 5:
                ql0 ql0Var = (ql0) obj;
                AnimatorSet animatorSet2 = ql0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ql0Var.h = null;
                    break;
                }
                break;
            case 13:
                ((hj1) obj).r = null;
                break;
            case 14:
                bw1 bw1Var = (bw1) obj;
                AnimatorSet animatorSet3 = bw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    bw1Var.W0 = null;
                    break;
                }
                break;
            case 15:
                ((w22) obj).p2 = null;
                break;
            case 16:
                ((ua2) obj).h = null;
                break;
            case 17:
                this.b = true;
                break;
            case 23:
                ((op2) obj).y = null;
                break;
            case 24:
                ((yv2) obj).x = null;
                break;
            case 25:
                sy2 sy2Var = (sy2) obj;
                AnimatorSet animatorSet4 = sy2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    sy2Var.T = null;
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
        float f;
        View m;
        ej1 ej1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                b8 b8Var = (b8) obj;
                f = this.b ? 1.0f : 0.0f;
                b8Var.setTextColor(mo2.f(f, -1, -9194260));
                b8Var.setIconColor(mo2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((qd) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 2:
                o oVar = (o) obj;
                boolean z2 = this.b;
                f = z2 ? 1.0f : 0.0f;
                oVar.a1 = f;
                oVar.r0.setTranslationY(((1.0f - f) * pl.M(51.0f)) + oVar.q0);
                if (!z2) {
                    oVar.r0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((a30) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                bd0 bd0Var = (bd0) obj;
                if (!this.b) {
                    bd0Var.setVisibility(4);
                    bl4 bl4Var = ((rc0) bd0Var).H;
                    if (bl4Var.a) {
                        bl4Var.a = false;
                        if (((rc0) bl4Var.d).getParent() != null) {
                            ((WindowManager) bl4Var.c).removeView((rc0) bl4Var.d);
                        }
                        rc0 rc0Var = (rc0) bl4Var.d;
                        rc0Var.F = true;
                        yc0 yc0Var = rc0Var.E;
                        if (yc0Var != null) {
                            if (yc0Var.g) {
                                yc0Var.g = false;
                                yc0Var.b.n(yc0Var.a, yc0Var.e);
                            }
                            rc0Var.E = null;
                        }
                        bl4Var.d = null;
                        ((ViewGroup) bl4Var.b).requestDisallowInterceptTouchEvent(false);
                        bl4Var.b = null;
                        bl4Var.c = null;
                        break;
                    }
                }
                break;
            case 5:
                ql0 ql0Var = (ql0) obj;
                AnimatorSet animatorSet2 = ql0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        ql0Var.c.setVisibility(4);
                        break;
                    } else {
                        ql0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                is0 is0Var = (is0) obj;
                boolean z3 = this.b;
                is0Var.x = z3 ? 1.0f : 0.0f;
                is0Var.r.setTranslationY(pl.M(z3 ? 0.0f : -42.0f));
                is0Var.n.setTranslationY(pl.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                es0 es0Var = (es0) obj;
                dhc dhcVar = es0Var.h;
                wr0 wr0Var = es0Var.f;
                zr0 zr0Var = es0Var.w;
                es0Var.b = false;
                boolean z4 = this.b;
                if (z4) {
                    int i = es0Var.e;
                    es0Var.d = i;
                    es0Var.a0.E = i;
                    tla.E(i);
                }
                int b2 = zr0Var.b();
                if (z4) {
                    dhcVar.x1(es0Var.d);
                    wr0Var.c0();
                    if (zr0Var.b() == b2) {
                        pl.X3(wr0Var);
                    } else {
                        zr0Var.f();
                    }
                }
                es0Var.r.setVisibility(8);
                int i2 = es0Var.T;
                if (i2 >= 0) {
                    if (z4 && (m = es0Var.s.m(i2)) != null) {
                        es0Var.U = m.getTop();
                    }
                    dhcVar.g1(es0Var.T, (-wr0Var.getPaddingTop()) + es0Var.U);
                }
                super.onAnimationEnd(animator);
                break;
            case 8:
                vx0 vx0Var = (vx0) obj;
                vx0Var.S0 = this.b ? 1.0f : 0.0f;
                vx0Var.h();
                break;
            case 9:
                u51 u51Var = (u51) obj;
                if (animator == u51Var.g) {
                    u51Var.g = null;
                    u51Var.j = this.b ? 1.0f : 0.0f;
                    u51Var.b();
                    break;
                }
                break;
            case 10:
                b61 b61Var = (b61) obj;
                b61Var.Q = this.b ? 1.0f : 0.0f;
                b61Var.invalidate();
                break;
            case 11:
                qc1 qc1Var = (qc1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    qc1Var.r.setVisibility(8);
                    mc1 mc1Var = qc1Var.N;
                    if (mc1Var != null) {
                        mc1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    qc1Var.f.getEditText().setAllowDrawCursor(true);
                }
                qc1Var.c(z5);
                break;
            case 12:
                ((sf1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 13:
                hj1 hj1Var = (hj1) obj;
                if (hj1Var.r != null && (ej1Var = hj1Var.n) != null) {
                    if (this.b) {
                        ej1Var.setVisibility(4);
                    } else {
                        hj1Var.s.setVisibility(4);
                    }
                    hj1Var.r = null;
                    break;
                }
                break;
            case 14:
                bw1 bw1Var = (bw1) obj;
                AnimatorSet animatorSet3 = bw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        bw1Var.J0.setVisibility(4);
                        break;
                    } else {
                        (bw1Var.F0 ? bw1Var.G0 : bw1Var.E0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                w22 w22Var = (w22) obj;
                if (w22Var.p2 != null && this.b && w22Var.b2) {
                    k22 k22Var = w22Var.H1;
                    if (k22Var == null || k22Var.X()) {
                        w22Var.B2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 16:
                ua2 ua2Var = (ua2) obj;
                if (ua2Var.h != null && (radialProgressView = ua2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        ua2Var.f.setVisibility(4);
                    }
                    ua2Var.h = null;
                    break;
                }
                break;
            case 17:
                nb2 nb2Var = (nb2) obj;
                if (!this.b) {
                    bf0 bf0Var = nb2Var.h;
                    nb2Var.h = nb2Var.n;
                    nb2Var.n = bf0Var;
                    bf0Var.setVisibility(8);
                    nb2Var.n.setAlpha(0.0f);
                    nb2Var.h.setVisibility(0);
                    nb2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 18:
                ld2 ld2Var = (ld2) obj;
                sd2 sd2Var = ld2Var.yb;
                int b3 = sd2Var.b();
                int i3 = ld2Var.Gb;
                if (i3 == b3) {
                    ld2Var.Jb = false;
                    sd2Var.b2 = i3;
                    break;
                } else {
                    ld2Var.C0(i3, b3, this.b);
                    break;
                }
            case 19:
                boolean z6 = this.b;
                jf2 jf2Var = (jf2) obj;
                if (animator == jf2Var.e) {
                    f = z6 ? 1.0f : 0.0f;
                    jf2Var.d = f;
                    jf2Var.setShown(f);
                    if (!z6) {
                        jf2Var.setVisibility(8);
                    }
                    jf2Var.a(true);
                    break;
                }
                break;
            case 20:
                eg2 eg2Var = (eg2) obj;
                eg2Var.V1 = this.b ? 1.0f : 0.0f;
                eg2Var.y1.setTranslationY((-pl.M(7.0f)) * eg2Var.V1);
                break;
            case 21:
                vm2 vm2Var = (vm2) obj;
                uw uwVar = vm2Var.a;
                boolean z7 = this.b;
                vm2Var.d = z7 ? 1.0f : 0.0f;
                uwVar.invalidate();
                uwVar.setVisibility(z7 ? 0 : 8);
                break;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    break;
                }
                break;
            case 23:
                op2 op2Var = (op2) obj;
                if (op2Var.y != null && (radialProgressView2 = op2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        op2Var.w.setVisibility(4);
                    }
                    op2Var.y = null;
                    break;
                }
                break;
            case 24:
                yv2 yv2Var = (yv2) obj;
                if (yv2Var.x != null && (radialProgressView3 = yv2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        yv2Var.w.setVisibility(4);
                    }
                    yv2Var.x = null;
                    break;
                }
                break;
            case 25:
                sy2 sy2Var = (sy2) obj;
                AnimatorSet animatorSet4 = sy2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    sy2Var.T = null;
                    if (!this.b) {
                        sy2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 26:
                if (this.b) {
                    ((a63) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 27:
                d73 d73Var = (d73) obj;
                za9 za9Var = d73Var.n;
                d73Var.k();
                d73Var.l();
                boolean z8 = this.b;
                d73Var.a(z8);
                d73Var.m.invalidateOutline();
                d73Var.j = z8 ? 1.0f : 0.0f;
                if (z8) {
                    d73Var.k = true;
                    d73Var.a.invalidate();
                }
                za9Var.setCustomEmojiEnterProgress(Utilities.i(d73Var.j, 1.0f, 0.0f));
                if (!z8) {
                    za9Var.setImportantForAccessibility(0);
                    za9Var.setSkipDraw(false);
                    d73Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = d73Var.z;
                    za9Var.setCustomEmojiReactionsBackground((b4 == 4 || b4 == 5) ? false : true);
                }
                d73Var.D = false;
                break;
            case 28:
                ni3 ni3Var = (ni3) obj;
                ni3Var.e0 = this.b ? 1.0f : 0.0f;
                ni3Var.b();
                break;
            default:
                y04 y04Var = (y04) obj;
                b14 b14Var = y04Var.O;
                if (b14Var.U && !y04Var.h) {
                    if (!this.b && !y04Var.n) {
                        y04Var.setBackground(null);
                        break;
                    } else if (y04Var.getBackground() == null) {
                        y04Var.setBackground(lvb.Y(b14Var.k(), 8, 8));
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 28:
                super.onAnimationStart(animator);
                try {
                    ((ni3) this.c).performHapticFeedback(3);
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ z7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public z7(nb2 nb2Var) {
        this.a = (byte) 17;
        this.c = nb2Var;
    }
}
