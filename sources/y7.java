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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class y7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y7(byte b, Object obj, boolean z) {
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
                ((ij1) obj).r = null;
                break;
            case 14:
                cw1 cw1Var = (cw1) obj;
                AnimatorSet animatorSet3 = cw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    cw1Var.W0 = null;
                    break;
                }
                break;
            case 15:
                ((x22) obj).p2 = null;
                break;
            case 16:
                ((va2) obj).h = null;
                break;
            case 17:
                this.b = true;
                break;
            case 23:
                ((op2) obj).y = null;
                break;
            case 24:
                ((zv2) obj).x = null;
                break;
            case 25:
                ty2 ty2Var = (ty2) obj;
                AnimatorSet animatorSet4 = ty2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ty2Var.T = null;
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
        fj1 fj1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                a8 a8Var = (a8) obj;
                f = this.b ? 1.0f : 0.0f;
                a8Var.setTextColor(mo2.f(f, -1, -9194260));
                a8Var.setIconColor(mo2.f(f, -1, -9194260));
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
                    qk4 qk4Var = ((rc0) bd0Var).H;
                    if (qk4Var.a) {
                        qk4Var.a = false;
                        if (((rc0) qk4Var.d).getParent() != null) {
                            ((WindowManager) qk4Var.c).removeView((rc0) qk4Var.d);
                        }
                        rc0 rc0Var = (rc0) qk4Var.d;
                        rc0Var.F = true;
                        yc0 yc0Var = rc0Var.E;
                        if (yc0Var != null) {
                            if (yc0Var.g) {
                                yc0Var.g = false;
                                yc0Var.b.n(yc0Var.a, yc0Var.e);
                            }
                            rc0Var.E = null;
                        }
                        qk4Var.d = null;
                        ((ViewGroup) qk4Var.b).requestDisallowInterceptTouchEvent(false);
                        qk4Var.b = null;
                        qk4Var.c = null;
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
                ofc ofcVar = es0Var.h;
                wr0 wr0Var = es0Var.f;
                zr0 zr0Var = es0Var.w;
                es0Var.b = false;
                boolean z4 = this.b;
                if (z4) {
                    int i = es0Var.e;
                    es0Var.d = i;
                    es0Var.a0.E = i;
                    mka.E(i);
                }
                int b2 = zr0Var.b();
                if (z4) {
                    ofcVar.x1(es0Var.d);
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
                    ofcVar.g1(es0Var.T, (-wr0Var.getPaddingTop()) + es0Var.U);
                }
                super.onAnimationEnd(animator);
                break;
            case 8:
                vx0 vx0Var = (vx0) obj;
                vx0Var.S0 = this.b ? 1.0f : 0.0f;
                vx0Var.i();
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
                ((tf1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 13:
                ij1 ij1Var = (ij1) obj;
                if (ij1Var.r != null && (fj1Var = ij1Var.n) != null) {
                    if (this.b) {
                        fj1Var.setVisibility(4);
                    } else {
                        ij1Var.s.setVisibility(4);
                    }
                    ij1Var.r = null;
                    break;
                }
                break;
            case 14:
                cw1 cw1Var = (cw1) obj;
                AnimatorSet animatorSet3 = cw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        cw1Var.J0.setVisibility(4);
                        break;
                    } else {
                        (cw1Var.F0 ? cw1Var.G0 : cw1Var.E0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                x22 x22Var = (x22) obj;
                if (x22Var.p2 != null && this.b && x22Var.b2) {
                    l22 l22Var = x22Var.H1;
                    if (l22Var == null || l22Var.X()) {
                        x22Var.B2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 16:
                va2 va2Var = (va2) obj;
                if (va2Var.h != null && (radialProgressView = va2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        va2Var.f.setVisibility(4);
                    }
                    va2Var.h = null;
                    break;
                }
                break;
            case 17:
                ob2 ob2Var = (ob2) obj;
                if (!this.b) {
                    bf0 bf0Var = ob2Var.h;
                    ob2Var.h = ob2Var.n;
                    ob2Var.n = bf0Var;
                    bf0Var.setVisibility(8);
                    ob2Var.n.setAlpha(0.0f);
                    ob2Var.h.setVisibility(0);
                    ob2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 18:
                md2 md2Var = (md2) obj;
                td2 td2Var = md2Var.yb;
                int b3 = td2Var.b();
                int i3 = md2Var.Gb;
                if (i3 == b3) {
                    md2Var.Jb = false;
                    td2Var.b2 = i3;
                    break;
                } else {
                    md2Var.C0(i3, b3, this.b);
                    break;
                }
            case 19:
                boolean z6 = this.b;
                kf2 kf2Var = (kf2) obj;
                if (animator == kf2Var.e) {
                    f = z6 ? 1.0f : 0.0f;
                    kf2Var.d = f;
                    kf2Var.setShown(f);
                    if (!z6) {
                        kf2Var.setVisibility(8);
                    }
                    kf2Var.a(true);
                    break;
                }
                break;
            case 20:
                fg2 fg2Var = (fg2) obj;
                fg2Var.V1 = this.b ? 1.0f : 0.0f;
                fg2Var.y1.setTranslationY((-pl.M(7.0f)) * fg2Var.V1);
                break;
            case 21:
                wm2 wm2Var = (wm2) obj;
                uw uwVar = wm2Var.a;
                boolean z7 = this.b;
                wm2Var.d = z7 ? 1.0f : 0.0f;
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
                zv2 zv2Var = (zv2) obj;
                if (zv2Var.x != null && (radialProgressView3 = zv2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        zv2Var.w.setVisibility(4);
                    }
                    zv2Var.x = null;
                    break;
                }
                break;
            case 25:
                ty2 ty2Var = (ty2) obj;
                AnimatorSet animatorSet4 = ty2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    ty2Var.T = null;
                    if (!this.b) {
                        ty2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 26:
                if (this.b) {
                    ((b63) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 27:
                e73 e73Var = (e73) obj;
                s99 s99Var = e73Var.n;
                e73Var.k();
                e73Var.l();
                boolean z8 = this.b;
                e73Var.a(z8);
                e73Var.m.invalidateOutline();
                e73Var.j = z8 ? 1.0f : 0.0f;
                if (z8) {
                    e73Var.k = true;
                    e73Var.a.invalidate();
                }
                s99Var.setCustomEmojiEnterProgress(Utilities.i(e73Var.j, 1.0f, 0.0f));
                if (!z8) {
                    s99Var.setImportantForAccessibility(0);
                    s99Var.setSkipDraw(false);
                    e73Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = e73Var.z;
                    s99Var.setCustomEmojiReactionsBackground((b4 == 4 || b4 == 5) ? false : true);
                }
                e73Var.D = false;
                break;
            case 28:
                oi3 oi3Var = (oi3) obj;
                oi3Var.e0 = this.b ? 1.0f : 0.0f;
                oi3Var.b();
                break;
            default:
                y04 y04Var = (y04) obj;
                b14 b14Var = y04Var.O;
                if (b14Var.U && !y04Var.h) {
                    if (!this.b && !y04Var.n) {
                        y04Var.setBackground(null);
                        break;
                    } else if (y04Var.getBackground() == null) {
                        y04Var.setBackground(wtb.Y(b14Var.k(), 8, 8));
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
                    ((oi3) this.c).performHapticFeedback(3);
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
    public /* synthetic */ y7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public y7(ob2 ob2Var) {
        this.a = (byte) 17;
        this.c = ob2Var;
    }
}
