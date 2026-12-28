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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                ((uj1) obj).n = null;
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
                ((v22) obj).s2 = null;
                break;
            case 15:
                ((ab2) obj).h = null;
                break;
            case 16:
                this.b = true;
                break;
            case 22:
                ((tp2) obj).y = null;
                break;
            case 23:
                ((bw2) obj).x = null;
                break;
            case 24:
                qy2 qy2Var = (qy2) obj;
                AnimatorSet animatorSet4 = qy2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qy2Var.W = null;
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
        qj1 qj1Var;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                a8 a8Var = (a8) obj;
                f = this.b ? 1.0f : 0.0f;
                a8Var.setTextColor(ro2.f(f, -1, -9194260));
                a8Var.setIconColor(ro2.f(f, -1, -9194260));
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
                    sm4 sm4Var = ((ud0) de0Var).K;
                    if (sm4Var.b) {
                        sm4Var.b = false;
                        if (((ud0) sm4Var.e).getParent() != null) {
                            ((WindowManager) sm4Var.d).removeView((ud0) sm4Var.e);
                        }
                        ud0 ud0Var = (ud0) sm4Var.e;
                        ud0Var.I = true;
                        yd0 yd0Var = ud0Var.H;
                        if (yd0Var != null) {
                            if (yd0Var.g) {
                                yd0Var.g = false;
                                yd0Var.b.n(yd0Var.a, yd0Var.e);
                            }
                            ud0Var.H = null;
                        }
                        sm4Var.e = null;
                        ((ViewGroup) sm4Var.c).requestDisallowInterceptTouchEvent(false);
                        sm4Var.c = null;
                        sm4Var.d = null;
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
                l61 l61Var = (l61) obj;
                if (animator == l61Var.g) {
                    l61Var.g = null;
                    l61Var.j = this.b ? 1.0f : 0.0f;
                    l61Var.b();
                    break;
                }
                break;
            case 9:
                v61 v61Var = (v61) obj;
                v61Var.T = this.b ? 1.0f : 0.0f;
                v61Var.invalidate();
                break;
            case 10:
                ed1 ed1Var = (ed1) obj;
                boolean z4 = this.b;
                if (!z4) {
                    ed1Var.r.setVisibility(8);
                    ad1 ad1Var = ed1Var.Q;
                    if (ad1Var != null) {
                        ad1Var.setVisibility(8);
                    }
                }
                if (z4) {
                    ed1Var.f.getEditText().setAllowDrawCursor(true);
                }
                ed1Var.c(z4);
                break;
            case 11:
                ((ig1) obj).d.setVisibility(this.b ? 0 : 8);
                break;
            case 12:
                uj1 uj1Var = (uj1) obj;
                if (uj1Var.n != null && (qj1Var = uj1Var.h) != null) {
                    if (this.b) {
                        qj1Var.setVisibility(4);
                    } else {
                        uj1Var.r.setVisibility(4);
                    }
                    uj1Var.n = null;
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
                v22 v22Var = (v22) obj;
                if (v22Var.s2 != null && this.b && v22Var.e2) {
                    j22 j22Var = v22Var.K1;
                    if (j22Var == null || j22Var.X()) {
                        v22Var.E2.setVisibility(4);
                        break;
                    }
                }
                break;
            case 15:
                ab2 ab2Var = (ab2) obj;
                if (ab2Var.h != null && (radialProgressView = ab2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        ab2Var.f.setVisibility(4);
                    }
                    ab2Var.h = null;
                    break;
                }
                break;
            case 16:
                sb2 sb2Var = (sb2) obj;
                if (!this.b) {
                    cg0 cg0Var = sb2Var.h;
                    sb2Var.h = sb2Var.n;
                    sb2Var.n = cg0Var;
                    cg0Var.setVisibility(8);
                    sb2Var.n.setAlpha(0.0f);
                    sb2Var.h.setVisibility(0);
                    sb2Var.h.setAlpha(1.0f);
                    break;
                }
                break;
            case 17:
                od2 od2Var = (od2) obj;
                vd2 vd2Var = od2Var.Hb;
                int b2 = vd2Var.b();
                int i = od2Var.Pb;
                if (i == b2) {
                    od2Var.Sb = false;
                    vd2Var.d2 = i;
                    break;
                } else {
                    od2Var.D0(i, b2, this.b);
                    break;
                }
            case 18:
                boolean z5 = this.b;
                of2 of2Var = (of2) obj;
                if (animator == of2Var.e) {
                    f = z5 ? 1.0f : 0.0f;
                    of2Var.d = f;
                    of2Var.setShown(f);
                    if (!z5) {
                        of2Var.setVisibility(8);
                    }
                    of2Var.a(true);
                    break;
                }
                break;
            case 19:
                hg2 hg2Var = (hg2) obj;
                hg2Var.Y1 = this.b ? 1.0f : 0.0f;
                hg2Var.B1.setTranslationY((-nm.M(7.0f)) * hg2Var.Y1);
                break;
            case 20:
                ym2 ym2Var = (ym2) obj;
                qx qxVar = ym2Var.a;
                boolean z6 = this.b;
                ym2Var.d = z6 ? 1.0f : 0.0f;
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
                tp2 tp2Var = (tp2) obj;
                if (tp2Var.y != null && (radialProgressView2 = tp2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        tp2Var.w.setVisibility(4);
                    }
                    tp2Var.y = null;
                    break;
                }
                break;
            case 23:
                bw2 bw2Var = (bw2) obj;
                if (bw2Var.x != null && (radialProgressView3 = bw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        bw2Var.w.setVisibility(4);
                    }
                    bw2Var.x = null;
                    break;
                }
                break;
            case 24:
                qy2 qy2Var = (qy2) obj;
                AnimatorSet animatorSet4 = qy2Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qy2Var.W = null;
                    if (!this.b) {
                        qy2Var.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 25:
                if (this.b) {
                    ((y53) obj).d(false, false, true, false);
                    break;
                }
                break;
            case 26:
                b73 b73Var = (b73) obj;
                vc9 vc9Var = b73Var.n;
                b73Var.k();
                b73Var.l();
                boolean z7 = this.b;
                b73Var.a(z7);
                b73Var.m.invalidateOutline();
                b73Var.j = z7 ? 1.0f : 0.0f;
                if (z7) {
                    b73Var.k = true;
                    b73Var.a.invalidate();
                }
                vc9Var.setCustomEmojiEnterProgress(Utilities.i(b73Var.j, 1.0f, 0.0f));
                if (!z7) {
                    vc9Var.setImportantForAccessibility(0);
                    vc9Var.setSkipDraw(false);
                    b73Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = b73Var.z;
                    vc9Var.setCustomEmojiReactionsBackground((b3 == 4 || b3 == 5) ? false : true);
                }
                b73Var.D = false;
                break;
            case 27:
                zj3 zj3Var = (zj3) obj;
                zj3Var.h0 = this.b ? 1.0f : 0.0f;
                zj3Var.b();
                break;
            case 28:
                n24 n24Var = (n24) obj;
                q24 q24Var = n24Var.R;
                if (q24Var.a0 && !n24Var.h) {
                    if (!this.b && !n24Var.n) {
                        n24Var.setBackground(null);
                        break;
                    } else if (n24Var.getBackground() == null) {
                        n24Var.setBackground(aje.W(q24Var.k(), 8, 8));
                        break;
                    }
                }
                break;
            default:
                bk4 bk4Var = (bk4) obj;
                bk4Var.s = this.b ? 1.0f : 0.0f;
                bk4Var.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((zj3) this.c).performHapticFeedback(3);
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

    public y7(sb2 sb2Var) {
        this.a = (byte) 16;
        this.c = sb2Var;
    }
}
