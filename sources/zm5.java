// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public zm5(u5c u5cVar, hh7 hh7Var, eg2 eg2Var, lu1 lu1Var, yx1 yx1Var) {
        this.f = u5cVar;
        this.b = hh7Var;
        this.c = eg2Var;
        this.d = lu1Var;
        this.e = yx1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        FrameLayout frameLayout = this.d;
        ViewGroup viewGroup = this.c;
        View view = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                me meVar = (me) viewGroup;
                WindowManager windowManager = (WindowManager) obj2;
                dn5 dn5Var = (dn5) view;
                if (dn5Var.getParent() != null) {
                    dn5Var.setVisibility(8);
                    meVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(dn5Var);
                    windowManager.removeView(meVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((db1) obj);
                    break;
                }
                break;
            default:
                yx1 yx1Var = (yx1) obj2;
                u5c u5cVar = (u5c) obj;
                u5cVar.E.e();
                hh7 hh7Var = (hh7) view;
                hh7Var.a.remove(u5cVar);
                hh7Var.a();
                hh7Var.c.invalidate();
                eg2 eg2Var = (eg2) viewGroup;
                eg2Var.setEnterTransitionInProgress(false);
                eg2Var.getTransitionParams().E0.set(eg2Var.getBackgroundDrawableLeft(), eg2Var.getBackgroundDrawableTop(), eg2Var.getBackgroundDrawableRight(), eg2Var.getBackgroundDrawableBottom());
                lu1 lu1Var = (lu1) frameLayout;
                lu1Var.setTextTransitionIsRunning(false);
                lu1Var.getEditField().setAlpha(1.0f);
                my1 my1Var = lu1Var.l7;
                if (lu1Var.k7) {
                    cn.r(my1Var);
                    my1Var.run();
                }
                ((th2[]) yx1Var.g0.b)[0].c.setAlpha(1.0f);
                ((th2[]) yx1Var.g0.b)[0].d.setAlpha(1.0f);
                co.release((View) null, u5cVar.I);
                break;
        }
    }

    public zm5(dn5 dn5Var, me meVar, FrameLayout frameLayout, WindowManager windowManager, db1 db1Var) {
        this.b = dn5Var;
        this.c = meVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = db1Var;
    }
}
