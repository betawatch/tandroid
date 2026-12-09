// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public zf5(ytb ytbVar, q97 q97Var, vd2 vd2Var, ys1 ys1Var, kw1 kw1Var) {
        this.f = ytbVar;
        this.b = q97Var;
        this.c = vd2Var;
        this.d = ys1Var;
        this.e = kw1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        ViewGroup viewGroup = this.c;
        View view = this.b;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                kd kdVar = (kd) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                dg5 dg5Var = (dg5) view;
                if (dg5Var.getParent() != null) {
                    dg5Var.setVisibility(8);
                    kdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(dg5Var);
                    windowManager.removeView(kdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((j91) obj2);
                    break;
                }
                break;
            default:
                ytb ytbVar = (ytb) obj2;
                ytbVar.E.e();
                q97 q97Var = (q97) view;
                q97Var.a.remove(ytbVar);
                q97Var.a();
                q97Var.c.invalidate();
                vd2 vd2Var = (vd2) viewGroup;
                vd2Var.setEnterTransitionInProgress(false);
                vd2Var.getTransitionParams().E0.set(vd2Var.getBackgroundDrawableLeft(), vd2Var.getBackgroundDrawableTop(), vd2Var.getBackgroundDrawableRight(), vd2Var.getBackgroundDrawableBottom());
                ys1 ys1Var = (ys1) frameLayout;
                ys1Var.setTextTransitionIsRunning(false);
                ys1Var.getEditField().setAlpha(1.0f);
                kw1 kw1Var = (kw1) obj;
                ((ff2[]) kw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((ff2[]) kw1Var.c0.b)[0].d.setAlpha(1.0f);
                bn.release((View) null, ytbVar.I);
                break;
        }
    }

    public zf5(dg5 dg5Var, kd kdVar, FrameLayout frameLayout, WindowManager windowManager, j91 j91Var) {
        this.b = dg5Var;
        this.c = kdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = j91Var;
    }
}
