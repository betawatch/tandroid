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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x49 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public x49(eoa eoaVar, fe9 fe9Var) {
        this.a = (byte) 19;
        this.b = eoaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 20:
                cqa cqaVar = (cqa) this.b;
                AnimatorSet animatorSet = cqaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    cqaVar.h = null;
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
                ((z49) obj).b();
                break;
            case 1:
                ((ga9) obj).h.setVisibility(8);
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            case 3:
                ((gb9) obj).y.c();
                break;
            case 4:
                td9 td9Var = (td9) obj;
                View view = td9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (td9Var.f1()) {
                    td9Var.invalidate();
                    break;
                }
                break;
            case 5:
                super.onAnimationEnd(animator);
                ((sq9) obj).w = null;
                break;
            case 6:
                fv9 fv9Var = (fv9) obj;
                if (fv9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) fv9Var.getParent()).removeView(fv9Var);
                    break;
                }
                break;
            case 7:
                o1a o1aVar = (o1a) obj;
                if (o1aVar.s != null) {
                    o1aVar.j();
                    o1aVar.s.invalidate();
                    o1aVar.e.invalidate();
                    o1aVar.invalidate();
                    o1aVar.s = null;
                    break;
                }
                break;
            case 8:
                ((t1a) obj).d = false;
                break;
            case 9:
                ((g4a) obj).P0.setVisibility(8);
                break;
            case 10:
                ((t4a) obj).d.Z.k0 = 1.0f;
                break;
            case 11:
                SecretMediaViewer secretMediaViewer = ((t4a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                break;
            case 12:
                g8a g8aVar = ((w6a) obj).e;
                g8aVar.T0.H = 0.0f;
                g8aVar.T0 = null;
                g8aVar.i0.invalidate();
                break;
            case 13:
                um5.a();
                g8a g8aVar2 = (g8a) obj;
                d7a d7aVar = g8aVar2.i0;
                d7a d7aVar2 = g8aVar2.i0;
                d7aVar.setLayerType(0, null);
                x6a x6aVar = g8aVar2.g0;
                x6aVar.setLayerType(0, null);
                g8aVar2.f0.setLayerType(0, null);
                g8aVar2.c0.setLayerType(0, null);
                h82 h82Var = g8aVar2.o0;
                if (h82Var != null) {
                    h82Var.setLayerType(0, null);
                }
                View view2 = g8aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                x6aVar.a();
                g8aVar2.e0.m(false);
                rt7.e().k(rt7.m1, 512);
                g8aVar2.Y1.e();
                pl.e3(new it7(rt7.e(), (byte) 3));
                g8aVar2.f();
                g8aVar2.E(1.0f);
                for (int i2 = 0; i2 < d7aVar2.getChildCount(); i2++) {
                    View childAt = d7aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = g8aVar2.e0.b.getChildCount();
                    b14 b14Var = g8aVar2.e0;
                    if (i >= childCount) {
                        b14Var.b.invalidate();
                        g8aVar2.l0.invalidate();
                        d7aVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = b14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 14:
                ((z9a) obj).N = null;
                break;
            case 15:
                jaa jaaVar = (jaa) obj;
                jaaVar.x = null;
                jaaVar.r = 1.0f;
                jaaVar.invalidate();
                break;
            case 16:
                wea weaVar = (wea) obj;
                if (animator == weaVar.h) {
                    weaVar.h = null;
                    break;
                }
                break;
            case 17:
                ((tka) obj).f = null;
                break;
            case 18:
                yx8 yx8Var = (yx8) obj;
                if (yx8Var.getParent() != null) {
                    ((ViewGroup) yx8Var.getParent()).removeView(yx8Var);
                    break;
                }
                break;
            case 19:
                eoa eoaVar = (eoa) obj;
                vn4 vn4Var = eoaVar.c;
                vn4Var.setAlpha(1.0f);
                fe9.w0(vn4Var);
                eoaVar.a.removeView(vn4Var);
                break;
            case 20:
                cqa cqaVar = (cqa) obj;
                AnimatorSet animatorSet = cqaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    cqaVar.h = null;
                    break;
                }
                break;
            case 21:
                fqa fqaVar = (fqa) obj;
                fqaVar.n.P0 = true;
                fqaVar.invalidate();
                break;
            case 22:
                ysa ysaVar = (ysa) obj;
                if (ysaVar.f == animator) {
                    ysaVar.f = null;
                    break;
                }
                break;
            case 23:
                swa swaVar = (swa) obj;
                Stack stack = swaVar.c;
                Iterator it = swaVar.h.iterator();
                while (it.hasNext()) {
                    owa owaVar = (owa) it.next();
                    if (stack.size() < swaVar.d) {
                        stack.push(owaVar);
                    }
                    it.remove();
                }
                Runnable runnable = swaVar.q;
                if (runnable != null) {
                    runnable.run();
                    swaVar.q = null;
                }
                swaVar.r = null;
                swaVar.invalidateSelf();
                break;
            case 24:
                w0b w0bVar = (w0b) obj;
                w0bVar.F = 1.0f;
                w0bVar.G = -1;
                v0b v0bVar = w0bVar.I;
                if (v0bVar != null && (z = v0bVar.l) && z) {
                    v0bVar.l = false;
                    v0bVar.b();
                }
                w0bVar.H = null;
                break;
            case 25:
                gi2 gi2Var = ((g6b) obj).c;
                gi2Var.setScaleX(1.0f);
                gi2Var.setScaleY(1.0f);
                break;
            case 26:
                ((c9b) obj).b0.setVisibility(8);
                break;
            case 27:
                aab aabVar = (aab) obj;
                aabVar.setCategoriesShownT(((Float) aabVar.x3.getAnimatedValue()).floatValue());
                aabVar.x3 = null;
                break;
            case 28:
                zbb zbbVar = (zbb) obj;
                zbbVar.s1.setVisibility(8);
                zbbVar.v1.setImageDrawable(null);
                break;
            default:
                int i3 = 0;
                while (true) {
                    l75[] l75VarArr = (l75[]) obj;
                    if (i3 >= l75VarArr.length) {
                        break;
                    } else {
                        l75 l75Var = l75VarArr[i3];
                        if (l75Var != null) {
                            l75Var.c = false;
                        }
                        i3++;
                    }
                }
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 8:
                t1a t1aVar = (t1a) this.b;
                t1aVar.d = true;
                if (t1aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) t1aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ x49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
