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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                AnimatorSet[] animatorSetArr = ((ie) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 5:
                sl0 sl0Var = (sl0) obj;
                AnimatorSet animatorSet2 = sl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    sl0Var.h = null;
                    break;
                }
                break;
            case 13:
                ((gj1) obj).r = null;
                break;
            case 14:
                zv1 zv1Var = (zv1) obj;
                AnimatorSet animatorSet3 = zv1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    zv1Var.W0 = null;
                    break;
                }
                break;
            case 15:
                ((o22) obj).V2 = null;
                break;
            case 16:
                ((ja2) obj).h = null;
                break;
            case 17:
                this.b = true;
                break;
            case 23:
                ((dp2) obj).y = null;
                break;
            case 24:
                ((hv2) obj).x = null;
                break;
            case 25:
                by2 by2Var = (by2) obj;
                AnimatorSet animatorSet4 = by2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    by2Var.T = null;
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
        dj1 dj1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                a8 a8Var = (a8) obj;
                f = this.b ? 1.0f : 0.0f;
                a8Var.setTextColor(co2.f(f, -1, -9194260));
                a8Var.setIconColor(co2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((ie) obj).G;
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
                oVar.r0.setTranslationY(((1.0f - f) * hm.L(51.0f)) + oVar.q0);
                if (!z2) {
                    oVar.r0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((c30) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                dd0 dd0Var = (dd0) obj;
                if (!this.b) {
                    dd0Var.setVisibility(4);
                    bj4 bj4Var = ((tc0) dd0Var).H;
                    if (bj4Var.a) {
                        bj4Var.a = false;
                        if (((tc0) bj4Var.d).getParent() != null) {
                            ((WindowManager) bj4Var.c).removeView((tc0) bj4Var.d);
                        }
                        tc0 tc0Var = (tc0) bj4Var.d;
                        tc0Var.F = true;
                        ad0 ad0Var = tc0Var.E;
                        if (ad0Var != null) {
                            if (ad0Var.g) {
                                ad0Var.g = false;
                                ad0Var.b.n(ad0Var.a, ad0Var.e);
                            }
                            tc0Var.E = null;
                        }
                        bj4Var.d = null;
                        ((ViewGroup) bj4Var.b).requestDisallowInterceptTouchEvent(false);
                        bj4Var.b = null;
                        bj4Var.c = null;
                        break;
                    }
                }
                break;
            case 5:
                sl0 sl0Var = (sl0) obj;
                AnimatorSet animatorSet2 = sl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        sl0Var.c.setVisibility(4);
                        break;
                    } else {
                        sl0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                ks0 ks0Var = (ks0) obj;
                boolean z3 = this.b;
                ks0Var.x = z3 ? 1.0f : 0.0f;
                ks0Var.r.setTranslationY(hm.L(z3 ? 0.0f : -42.0f));
                ks0Var.n.setTranslationY(hm.L(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                gs0 gs0Var = (gs0) obj;
                qcc qccVar = gs0Var.h;
                yr0 yr0Var = gs0Var.f;
                bs0 bs0Var = gs0Var.w;
                gs0Var.b = false;
                boolean z4 = this.b;
                if (z4) {
                    int i = gs0Var.e;
                    gs0Var.d = i;
                    gs0Var.a0.E = i;
                    rha.E(i);
                }
                int b2 = bs0Var.b();
                if (z4) {
                    qccVar.x1(gs0Var.d);
                    yr0Var.c0();
                    if (bs0Var.b() == b2) {
                        hm.V3(yr0Var);
                    } else {
                        bs0Var.f();
                    }
                }
                gs0Var.r.setVisibility(8);
                int i2 = gs0Var.T;
                if (i2 >= 0) {
                    if (z4 && (m = gs0Var.s.m(i2)) != null) {
                        gs0Var.U = m.getTop();
                    }
                    qccVar.g1(gs0Var.T, (-yr0Var.getPaddingTop()) + gs0Var.U);
                }
                super.onAnimationEnd(animator);
                break;
            case 8:
                wx0 wx0Var = (wx0) obj;
                wx0Var.S0 = this.b ? 1.0f : 0.0f;
                wx0Var.i();
                break;
            case 9:
                v51 v51Var = (v51) obj;
                if (animator == v51Var.g) {
                    v51Var.g = null;
                    v51Var.j = this.b ? 1.0f : 0.0f;
                    v51Var.b();
                    break;
                }
                break;
            case 10:
                c61 c61Var = (c61) obj;
                c61Var.Q = this.b ? 1.0f : 0.0f;
                c61Var.invalidate();
                break;
            case 11:
                rc1 rc1Var = (rc1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    rc1Var.r.setVisibility(8);
                    nc1 nc1Var = rc1Var.N;
                    if (nc1Var != null) {
                        nc1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    rc1Var.f.getEditText().setAllowDrawCursor(true);
                }
                rc1Var.c(z5);
                break;
            case 12:
                ((rf1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 13:
                gj1 gj1Var = (gj1) obj;
                if (gj1Var.r != null && (dj1Var = gj1Var.n) != null) {
                    if (this.b) {
                        dj1Var.setVisibility(4);
                    } else {
                        gj1Var.s.setVisibility(4);
                    }
                    gj1Var.r = null;
                    break;
                }
                break;
            case 14:
                zv1 zv1Var = (zv1) obj;
                AnimatorSet animatorSet3 = zv1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        zv1Var.J0.setVisibility(4);
                        break;
                    } else {
                        (zv1Var.F0 ? zv1Var.G0 : zv1Var.E0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                o22 o22Var = (o22) obj;
                if (o22Var.V2 != null) {
                    if (!this.b) {
                        r7 r7Var = o22Var.b3;
                        if (r7Var != null) {
                            r7Var.setVisibility(4);
                        }
                        if (o22Var.N2 != 0 || !o22Var.n3) {
                            o22Var.X2.setVisibility(4);
                            break;
                        }
                    } else if (o22Var.P2) {
                        g22 g22Var = o22Var.v2;
                        if (g22Var == null || g22Var.M()) {
                            o22Var.u3.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 16:
                ja2 ja2Var = (ja2) obj;
                if (ja2Var.h != null && (radialProgressView = ja2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        ja2Var.f.setVisibility(4);
                    }
                    ja2Var.h = null;
                    break;
                }
                break;
            case 17:
                cb2 cb2Var = (cb2) obj;
                if (!this.b) {
                    df0 df0Var = cb2Var.h;
                    cb2Var.h = cb2Var.n;
                    cb2Var.n = df0Var;
                    df0Var.setVisibility(8);
                    cb2Var.n.setAlpha(0.0f);
                    cb2Var.h.setVisibility(0);
                    cb2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 18:
                bd2 bd2Var = (bd2) obj;
                id2 id2Var = bd2Var.vb;
                int b3 = id2Var.b();
                int i3 = bd2Var.Db;
                if (i3 == b3) {
                    bd2Var.Gb = false;
                    id2Var.b2 = i3;
                    break;
                } else {
                    bd2Var.C0(i3, b3, this.b);
                    break;
                }
            case 19:
                boolean z6 = this.b;
                ze2 ze2Var = (ze2) obj;
                if (animator == ze2Var.e) {
                    f = z6 ? 1.0f : 0.0f;
                    ze2Var.d = f;
                    ze2Var.setShown(f);
                    if (!z6) {
                        ze2Var.setVisibility(8);
                    }
                    ze2Var.a(true);
                    break;
                }
                break;
            case 20:
                uf2 uf2Var = (uf2) obj;
                uf2Var.Z1 = this.b ? 1.0f : 0.0f;
                uf2Var.C1.setTranslationY((-hm.L(7.0f)) * uf2Var.Z1);
                break;
            case 21:
                lm2 lm2Var = (lm2) obj;
                hx hxVar = lm2Var.a;
                boolean z7 = this.b;
                lm2Var.d = z7 ? 1.0f : 0.0f;
                hxVar.invalidate();
                hxVar.setVisibility(z7 ? 0 : 8);
                break;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    break;
                }
                break;
            case 23:
                dp2 dp2Var = (dp2) obj;
                if (dp2Var.y != null && (radialProgressView2 = dp2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        dp2Var.w.setVisibility(4);
                    }
                    dp2Var.y = null;
                    break;
                }
                break;
            case 24:
                hv2 hv2Var = (hv2) obj;
                if (hv2Var.x != null && (radialProgressView3 = hv2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        hv2Var.w.setVisibility(4);
                    }
                    hv2Var.x = null;
                    break;
                }
                break;
            case 25:
                by2 by2Var = (by2) obj;
                AnimatorSet animatorSet4 = by2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    by2Var.T = null;
                    if (!this.b) {
                        by2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 26:
                if (this.b) {
                    ((i53) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 27:
                l63 l63Var = (l63) obj;
                x69 x69Var = l63Var.n;
                l63Var.k();
                l63Var.l();
                boolean z8 = this.b;
                l63Var.a(z8);
                l63Var.m.invalidateOutline();
                l63Var.j = z8 ? 1.0f : 0.0f;
                if (z8) {
                    l63Var.k = true;
                    l63Var.a.invalidate();
                }
                x69Var.setCustomEmojiEnterProgress(Utilities.i(l63Var.j, 1.0f, 0.0f));
                if (!z8) {
                    x69Var.setImportantForAccessibility(0);
                    x69Var.setSkipDraw(false);
                    l63Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = l63Var.z;
                    x69Var.setCustomEmojiReactionsBackground((b4 == 4 || b4 == 5) ? false : true);
                }
                l63Var.D = false;
                break;
            case 28:
                yh3 yh3Var = (yh3) obj;
                yh3Var.e0 = this.b ? 1.0f : 0.0f;
                yh3Var.b();
                break;
            default:
                zz3 zz3Var = (zz3) obj;
                c04 c04Var = zz3Var.O;
                if (c04Var.U && !zz3Var.h) {
                    if (!this.b && !zz3Var.n) {
                        zz3Var.setBackground(null);
                        break;
                    } else if (zz3Var.getBackground() == null) {
                        zz3Var.setBackground(brb.Y(c04Var.k(), 8, 8));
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
                    ((yh3) this.c).performHapticFeedback(3);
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

    public y7(cb2 cb2Var) {
        this.a = (byte) 17;
        this.c = cb2Var;
    }
}
