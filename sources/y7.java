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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                AnimatorSet[] animatorSetArr = ((id) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 5:
                sk0 sk0Var = (sk0) obj;
                AnimatorSet animatorSet2 = sk0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    sk0Var.h = null;
                    break;
                }
                break;
            case 13:
                ((ii1) obj).r = null;
                break;
            case 14:
                cv1 cv1Var = (cv1) obj;
                AnimatorSet animatorSet3 = cv1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    cv1Var.W0 = null;
                    break;
                }
                break;
            case 15:
                ((s12) obj).V2 = null;
                break;
            case 16:
                ((n92) obj).h = null;
                break;
            case 17:
                this.b = true;
                break;
            case 23:
                ((ho2) obj).y = null;
                break;
            case 24:
                ((mu2) obj).x = null;
                break;
            case 25:
                gx2 gx2Var = (gx2) obj;
                AnimatorSet animatorSet4 = gx2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    gx2Var.T = null;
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
        fi1 fi1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                a8 a8Var = (a8) obj;
                f = this.b ? 1.0f : 0.0f;
                a8Var.setTextColor(fn2.f(f, -1, -9194260));
                a8Var.setIconColor(fn2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((id) obj).G;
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
                oVar.r0.setTranslationY(((1.0f - f) * hl.M(51.0f)) + oVar.q0);
                if (!z2) {
                    oVar.r0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((c20) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                dc0 dc0Var = (dc0) obj;
                if (!this.b) {
                    dc0Var.setVisibility(4);
                    zi4 zi4Var = ((tb0) dc0Var).H;
                    if (zi4Var.a) {
                        zi4Var.a = false;
                        if (((tb0) zi4Var.d).getParent() != null) {
                            ((WindowManager) zi4Var.c).removeView((tb0) zi4Var.d);
                        }
                        tb0 tb0Var = (tb0) zi4Var.d;
                        tb0Var.F = true;
                        ac0 ac0Var = tb0Var.E;
                        if (ac0Var != null) {
                            if (ac0Var.g) {
                                ac0Var.g = false;
                                ac0Var.b.n(ac0Var.a, ac0Var.e);
                            }
                            tb0Var.E = null;
                        }
                        zi4Var.d = null;
                        ((ViewGroup) zi4Var.b).requestDisallowInterceptTouchEvent(false);
                        zi4Var.b = null;
                        zi4Var.c = null;
                        break;
                    }
                }
                break;
            case 5:
                sk0 sk0Var = (sk0) obj;
                AnimatorSet animatorSet2 = sk0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        sk0Var.c.setVisibility(4);
                        break;
                    } else {
                        sk0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                kr0 kr0Var = (kr0) obj;
                boolean z3 = this.b;
                kr0Var.x = z3 ? 1.0f : 0.0f;
                kr0Var.r.setTranslationY(hl.M(z3 ? 0.0f : -42.0f));
                kr0Var.n.setTranslationY(hl.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                gr0 gr0Var = (gr0) obj;
                mdc mdcVar = gr0Var.h;
                yq0 yq0Var = gr0Var.f;
                br0 br0Var = gr0Var.w;
                gr0Var.b = false;
                boolean z4 = this.b;
                if (z4) {
                    int i = gr0Var.e;
                    gr0Var.d = i;
                    gr0Var.a0.E = i;
                    qia.E(i);
                }
                int b2 = br0Var.b();
                if (z4) {
                    mdcVar.x1(gr0Var.d);
                    yq0Var.c0();
                    if (br0Var.b() == b2) {
                        hl.W3(yq0Var);
                    } else {
                        br0Var.f();
                    }
                }
                gr0Var.r.setVisibility(8);
                int i2 = gr0Var.T;
                if (i2 >= 0) {
                    if (z4 && (m = gr0Var.s.m(i2)) != null) {
                        gr0Var.U = m.getTop();
                    }
                    mdcVar.g1(gr0Var.T, (-yq0Var.getPaddingTop()) + gr0Var.U);
                }
                super.onAnimationEnd(animator);
                break;
            case 8:
                xw0 xw0Var = (xw0) obj;
                xw0Var.S0 = this.b ? 1.0f : 0.0f;
                xw0Var.i();
                break;
            case 9:
                w41 w41Var = (w41) obj;
                if (animator == w41Var.g) {
                    w41Var.g = null;
                    w41Var.j = this.b ? 1.0f : 0.0f;
                    w41Var.b();
                    break;
                }
                break;
            case 10:
                d51 d51Var = (d51) obj;
                d51Var.Q = this.b ? 1.0f : 0.0f;
                d51Var.invalidate();
                break;
            case 11:
                sb1 sb1Var = (sb1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    sb1Var.r.setVisibility(8);
                    ob1 ob1Var = sb1Var.N;
                    if (ob1Var != null) {
                        ob1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    sb1Var.f.getEditText().setAllowDrawCursor(true);
                }
                sb1Var.c(z5);
                break;
            case 12:
                ((te1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 13:
                ii1 ii1Var = (ii1) obj;
                if (ii1Var.r != null && (fi1Var = ii1Var.n) != null) {
                    if (this.b) {
                        fi1Var.setVisibility(4);
                    } else {
                        ii1Var.s.setVisibility(4);
                    }
                    ii1Var.r = null;
                    break;
                }
                break;
            case 14:
                cv1 cv1Var = (cv1) obj;
                AnimatorSet animatorSet3 = cv1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        cv1Var.J0.setVisibility(4);
                        break;
                    } else {
                        (cv1Var.F0 ? cv1Var.G0 : cv1Var.E0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                s12 s12Var = (s12) obj;
                if (s12Var.V2 != null) {
                    if (!this.b) {
                        r7 r7Var = s12Var.b3;
                        if (r7Var != null) {
                            r7Var.setVisibility(4);
                        }
                        if (s12Var.N2 != 0 || !s12Var.n3) {
                            s12Var.X2.setVisibility(4);
                            break;
                        }
                    } else if (s12Var.P2) {
                        k12 k12Var = s12Var.v2;
                        if (k12Var == null || k12Var.M()) {
                            s12Var.u3.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 16:
                n92 n92Var = (n92) obj;
                if (n92Var.h != null && (radialProgressView = n92Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        n92Var.f.setVisibility(4);
                    }
                    n92Var.h = null;
                    break;
                }
                break;
            case 17:
                ga2 ga2Var = (ga2) obj;
                if (!this.b) {
                    de0 de0Var = ga2Var.h;
                    ga2Var.h = ga2Var.n;
                    ga2Var.n = de0Var;
                    de0Var.setVisibility(8);
                    ga2Var.n.setAlpha(0.0f);
                    ga2Var.h.setVisibility(0);
                    ga2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 18:
                fc2 fc2Var = (fc2) obj;
                mc2 mc2Var = fc2Var.vb;
                int b3 = mc2Var.b();
                int i3 = fc2Var.Db;
                if (i3 == b3) {
                    fc2Var.Gb = false;
                    mc2Var.b2 = i3;
                    break;
                } else {
                    fc2Var.C0(i3, b3, this.b);
                    break;
                }
            case 19:
                boolean z6 = this.b;
                ce2 ce2Var = (ce2) obj;
                if (animator == ce2Var.e) {
                    f = z6 ? 1.0f : 0.0f;
                    ce2Var.d = f;
                    ce2Var.setShown(f);
                    if (!z6) {
                        ce2Var.setVisibility(8);
                    }
                    ce2Var.a(true);
                    break;
                }
                break;
            case 20:
                ye2 ye2Var = (ye2) obj;
                ye2Var.Z1 = this.b ? 1.0f : 0.0f;
                ye2Var.C1.setTranslationY((-hl.M(7.0f)) * ye2Var.Z1);
                break;
            case 21:
                ol2 ol2Var = (ol2) obj;
                hw hwVar = ol2Var.a;
                boolean z7 = this.b;
                ol2Var.d = z7 ? 1.0f : 0.0f;
                hwVar.invalidate();
                hwVar.setVisibility(z7 ? 0 : 8);
                break;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    break;
                }
                break;
            case 23:
                ho2 ho2Var = (ho2) obj;
                if (ho2Var.y != null && (radialProgressView2 = ho2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        ho2Var.w.setVisibility(4);
                    }
                    ho2Var.y = null;
                    break;
                }
                break;
            case 24:
                mu2 mu2Var = (mu2) obj;
                if (mu2Var.x != null && (radialProgressView3 = mu2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        mu2Var.w.setVisibility(4);
                    }
                    mu2Var.x = null;
                    break;
                }
                break;
            case 25:
                gx2 gx2Var = (gx2) obj;
                AnimatorSet animatorSet4 = gx2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    gx2Var.T = null;
                    if (!this.b) {
                        gx2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 26:
                if (this.b) {
                    ((m43) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 27:
                p53 p53Var = (p53) obj;
                w79 w79Var = p53Var.n;
                p53Var.k();
                p53Var.l();
                boolean z8 = this.b;
                p53Var.a(z8);
                p53Var.m.invalidateOutline();
                p53Var.j = z8 ? 1.0f : 0.0f;
                if (z8) {
                    p53Var.k = true;
                    p53Var.a.invalidate();
                }
                w79Var.setCustomEmojiEnterProgress(Utilities.i(p53Var.j, 1.0f, 0.0f));
                if (!z8) {
                    w79Var.setImportantForAccessibility(0);
                    w79Var.setSkipDraw(false);
                    p53Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = p53Var.z;
                    w79Var.setCustomEmojiReactionsBackground((b4 == 4 || b4 == 5) ? false : true);
                }
                p53Var.D = false;
                break;
            case 28:
                bh3 bh3Var = (bh3) obj;
                bh3Var.e0 = this.b ? 1.0f : 0.0f;
                bh3Var.b();
                break;
            default:
                gz3 gz3Var = (gz3) obj;
                jz3 jz3Var = gz3Var.O;
                if (jz3Var.U && !gz3Var.h) {
                    if (!this.b && !gz3Var.n) {
                        gz3Var.setBackground(null);
                        break;
                    } else if (gz3Var.getBackground() == null) {
                        gz3Var.setBackground(xrb.Y(jz3Var.k(), 8, 8));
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
                    ((bh3) this.c).performHapticFeedback(3);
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

    public y7(ga2 ga2Var) {
        this.a = (byte) 17;
        this.c = ga2Var;
    }
}
