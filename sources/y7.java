// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import android.view.WindowManager;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.q;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                AnimatorSet[] animatorSetArr = ((ze) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 5:
                tm0 tm0Var = (tm0) obj;
                AnimatorSet animatorSet2 = tm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    tm0Var.h = null;
                    break;
                }
                break;
            case 12:
                ((vj1) obj).n = null;
                break;
            case 13:
                yv1 yv1Var = (yv1) obj;
                AnimatorSet animatorSet3 = yv1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yv1Var.a1 = null;
                    break;
                }
                break;
            case 14:
                ((w22) obj).s2 = null;
                break;
            case 15:
                ((bb2) obj).h = null;
                break;
            case 16:
                this.b = true;
                break;
            case 22:
                ((up2) obj).y = null;
                break;
            case 23:
                ((cw2) obj).x = null;
                break;
            case 24:
                sy2 sy2Var = (sy2) obj;
                AnimatorSet animatorSet4 = sy2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    sy2Var.W = null;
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
        rj1 rj1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                a8 a8Var = (a8) obj;
                f = this.b ? 1.0f : 0.0f;
                a8Var.setTextColor(so2.f(f, -1, -9194260));
                a8Var.setIconColor(so2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((ze) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 2:
                l lVar = (l) obj;
                boolean z2 = this.b;
                f = z2 ? 1.0f : 0.0f;
                lVar.d1 = f;
                lVar.u0.setTranslationY(((1.0f - f) * nm.M(51.0f)) + lVar.t0);
                if (!z2) {
                    lVar.u0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((d40) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                de0 de0Var = (de0) obj;
                if (!this.b) {
                    de0Var.setVisibility(4);
                    tm4 tm4Var = ((ud0) de0Var).K;
                    if (tm4Var.b) {
                        tm4Var.b = false;
                        if (((ud0) tm4Var.e).getParent() != null) {
                            ((WindowManager) tm4Var.d).removeView((ud0) tm4Var.e);
                        }
                        ud0 ud0Var = (ud0) tm4Var.e;
                        ud0Var.I = true;
                        yd0 yd0Var = ud0Var.H;
                        if (yd0Var != null) {
                            if (yd0Var.g) {
                                yd0Var.g = false;
                                yd0Var.b.n(yd0Var.a, yd0Var.e);
                            }
                            ud0Var.H = null;
                        }
                        tm4Var.e = null;
                        ((ViewGroup) tm4Var.c).requestDisallowInterceptTouchEvent(false);
                        tm4Var.c = null;
                        tm4Var.d = null;
                        break;
                    }
                }
                break;
            case 5:
                tm0 tm0Var = (tm0) obj;
                AnimatorSet animatorSet2 = tm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        tm0Var.c.setVisibility(4);
                        break;
                    } else {
                        tm0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                ft0 ft0Var = (ft0) obj;
                boolean z3 = this.b;
                ft0Var.x = z3 ? 1.0f : 0.0f;
                ft0Var.r.setTranslationY(nm.M(z3 ? 0.0f : -42.0f));
                ft0Var.n.setTranslationY(nm.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                ny0 ny0Var = (ny0) obj;
                ny0Var.V0 = this.b ? 1.0f : 0.0f;
                ny0Var.h();
                break;
            case 8:
                m61 m61Var = (m61) obj;
                if (animator == m61Var.g) {
                    m61Var.g = null;
                    m61Var.j = this.b ? 1.0f : 0.0f;
                    m61Var.b();
                    break;
                }
                break;
            case 9:
                w61 w61Var = (w61) obj;
                w61Var.T = this.b ? 1.0f : 0.0f;
                w61Var.invalidate();
                break;
            case 10:
                fd1 fd1Var = (fd1) obj;
                boolean z4 = this.b;
                if (!z4) {
                    fd1Var.r.setVisibility(8);
                    bd1 bd1Var = fd1Var.Q;
                    if (bd1Var != null) {
                        bd1Var.setVisibility(8);
                    }
                }
                if (z4) {
                    fd1Var.f.getEditText().setAllowDrawCursor(true);
                }
                fd1Var.c(z4);
                break;
            case 11:
                ((jg1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 12:
                vj1 vj1Var = (vj1) obj;
                if (vj1Var.n != null && (rj1Var = vj1Var.h) != null) {
                    if (this.b) {
                        rj1Var.setVisibility(4);
                    } else {
                        vj1Var.r.setVisibility(4);
                    }
                    vj1Var.n = null;
                    break;
                }
                break;
            case 13:
                yv1 yv1Var = (yv1) obj;
                AnimatorSet animatorSet3 = yv1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        yv1Var.N0.setVisibility(4);
                        break;
                    } else {
                        (yv1Var.J0 ? yv1Var.K0 : yv1Var.I0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 14:
                w22 w22Var = (w22) obj;
                if (w22Var.s2 != null && this.b && w22Var.e2) {
                    k22 k22Var = w22Var.K1;
                    if (k22Var == null || k22Var.Y()) {
                        w22Var.E2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                bb2 bb2Var = (bb2) obj;
                if (bb2Var.h != null && (radialProgressView = bb2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        bb2Var.f.setVisibility(4);
                    }
                    bb2Var.h = null;
                    break;
                }
                break;
            case 16:
                tb2 tb2Var = (tb2) obj;
                if (!this.b) {
                    cg0 cg0Var = tb2Var.h;
                    tb2Var.h = tb2Var.n;
                    tb2Var.n = cg0Var;
                    cg0Var.setVisibility(8);
                    tb2Var.n.setAlpha(0.0f);
                    tb2Var.h.setVisibility(0);
                    tb2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 17:
                pd2 pd2Var = (pd2) obj;
                wd2 wd2Var = pd2Var.Vb;
                int b2 = wd2Var.b();
                int i = pd2Var.dc;
                if (i == b2) {
                    pd2Var.gc = false;
                    wd2Var.d2 = i;
                    break;
                } else {
                    pd2Var.D0(i, b2, this.b);
                    break;
                }
            case 18:
                boolean z5 = this.b;
                pf2 pf2Var = (pf2) obj;
                if (animator == pf2Var.e) {
                    f = z5 ? 1.0f : 0.0f;
                    pf2Var.d = f;
                    pf2Var.setShown(f);
                    if (!z5) {
                        pf2Var.setVisibility(8);
                    }
                    pf2Var.a(true);
                    break;
                }
                break;
            case 19:
                ig2 ig2Var = (ig2) obj;
                ig2Var.Y1 = this.b ? 1.0f : 0.0f;
                ig2Var.B1.setTranslationY((-nm.M(7.0f)) * ig2Var.Y1);
                break;
            case 20:
                zm2 zm2Var = (zm2) obj;
                qx qxVar = zm2Var.a;
                boolean z6 = this.b;
                zm2Var.d = z6 ? 1.0f : 0.0f;
                qxVar.invalidate();
                qxVar.setVisibility(z6 ? 0 : 8);
                break;
            case 21:
                if (!this.b) {
                    ((q) obj).L.setVisibility(8);
                    break;
                }
                break;
            case 22:
                up2 up2Var = (up2) obj;
                if (up2Var.y != null && (radialProgressView2 = up2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        up2Var.w.setVisibility(4);
                    }
                    up2Var.y = null;
                    break;
                }
                break;
            case 23:
                cw2 cw2Var = (cw2) obj;
                if (cw2Var.x != null && (radialProgressView3 = cw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        cw2Var.w.setVisibility(4);
                    }
                    cw2Var.x = null;
                    break;
                }
                break;
            case 24:
                sy2 sy2Var = (sy2) obj;
                AnimatorSet animatorSet4 = sy2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    sy2Var.W = null;
                    if (!this.b) {
                        sy2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 25:
                if (this.b) {
                    ((z53) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 26:
                c73 c73Var = (c73) obj;
                ne9 ne9Var = c73Var.n;
                c73Var.k();
                c73Var.l();
                boolean z7 = this.b;
                c73Var.a(z7);
                c73Var.m.invalidateOutline();
                c73Var.j = z7 ? 1.0f : 0.0f;
                if (z7) {
                    c73Var.k = true;
                    c73Var.a.invalidate();
                }
                ne9Var.setCustomEmojiEnterProgress(Utilities.i(c73Var.j, 1.0f, 0.0f));
                if (!z7) {
                    ne9Var.setImportantForAccessibility(0);
                    ne9Var.setSkipDraw(false);
                    c73Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = c73Var.z;
                    ne9Var.setCustomEmojiReactionsBackground((b3 == 4 || b3 == 5) ? false : true);
                }
                c73Var.D = false;
                break;
            case 27:
                ak3 ak3Var = (ak3) obj;
                ak3Var.h0 = this.b ? 1.0f : 0.0f;
                ak3Var.b();
                break;
            case 28:
                o24 o24Var = (o24) obj;
                r24 r24Var = o24Var.R;
                if (r24Var.a0 && !o24Var.h) {
                    if (!this.b && !o24Var.n) {
                        o24Var.setBackground(null);
                        break;
                    } else if (o24Var.getBackground() == null) {
                        o24Var.setBackground(yle.W(r24Var.k(), 8, 8));
                        break;
                    }
                }
                break;
            default:
                ck4 ck4Var = (ck4) obj;
                ck4Var.s = this.b ? 1.0f : 0.0f;
                ck4Var.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((ak3) this.c).performHapticFeedback(3);
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ y7(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public y7(tb2 tb2Var) {
        this.a = (byte) 16;
        this.c = tb2Var;
    }
}
