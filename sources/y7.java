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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                AnimatorSet[] animatorSetArr = ((hd) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    break;
                }
                break;
            case 5:
                dl0 dl0Var = (dl0) obj;
                AnimatorSet animatorSet2 = dl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    dl0Var.h = null;
                    break;
                }
                break;
            case 13:
                ((ui1) obj).r = null;
                break;
            case 14:
                ov1 ov1Var = (ov1) obj;
                AnimatorSet animatorSet3 = ov1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ov1Var.W0 = null;
                    break;
                }
                break;
            case 15:
                ((j22) obj).p2 = null;
                break;
            case 16:
                ((ha2) obj).h = null;
                break;
            case 17:
                this.b = true;
                break;
            case 23:
                ((ap2) obj).y = null;
                break;
            case 24:
                ((fv2) obj).x = null;
                break;
            case 25:
                zx2 zx2Var = (zx2) obj;
                AnimatorSet animatorSet4 = zx2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    zx2Var.T = null;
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
        ri1 ri1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                a8 a8Var = (a8) obj;
                f = this.b ? 1.0f : 0.0f;
                a8Var.setTextColor(yn2.f(f, -1, -9194260));
                a8Var.setIconColor(yn2.f(f, -1, -9194260));
                break;
            case 1:
                AnimatorSet[] animatorSetArr = ((hd) obj).G;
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
                oVar.r0.setTranslationY(((1.0f - f) * gl.M(51.0f)) + oVar.q0);
                if (!z2) {
                    oVar.r0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                ((m20) obj).a[this.b ? 1 : 0].setVisibility(8);
                break;
            case 4:
                nc0 nc0Var = (nc0) obj;
                if (!this.b) {
                    nc0Var.setVisibility(4);
                    wj4 wj4Var = ((dc0) nc0Var).H;
                    if (wj4Var.a) {
                        wj4Var.a = false;
                        if (((dc0) wj4Var.d).getParent() != null) {
                            ((WindowManager) wj4Var.c).removeView((dc0) wj4Var.d);
                        }
                        dc0 dc0Var = (dc0) wj4Var.d;
                        dc0Var.F = true;
                        kc0 kc0Var = dc0Var.E;
                        if (kc0Var != null) {
                            if (kc0Var.g) {
                                kc0Var.g = false;
                                kc0Var.b.n(kc0Var.a, kc0Var.e);
                            }
                            dc0Var.E = null;
                        }
                        wj4Var.d = null;
                        ((ViewGroup) wj4Var.b).requestDisallowInterceptTouchEvent(false);
                        wj4Var.b = null;
                        wj4Var.c = null;
                        break;
                    }
                }
                break;
            case 5:
                dl0 dl0Var = (dl0) obj;
                AnimatorSet animatorSet2 = dl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        dl0Var.c.setVisibility(4);
                        break;
                    } else {
                        dl0Var.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 6:
                vr0 vr0Var = (vr0) obj;
                boolean z3 = this.b;
                vr0Var.x = z3 ? 1.0f : 0.0f;
                vr0Var.r.setTranslationY(gl.M(z3 ? 0.0f : -42.0f));
                vr0Var.n.setTranslationY(gl.M(z3 ? 42.0f : 0.0f));
                break;
            case 7:
                rr0 rr0Var = (rr0) obj;
                tec tecVar = rr0Var.h;
                jr0 jr0Var = rr0Var.f;
                mr0 mr0Var = rr0Var.w;
                rr0Var.b = false;
                boolean z4 = this.b;
                if (z4) {
                    int i = rr0Var.e;
                    rr0Var.d = i;
                    rr0Var.a0.E = i;
                    wja.E(i);
                }
                int b2 = mr0Var.b();
                if (z4) {
                    tecVar.x1(rr0Var.d);
                    jr0Var.c0();
                    if (mr0Var.b() == b2) {
                        gl.W3(jr0Var);
                    } else {
                        mr0Var.f();
                    }
                }
                rr0Var.r.setVisibility(8);
                int i2 = rr0Var.T;
                if (i2 >= 0) {
                    if (z4 && (m = rr0Var.s.m(i2)) != null) {
                        rr0Var.U = m.getTop();
                    }
                    tecVar.g1(rr0Var.T, (-jr0Var.getPaddingTop()) + rr0Var.U);
                }
                super.onAnimationEnd(animator);
                break;
            case 8:
                ix0 ix0Var = (ix0) obj;
                ix0Var.S0 = this.b ? 1.0f : 0.0f;
                ix0Var.i();
                break;
            case 9:
                h51 h51Var = (h51) obj;
                if (animator == h51Var.g) {
                    h51Var.g = null;
                    h51Var.j = this.b ? 1.0f : 0.0f;
                    h51Var.b();
                    break;
                }
                break;
            case 10:
                o51 o51Var = (o51) obj;
                o51Var.Q = this.b ? 1.0f : 0.0f;
                o51Var.invalidate();
                break;
            case 11:
                dc1 dc1Var = (dc1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    dc1Var.r.setVisibility(8);
                    zb1 zb1Var = dc1Var.N;
                    if (zb1Var != null) {
                        zb1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    dc1Var.f.getEditText().setAllowDrawCursor(true);
                }
                dc1Var.c(z5);
                break;
            case 12:
                ((ff1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 13:
                ui1 ui1Var = (ui1) obj;
                if (ui1Var.r != null && (ri1Var = ui1Var.n) != null) {
                    if (this.b) {
                        ri1Var.setVisibility(4);
                    } else {
                        ui1Var.s.setVisibility(4);
                    }
                    ui1Var.r = null;
                    break;
                }
                break;
            case 14:
                ov1 ov1Var = (ov1) obj;
                AnimatorSet animatorSet3 = ov1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        ov1Var.J0.setVisibility(4);
                        break;
                    } else {
                        (ov1Var.F0 ? ov1Var.G0 : ov1Var.E0).setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                j22 j22Var = (j22) obj;
                if (j22Var.p2 != null && this.b && j22Var.b2) {
                    x12 x12Var = j22Var.H1;
                    if (x12Var == null || x12Var.X()) {
                        j22Var.B2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 16:
                ha2 ha2Var = (ha2) obj;
                if (ha2Var.h != null && (radialProgressView = ha2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        ha2Var.f.setVisibility(4);
                    }
                    ha2Var.h = null;
                    break;
                }
                break;
            case 17:
                ab2 ab2Var = (ab2) obj;
                if (!this.b) {
                    ne0 ne0Var = ab2Var.h;
                    ab2Var.h = ab2Var.n;
                    ab2Var.n = ne0Var;
                    ne0Var.setVisibility(8);
                    ab2Var.n.setAlpha(0.0f);
                    ab2Var.h.setVisibility(0);
                    ab2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 18:
                yc2 yc2Var = (yc2) obj;
                fd2 fd2Var = yc2Var.vb;
                int b3 = fd2Var.b();
                int i3 = yc2Var.Db;
                if (i3 == b3) {
                    yc2Var.Gb = false;
                    fd2Var.b2 = i3;
                    break;
                } else {
                    yc2Var.C0(i3, b3, this.b);
                    break;
                }
            case 19:
                boolean z6 = this.b;
                we2 we2Var = (we2) obj;
                if (animator == we2Var.e) {
                    f = z6 ? 1.0f : 0.0f;
                    we2Var.d = f;
                    we2Var.setShown(f);
                    if (!z6) {
                        we2Var.setVisibility(8);
                    }
                    we2Var.a(true);
                    break;
                }
                break;
            case 20:
                rf2 rf2Var = (rf2) obj;
                rf2Var.V1 = this.b ? 1.0f : 0.0f;
                rf2Var.y1.setTranslationY((-gl.M(7.0f)) * rf2Var.V1);
                break;
            case 21:
                hm2 hm2Var = (hm2) obj;
                gw gwVar = hm2Var.a;
                boolean z7 = this.b;
                hm2Var.d = z7 ? 1.0f : 0.0f;
                gwVar.invalidate();
                gwVar.setVisibility(z7 ? 0 : 8);
                break;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    break;
                }
                break;
            case 23:
                ap2 ap2Var = (ap2) obj;
                if (ap2Var.y != null && (radialProgressView2 = ap2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        ap2Var.w.setVisibility(4);
                    }
                    ap2Var.y = null;
                    break;
                }
                break;
            case 24:
                fv2 fv2Var = (fv2) obj;
                if (fv2Var.x != null && (radialProgressView3 = fv2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        fv2Var.w.setVisibility(4);
                    }
                    fv2Var.x = null;
                    break;
                }
                break;
            case 25:
                zx2 zx2Var = (zx2) obj;
                AnimatorSet animatorSet4 = zx2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    zx2Var.T = null;
                    if (!this.b) {
                        zx2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 26:
                if (this.b) {
                    ((h53) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 27:
                k63 k63Var = (k63) obj;
                a99 a99Var = k63Var.n;
                k63Var.k();
                k63Var.l();
                boolean z8 = this.b;
                k63Var.a(z8);
                k63Var.m.invalidateOutline();
                k63Var.j = z8 ? 1.0f : 0.0f;
                if (z8) {
                    k63Var.k = true;
                    k63Var.a.invalidate();
                }
                a99Var.setCustomEmojiEnterProgress(Utilities.i(k63Var.j, 1.0f, 0.0f));
                if (!z8) {
                    a99Var.setImportantForAccessibility(0);
                    a99Var.setSkipDraw(false);
                    k63Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = k63Var.z;
                    a99Var.setCustomEmojiReactionsBackground((b4 == 4 || b4 == 5) ? false : true);
                }
                k63Var.D = false;
                break;
            case 28:
                uh3 uh3Var = (uh3) obj;
                uh3Var.e0 = this.b ? 1.0f : 0.0f;
                uh3Var.b();
                break;
            default:
                c04 c04Var = (c04) obj;
                f04 f04Var = c04Var.O;
                if (f04Var.U && !c04Var.h) {
                    if (!this.b && !c04Var.n) {
                        c04Var.setBackground(null);
                        break;
                    } else if (c04Var.getBackground() == null) {
                        c04Var.setBackground(etb.Y(f04Var.k(), 8, 8));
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
                    ((uh3) this.c).performHapticFeedback(3);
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

    public y7(ab2 ab2Var) {
        this.a = (byte) 17;
        this.c = ab2Var;
    }
}
