// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yp8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public yp8(sfa sfaVar, k89 k89Var) {
        this.a = (byte) 26;
        this.b = sfaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 27:
                zga zgaVar = (zga) this.b;
                AnimatorSet animatorSet = zgaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    zgaVar.h = null;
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
        int i = 0;
        switch (this.a) {
            case 0:
                super.onAnimationEnd(animator);
                zp8 zp8Var = (zp8) this.b;
                if (zp8Var.getParent() != null) {
                    ((ViewGroup) zp8Var.getParent()).removeView(zp8Var);
                    break;
                }
                break;
            case 1:
                gtf gtfVar = (gtf) this.b;
                if (!gtfVar.a) {
                    gtfVar.c0.w.W = true;
                    gtfVar.c0.w.invalidate();
                    break;
                }
                break;
            case 2:
                ((ms8) this.b).b.h6 = null;
                break;
            case 3:
                rt8 rt8Var = (rt8) this.b;
                if (!rt8Var.I) {
                    rt8Var.setVisibility(8);
                    break;
                }
                break;
            case 4:
                uw8 uw8Var = (uw8) this.b;
                if (animator.equals(uw8Var.d)) {
                    uw8Var.d = null;
                    break;
                }
                break;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                js8 js8Var = profileStoriesView.h;
                profileStoriesView.K = 1.0f;
                js8Var.V = 1.0f;
                js8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 6:
                ((vz8) this.b).b();
                break;
            case 7:
                ((w49) this.b).h.setVisibility(8);
                break;
            case 8:
                ((Runnable) this.b).run();
                break;
            case 9:
                ((t59) this.b).y.c();
                break;
            case 10:
                a89 a89Var = (a89) this.b;
                View view = a89Var.e1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (a89Var.h1()) {
                    a89Var.invalidate();
                    break;
                }
                break;
            case 11:
                zd9 zd9Var = (zd9) this.b;
                if (!zd9Var.x) {
                    zd9Var.w.setVisibility(8);
                    break;
                }
                break;
            case 12:
                super.onAnimationEnd(animator);
                ((xj9) this.b).w = null;
                break;
            case 13:
                ho9 ho9Var = (ho9) this.b;
                if (ho9Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ho9Var.getParent()).removeView(ho9Var);
                    break;
                }
                break;
            case 14:
                qu9 qu9Var = (qu9) this.b;
                if (qu9Var.s != null) {
                    qu9Var.j();
                    qu9Var.s.invalidate();
                    qu9Var.e.invalidate();
                    qu9Var.invalidate();
                    qu9Var.s = null;
                    break;
                }
                break;
            case 15:
                ((vu9) this.b).d = false;
                break;
            case 16:
                ((bx9) this.b).S0.setVisibility(8);
                break;
            case 17:
                ((nx9) this.b).d.c0.n0 = 1.0f;
                break;
            case 18:
                SecretMediaViewer secretMediaViewer = ((nx9) this.b).d;
                secretMediaViewer.c0.setVisibility(4);
                secretMediaViewer.c0.n0 = 1.0f;
                break;
            case 19:
                d1a d1aVar = (d1a) ((hm6) this.b).f;
                d1aVar.W0.I = 0.0f;
                d1aVar.W0 = null;
                d1aVar.l0.invalidate();
                break;
            case 20:
                ek5.a();
                d1a d1aVar2 = (d1a) this.b;
                c0a c0aVar = d1aVar2.l0;
                c0a c0aVar2 = d1aVar2.l0;
                c0aVar.setLayerType(0, null);
                wz9 wz9Var = d1aVar2.j0;
                wz9Var.setLayerType(0, null);
                d1aVar2.i0.setLayerType(0, null);
                d1aVar2.f0.setLayerType(0, null);
                m62 m62Var = d1aVar2.r0;
                if (m62Var != null) {
                    m62Var.setLayerType(0, null);
                }
                View view2 = d1aVar2.q0;
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                wz9Var.a();
                d1aVar2.h0.m(false);
                jq7.e().k(jq7.m1, 512);
                d1aVar2.b2.e();
                pm.h3(new aq7(jq7.e(), (byte) 3));
                d1aVar2.f();
                d1aVar2.D(1.0f);
                for (int i2 = 0; i2 < c0aVar2.getChildCount(); i2++) {
                    View childAt = c0aVar2.getChildAt(i2);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                }
                while (true) {
                    int childCount = d1aVar2.h0.b.getChildCount();
                    hz3 hz3Var = d1aVar2.h0;
                    if (i >= childCount) {
                        hz3Var.b.invalidate();
                        d1aVar2.o0.invalidate();
                        c0aVar2.invalidate();
                        break;
                    } else {
                        View childAt2 = hz3Var.b.getChildAt(i);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                        i++;
                    }
                }
            case 21:
                ((s2a) this.b).Q = null;
                break;
            case 22:
                b3a b3aVar = (b3a) this.b;
                b3aVar.x = null;
                b3aVar.r = 1.0f;
                b3aVar.invalidate();
                break;
            case 23:
                f7a f7aVar = (f7a) this.b;
                if (animator == f7aVar.h) {
                    f7aVar.h = null;
                    break;
                }
                break;
            case 24:
                ((ada) this.b).f = null;
                break;
            case 25:
                eg8 eg8Var = (eg8) this.b;
                if (eg8Var.getParent() != null) {
                    ((ViewGroup) eg8Var.getParent()).removeView(eg8Var);
                    break;
                }
                break;
            case 26:
                sfa sfaVar = (sfa) this.b;
                fl4 fl4Var = sfaVar.c;
                fl4Var.setAlpha(1.0f);
                k89.w0(fl4Var);
                sfaVar.a.removeView(fl4Var);
                break;
            case 27:
                zga zgaVar = (zga) this.b;
                AnimatorSet animatorSet = zgaVar.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    zgaVar.h = null;
                    break;
                }
                break;
            case 28:
                bha bhaVar = (bha) this.b;
                bhaVar.n.P0 = true;
                bhaVar.invalidate();
                break;
            default:
                dka dkaVar = (dka) this.b;
                if (dkaVar.f == animator) {
                    dkaVar.f = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((rt8) obj).setVisibility(0);
                break;
            case 15:
                vu9 vu9Var = (vu9) obj;
                vu9Var.d = true;
                if (vu9Var.getParent() instanceof HorizontalScrollView) {
                    ((HorizontalScrollView) vu9Var.getParent()).requestDisallowInterceptTouchEvent(false);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ yp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
