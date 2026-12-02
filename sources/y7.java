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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                AnimatorSet[] animatorSetArr = ((pd) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 5:
                pl0 pl0Var = (pl0) obj;
                AnimatorSet animatorSet2 = pl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    pl0Var.h = null;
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
                ((np2) obj).y = null;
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
                a8 a8Var = (a8) obj;
                f = this.b ? 1.0f : 0.0f;
                a8Var.setTextColor(lo2.f(f, -1, -9194260));
                a8Var.setIconColor(lo2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((pd) obj).G;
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
                oVar.r0.setTranslationY(((1.0f - f) * ol.M(51.0f)) + oVar.q0);
                if (!z2) {
                    oVar.r0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((z20) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                ad0 ad0Var = (ad0) obj;
                if (!this.b) {
                    ad0Var.setVisibility(4);
                    qk4 qk4Var = ((qc0) ad0Var).H;
                    if (qk4Var.a) {
                        qk4Var.a = false;
                        if (((qc0) qk4Var.d).getParent() != null) {
                            ((WindowManager) qk4Var.c).removeView((qc0) qk4Var.d);
                        }
                        qc0 qc0Var = (qc0) qk4Var.d;
                        qc0Var.F = true;
                        xc0 xc0Var = qc0Var.E;
                        if (xc0Var != null) {
                            if (xc0Var.g) {
                                xc0Var.g = false;
                                xc0Var.b.n(xc0Var.a, xc0Var.e);
                            }
                            qc0Var.E = null;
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
                pl0 pl0Var = (pl0) obj;
                AnimatorSet animatorSet2 = pl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        pl0Var.c.setVisibility(4);
                        break;
                    } else {
                        pl0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                hs0 hs0Var = (hs0) obj;
                boolean z3 = this.b;
                hs0Var.x = z3 ? 1.0f : 0.0f;
                hs0Var.r.setTranslationY(ol.M(z3 ? 0.0f : -42.0f));
                hs0Var.n.setTranslationY(ol.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                ds0 ds0Var = (ds0) obj;
                ofc ofcVar = ds0Var.h;
                vr0 vr0Var = ds0Var.f;
                yr0 yr0Var = ds0Var.w;
                ds0Var.b = false;
                boolean z4 = this.b;
                if (z4) {
                    int i = ds0Var.e;
                    ds0Var.d = i;
                    ds0Var.a0.E = i;
                    mka.E(i);
                }
                int b2 = yr0Var.b();
                if (z4) {
                    ofcVar.x1(ds0Var.d);
                    vr0Var.c0();
                    if (yr0Var.b() == b2) {
                        ol.W3(vr0Var);
                    } else {
                        yr0Var.f();
                    }
                }
                ds0Var.r.setVisibility(8);
                int i2 = ds0Var.T;
                if (i2 >= 0) {
                    if (z4 && (m = ds0Var.s.m(i2)) != null) {
                        ds0Var.U = m.getTop();
                    }
                    ofcVar.g1(ds0Var.T, (-vr0Var.getPaddingTop()) + ds0Var.U);
                }
                super.onAnimationEnd(animator);
                break;
            case 8:
                ux0 ux0Var = (ux0) obj;
                ux0Var.S0 = this.b ? 1.0f : 0.0f;
                ux0Var.i();
                break;
            case 9:
                t51 t51Var = (t51) obj;
                if (animator == t51Var.g) {
                    t51Var.g = null;
                    t51Var.j = this.b ? 1.0f : 0.0f;
                    t51Var.b();
                    break;
                }
                break;
            case 10:
                a61 a61Var = (a61) obj;
                a61Var.Q = this.b ? 1.0f : 0.0f;
                a61Var.invalidate();
                break;
            case 11:
                pc1 pc1Var = (pc1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    pc1Var.r.setVisibility(8);
                    lc1 lc1Var = pc1Var.N;
                    if (lc1Var != null) {
                        lc1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    pc1Var.f.getEditText().setAllowDrawCursor(true);
                }
                pc1Var.c(z5);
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
                    af0 af0Var = nb2Var.h;
                    nb2Var.h = nb2Var.n;
                    nb2Var.n = af0Var;
                    af0Var.setVisibility(8);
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
                eg2Var.y1.setTranslationY((-ol.M(7.0f)) * eg2Var.V1);
                break;
            case 21:
                vm2 vm2Var = (vm2) obj;
                tw twVar = vm2Var.a;
                boolean z7 = this.b;
                vm2Var.d = z7 ? 1.0f : 0.0f;
                twVar.invalidate();
                twVar.setVisibility(z7 ? 0 : 8);
                break;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    break;
                }
                break;
            case 23:
                np2 np2Var = (np2) obj;
                if (np2Var.y != null && (radialProgressView2 = np2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        np2Var.w.setVisibility(4);
                    }
                    np2Var.y = null;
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
                r99 r99Var = d73Var.n;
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
                r99Var.setCustomEmojiEnterProgress(Utilities.i(d73Var.j, 1.0f, 0.0f));
                if (!z8) {
                    r99Var.setImportantForAccessibility(0);
                    r99Var.setSkipDraw(false);
                    d73Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = d73Var.z;
                    r99Var.setCustomEmojiReactionsBackground((b4 == 4 || b4 == 5) ? false : true);
                }
                d73Var.D = false;
                break;
            case 28:
                ni3 ni3Var = (ni3) obj;
                ni3Var.e0 = this.b ? 1.0f : 0.0f;
                ni3Var.b();
                break;
            default:
                x04 x04Var = (x04) obj;
                a14 a14Var = x04Var.O;
                if (a14Var.U && !x04Var.h) {
                    if (!this.b && !x04Var.n) {
                        x04Var.setBackground(null);
                        break;
                    } else if (x04Var.getBackground() == null) {
                        x04Var.setBackground(xtb.Y(a14Var.k(), 8, 8));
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
    public /* synthetic */ y7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public y7(nb2 nb2Var) {
        this.a = (byte) 17;
        this.c = nb2Var;
    }
}
