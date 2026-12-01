// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class za9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public za9(gma gmaVar, kc9 kc9Var) {
        this.a = (byte) 15;
        this.b = gmaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 16:
                goa goaVar = (goa) this.b;
                AnimatorSet animatorSet = goaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    goaVar.h = null;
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
                ub9 ub9Var = (ub9) obj;
                View view = ub9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (ub9Var.g1()) {
                    ub9Var.invalidate();
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                ((yo9) obj).w = null;
                break;
            case 2:
                kt9 kt9Var = (kt9) obj;
                if (kt9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kt9Var.getParent()).removeView(kt9Var);
                    break;
                }
                break;
            case 3:
                rz9 rz9Var = (rz9) obj;
                if (rz9Var.s != null) {
                    rz9Var.j();
                    rz9Var.s.invalidate();
                    rz9Var.e.invalidate();
                    rz9Var.invalidate();
                    rz9Var.s = null;
                    break;
                }
                break;
            case 4:
                ((wz9) obj).d = false;
                break;
            case 5:
                ((j2a) obj).P0.setVisibility(8);
                break;
            case 6:
                ((v2a) obj).d.Z.k0 = 1.0f;
                break;
            case 7:
                SecretMediaViewer secretMediaViewer = ((v2a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                break;
            case 8:
                i6a i6aVar = ((y4a) obj).e;
                i6aVar.T0.H = 0.0f;
                i6aVar.T0 = null;
                i6aVar.i0.invalidate();
                break;
            case 9:
                rl5.a();
                i6a i6aVar2 = (i6a) obj;
                f5a f5aVar = i6aVar2.i0;
                f5a f5aVar2 = i6aVar2.i0;
                f5aVar.setLayerType(0, null);
                z4a z4aVar = i6aVar2.g0;
                z4aVar.setLayerType(0, null);
                i6aVar2.f0.setLayerType(0, null);
                i6aVar2.c0.setLayerType(0, null);
                u72 u72Var = i6aVar2.o0;
                if (u72Var != null) {
                    u72Var.setLayerType(0, null);
                }
                View view2 = i6aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                z4aVar.a();
                i6aVar2.e0.m(false);
                or7.e().k(100, 512);
                i6aVar2.Y1.e();
                gl.d3(new fr7(or7.e(), (byte) 3));
                i6aVar2.f();
                i6aVar2.E(1.0f);
                for (int i2 = 0; i2 < f5aVar2.getChildCount(); i2++) {
                    View childAt = f5aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = i6aVar2.e0.b.getChildCount();
                    f04 f04Var = i6aVar2.e0;
                    if (i >= childCount) {
                        f04Var.b.invalidate();
                        i6aVar2.l0.invalidate();
                        f5aVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = f04Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 10:
                ((d8a) obj).N = null;
                break;
            case 11:
                n8a n8aVar = (n8a) obj;
                n8aVar.x = null;
                n8aVar.r = 1.0f;
                n8aVar.invalidate();
                break;
            case 12:
                ada adaVar = (ada) obj;
                if (animator == adaVar.h) {
                    adaVar.h = null;
                    break;
                }
                break;
            case 13:
                ((xia) obj).f = null;
                break;
            case 14:
                bw8 bw8Var = (bw8) obj;
                if (bw8Var.getParent() != null) {
                    ((ViewGroup) bw8Var.getParent()).removeView(bw8Var);
                    break;
                }
                break;
            case 15:
                gma gmaVar = (gma) obj;
                rm4 rm4Var = gmaVar.c;
                rm4Var.setAlpha(1.0f);
                kc9.w0(rm4Var);
                gmaVar.a.removeView(rm4Var);
                break;
            case 16:
                goa goaVar = (goa) obj;
                AnimatorSet animatorSet = goaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    goaVar.h = null;
                    break;
                }
                break;
            case 17:
                joa joaVar = (joa) obj;
                joaVar.n.P0 = true;
                joaVar.invalidate();
                break;
            case 18:
                wqa wqaVar = (wqa) obj;
                if (wqaVar.f == animator) {
                    wqaVar.f = null;
                    break;
                }
                break;
            case 19:
                mua muaVar = (mua) obj;
                Stack stack = muaVar.c;
                Iterator it = muaVar.h.iterator();
                while (it.hasNext()) {
                    iua iuaVar = (iua) it.next();
                    if (stack.size() < muaVar.d) {
                        stack.push(iuaVar);
                    }
                    it.remove();
                }
                Runnable runnable = muaVar.q;
                if (runnable != null) {
                    runnable.run();
                    muaVar.q = null;
                }
                muaVar.r = null;
                muaVar.invalidateSelf();
                break;
            case 20:
                qya qyaVar = (qya) obj;
                qyaVar.F = 1.0f;
                qyaVar.G = -1;
                pya pyaVar = qyaVar.I;
                if (pyaVar != null && (z = pyaVar.l) && z) {
                    pyaVar.l = false;
                    pyaVar.b();
                }
                qyaVar.H = null;
                break;
            case 21:
                th2 th2Var = ((b4b) obj).c;
                th2Var.setScaleX(1.0f);
                th2Var.setScaleY(1.0f);
                break;
            case 22:
                ((w6b) obj).b0.setVisibility(8);
                break;
            case 23:
                u7b u7bVar = (u7b) obj;
                u7bVar.setCategoriesShownT(((Float) u7bVar.x3.getAnimatedValue()).floatValue());
                u7bVar.x3 = null;
                break;
            case 24:
                u9b u9bVar = (u9b) obj;
                u9bVar.s1.setVisibility(8);
                u9bVar.v1.setImageDrawable(null);
                break;
            case 25:
                int i3 = 0;
                while (true) {
                    h65[] h65VarArr = (h65[]) obj;
                    if (i3 >= h65VarArr.length) {
                        break;
                    } else {
                        h65 h65Var = h65VarArr[i3];
                        if (h65Var != null) {
                            h65Var.c = false;
                        }
                        i3++;
                    }
                }
            case 26:
                super.onAnimationEnd(animator);
                ((dab) obj).I = null;
                break;
            case 27:
            default:
                super.onAnimationEnd(animator);
                break;
            case 28:
                hcb hcbVar = (hcb) obj;
                hcbVar.J = false;
                hcbVar.I = 0.0f;
                hcbVar.invalidate();
                hcbVar.requestLayout();
                hcbVar.L.requestLayout();
                break;
            case 29:
                ((ueb) obj).O = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                wz9 wz9Var = (wz9) obj;
                wz9Var.d = true;
                if (wz9Var.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) wz9Var.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            case 27:
                super.onAnimationStart(animator);
                mj9 mj9Var = (mj9) obj;
                t69 t69Var = ((hbb) ((ArrayList) mj9Var.d).get(mj9Var.c)).c;
                t69Var.M = 2;
                t69Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ za9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
