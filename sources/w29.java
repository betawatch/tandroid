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
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w29 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public w29(epa epaVar, kf9 kf9Var) {
        this.a = (byte) 21;
        this.b = epaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                fra fraVar = (fra) this.b;
                AnimatorSet animatorSet = fraVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    fraVar.h = null;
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
                z29 z29Var = (z29) obj;
                if (animator.equals(z29Var.d)) {
                    z29Var.d = null;
                    break;
                }
                break;
            case 1:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                dy8 dy8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                dy8Var.S = 1.0f;
                dy8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 2:
                ((g69) obj).b();
                break;
            case 3:
                ((mb9) obj).h.setVisibility(8);
                break;
            case 4:
                ((Runnable) obj).run();
                break;
            case 5:
                ((lc9) obj).y.c();
                break;
            case 6:
                ye9 ye9Var = (ye9) obj;
                View view = ye9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (ye9Var.g1()) {
                    ye9Var.invalidate();
                    break;
                }
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((rr9) obj).w = null;
                break;
            case 8:
                cw9 cw9Var = (cw9) obj;
                if (cw9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) cw9Var.getParent()).removeView(cw9Var);
                    break;
                }
                break;
            case 9:
                l2a l2aVar = (l2a) obj;
                if (l2aVar.s != null) {
                    l2aVar.j();
                    l2aVar.s.invalidate();
                    l2aVar.e.invalidate();
                    l2aVar.invalidate();
                    l2aVar.s = null;
                    break;
                }
                break;
            case 10:
                ((q2a) obj).d = false;
                break;
            case 11:
                ((c5a) obj).P0.setVisibility(8);
                break;
            case 12:
                ((p5a) obj).d.Z.k0 = 1.0f;
                break;
            case 13:
                SecretMediaViewer secretMediaViewer = ((p5a) obj).d;
                secretMediaViewer.Z.setVisibility(4);
                secretMediaViewer.Z.k0 = 1.0f;
                break;
            case 14:
                e9a e9aVar = ((u7a) obj).e;
                e9aVar.T0.H = 0.0f;
                e9aVar.T0 = null;
                e9aVar.i0.invalidate();
                break;
            case 15:
                do5.a();
                e9a e9aVar2 = (e9a) obj;
                b8a b8aVar = e9aVar2.i0;
                b8a b8aVar2 = e9aVar2.i0;
                b8aVar.setLayerType(0, null);
                v7a v7aVar = e9aVar2.g0;
                v7aVar.setLayerType(0, null);
                e9aVar2.f0.setLayerType(0, null);
                e9aVar2.c0.setLayerType(0, null);
                n82 n82Var = e9aVar2.o0;
                if (n82Var != null) {
                    n82Var.setLayerType(0, null);
                }
                View view2 = e9aVar2.n0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                v7aVar.a();
                e9aVar2.e0.m(false);
                ru7.e().k(ru7.m1, 512);
                e9aVar2.Y1.e();
                am.f3(new iu7(ru7.e(), (byte) 3));
                e9aVar2.f();
                e9aVar2.E(1.0f);
                for (int i2 = 0; i2 < b8aVar2.getChildCount(); i2++) {
                    View childAt = b8aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = e9aVar2.e0.b.getChildCount();
                    i14 i14Var = e9aVar2.e0;
                    if (i >= childCount) {
                        i14Var.b.invalidate();
                        e9aVar2.l0.invalidate();
                        b8aVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = i14Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 16:
                ((yaa) obj).N = null;
                break;
            case 17:
                iba ibaVar = (iba) obj;
                ibaVar.x = null;
                ibaVar.r = 1.0f;
                ibaVar.invalidate();
                break;
            case 18:
                ufa ufaVar = (ufa) obj;
                if (animator == ufaVar.h) {
                    ufaVar.h = null;
                    break;
                }
                break;
            case 19:
                ((tla) obj).f = null;
                break;
            case 20:
                dz8 dz8Var = (dz8) obj;
                if (dz8Var.getParent() != null) {
                    ((ViewGroup) dz8Var.getParent()).removeView(dz8Var);
                    break;
                }
                break;
            case 21:
                epa epaVar = (epa) obj;
                ao4 ao4Var = epaVar.c;
                ao4Var.setAlpha(1.0f);
                kf9.w0(ao4Var);
                epaVar.a.removeView(ao4Var);
                break;
            case 22:
                fra fraVar = (fra) obj;
                AnimatorSet animatorSet = fraVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    fraVar.h = null;
                    break;
                }
                break;
            case 23:
                hra hraVar = (hra) obj;
                hraVar.n.P0 = true;
                hraVar.invalidate();
                break;
            case 24:
                bua buaVar = (bua) obj;
                if (buaVar.f == animator) {
                    buaVar.f = null;
                    break;
                }
                break;
            case 25:
                qxa qxaVar = (qxa) obj;
                Stack stack = qxaVar.c;
                Iterator it = qxaVar.h.iterator();
                while (it.hasNext()) {
                    mxa mxaVar = (mxa) it.next();
                    if (stack.size() < qxaVar.d) {
                        stack.push(mxaVar);
                    }
                    it.remove();
                }
                Runnable runnable = qxaVar.q;
                if (runnable != null) {
                    runnable.run();
                    qxaVar.q = null;
                }
                qxaVar.r = null;
                qxaVar.invalidateSelf();
                break;
            case 26:
                v1b v1bVar = (v1b) obj;
                v1bVar.F = 1.0f;
                v1bVar.G = -1;
                u1b u1bVar = v1bVar.I;
                if (u1bVar != null && (z = u1bVar.l) && z) {
                    u1bVar.l = false;
                    u1bVar.b();
                }
                v1bVar.H = null;
                break;
            case 27:
                pi2 pi2Var = ((h7b) obj).c;
                pi2Var.setScaleX(1.0f);
                pi2Var.setScaleY(1.0f);
                break;
            case 28:
                ((cab) obj).b0.setVisibility(8);
                break;
            default:
                abb abbVar = (abb) obj;
                abbVar.setCategoriesShownT(((Float) abbVar.y3.getAnimatedValue()).floatValue());
                abbVar.y3 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 10:
                q2a q2aVar = (q2a) this.b;
                q2aVar.d = true;
                if (q2aVar.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) q2aVar.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ w29(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
