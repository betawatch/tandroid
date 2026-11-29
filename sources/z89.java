// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z89 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public z89(bka bkaVar, ia9 ia9Var) {
        this.a = (byte) 15;
        this.b = bkaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 16:
                bma bmaVar = (bma) this.b;
                AnimatorSet animatorSet = bmaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bmaVar.h = null;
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
        boolean z;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                u99 u99Var = (u99) obj;
                View view = u99Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (u99Var.e1()) {
                    u99Var.invalidate();
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                ((wm9) obj).w = null;
                break;
            case 2:
                ir9 ir9Var = (ir9) obj;
                if (ir9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ir9Var.getParent()).removeView(ir9Var);
                    break;
                }
                break;
            case 3:
                px9 px9Var = (px9) obj;
                if (px9Var.s != null) {
                    px9Var.j();
                    px9Var.s.invalidate();
                    px9Var.e.invalidate();
                    px9Var.invalidate();
                    px9Var.s = null;
                    break;
                }
                break;
            case 4:
                ((ux9) obj).d = false;
                break;
            case 5:
                ((h0a) obj).P0.setVisibility(8);
                break;
            case 6:
                ((t0a) obj).d.Z.k0 = 1.0f;
                break;
            case 7:
                SecretMediaViewer secretMediaViewer = ((t0a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                break;
            case 8:
                g4a g4aVar = ((w2a) obj).e;
                g4aVar.T0.H = 0.0f;
                g4aVar.T0 = null;
                g4aVar.i0.invalidate();
                break;
            case 9:
                lk5.a();
                g4a g4aVar2 = (g4a) obj;
                d3a d3aVar = g4aVar2.i0;
                d3a d3aVar2 = g4aVar2.i0;
                d3aVar.setLayerType(0, null);
                x2a x2aVar = g4aVar2.g0;
                x2aVar.setLayerType(0, null);
                g4aVar2.f0.setLayerType(0, null);
                g4aVar2.c0.setLayerType(0, null);
                w72 w72Var = g4aVar2.o0;
                if (w72Var != null) {
                    w72Var.setLayerType(0, null);
                }
                View view2 = g4aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                x2aVar.a();
                g4aVar2.e0.m(false);
                op7.e().k(100, 512);
                g4aVar2.Y1.e();
                hm.c3(new fp7(op7.e(), (byte) 3));
                g4aVar2.f();
                g4aVar2.E(1.0f);
                for (int i2 = 0; i2 < d3aVar2.getChildCount(); i2++) {
                    View childAt = d3aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = g4aVar2.e0.b.getChildCount();
                    c04 c04Var = g4aVar2.e0;
                    if (i >= childCount) {
                        c04Var.b.invalidate();
                        g4aVar2.l0.invalidate();
                        d3aVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = c04Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 10:
                ((z5a) obj).N = null;
                break;
            case 11:
                j6a j6aVar = (j6a) obj;
                j6aVar.x = null;
                j6aVar.r = 1.0f;
                j6aVar.invalidate();
                break;
            case 12:
                vaa vaaVar = (vaa) obj;
                if (animator == vaaVar.h) {
                    vaaVar.h = null;
                    break;
                }
                break;
            case 13:
                ((rga) obj).f = null;
                break;
            case 14:
                xt8 xt8Var = (xt8) obj;
                if (xt8Var.getParent() != null) {
                    ((ViewGroup) xt8Var.getParent()).removeView(xt8Var);
                    break;
                }
                break;
            case 15:
                bka bkaVar = (bka) obj;
                xl4 xl4Var = bkaVar.c;
                xl4Var.setAlpha(1.0f);
                ia9.w0(xl4Var);
                bkaVar.a.removeView(xl4Var);
                break;
            case 16:
                bma bmaVar = (bma) obj;
                AnimatorSet animatorSet = bmaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bmaVar.h = null;
                    break;
                }
                break;
            case 17:
                dma dmaVar = (dma) obj;
                dmaVar.n.P0 = true;
                dmaVar.invalidate();
                break;
            case 18:
                qoa qoaVar = (qoa) obj;
                if (qoaVar.f == animator) {
                    qoaVar.f = null;
                    break;
                }
                break;
            case 19:
                isa isaVar = (isa) obj;
                Stack stack = isaVar.c;
                Iterator it = isaVar.h.iterator();
                while (it.hasNext()) {
                    esa esaVar = (esa) it.next();
                    if (stack.size() < isaVar.d) {
                        stack.push(esaVar);
                    }
                    it.remove();
                }
                Runnable runnable = isaVar.q;
                if (runnable != null) {
                    runnable.run();
                    isaVar.q = null;
                }
                isaVar.r = null;
                isaVar.invalidateSelf();
                break;
            case 20:
                lwa lwaVar = (lwa) obj;
                lwaVar.F = 1.0f;
                lwaVar.G = -1;
                kwa kwaVar = lwaVar.I;
                if (kwaVar != null && (z = kwaVar.l) && z) {
                    kwaVar.l = false;
                    kwaVar.b();
                }
                lwaVar.H = null;
                break;
            case 21:
                yh2 yh2Var = ((w1b) obj).c;
                yh2Var.setScaleX(1.0f);
                yh2Var.setScaleY(1.0f);
                break;
            case 22:
                ((q4b) obj).b0.setVisibility(8);
                break;
            case 23:
                p5b p5bVar = (p5b) obj;
                p5bVar.setCategoriesShownT(((Float) p5bVar.x3.getAnimatedValue()).floatValue());
                p5bVar.x3 = null;
                break;
            case 24:
                p7b p7bVar = (p7b) obj;
                p7bVar.w1.setVisibility(8);
                p7bVar.z1.setImageDrawable(null);
                break;
            case 25:
                int i3 = 0;
                while (true) {
                    c55[] c55VarArr = (c55[]) obj;
                    if (i3 >= c55VarArr.length) {
                        break;
                    } else {
                        c55 c55Var = c55VarArr[i3];
                        if (c55Var != null) {
                            c55Var.c = false;
                        }
                        i3++;
                    }
                }
            case 26:
                super.onAnimationEnd(animator);
                ((y7b) obj).I = null;
                break;
            case 27:
            default:
                super.onAnimationEnd(animator);
                break;
            case 28:
                dab dabVar = (dab) obj;
                dabVar.J = false;
                dabVar.I = 0.0f;
                dabVar.invalidate();
                dabVar.requestLayout();
                dabVar.L.requestLayout();
                break;
            case 29:
                ((rcb) obj).O = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ux9 ux9Var = (ux9) obj;
                ux9Var.d = true;
                if (ux9Var.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) ux9Var.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            case 27:
                super.onAnimationStart(animator);
                d9b d9bVar = (d9b) obj;
                q49 q49Var = ((c9b) d9bVar.a.get(d9bVar.d)).c;
                q49Var.M = 2;
                q49Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ z89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
