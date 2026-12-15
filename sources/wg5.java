// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public wg5(ovb ovbVar, ba7 ba7Var, yd2 yd2Var, ws1 ws1Var, gw1 gw1Var) {
        this.f = ovbVar;
        this.b = ba7Var;
        this.c = yd2Var;
        this.d = ws1Var;
        this.e = gw1Var;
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
                ah5 ah5Var = (ah5) view;
                if (ah5Var.getParent() != null) {
                    ah5Var.setVisibility(8);
                    kdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(ah5Var);
                    windowManager.removeView(kdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((m91) obj2);
                    break;
                }
                break;
            default:
                ovb ovbVar = (ovb) obj2;
                ovbVar.E.e();
                ba7 ba7Var = (ba7) view;
                ba7Var.a.remove(ovbVar);
                ba7Var.a();
                ba7Var.c.invalidate();
                yd2 yd2Var = (yd2) viewGroup;
                yd2Var.setEnterTransitionInProgress(false);
                yd2Var.getTransitionParams().E0.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.getBackgroundDrawableTop(), yd2Var.getBackgroundDrawableRight(), yd2Var.getBackgroundDrawableBottom());
                ws1 ws1Var = (ws1) frameLayout;
                ws1Var.setTextTransitionIsRunning(false);
                ws1Var.getEditField().setAlpha(1.0f);
                gw1 gw1Var = (gw1) obj;
                ((nf2[]) gw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((nf2[]) gw1Var.c0.b)[0].d.setAlpha(1.0f);
                bn.release((View) null, ovbVar.I);
                break;
        }
    }

    public wg5(ah5 ah5Var, kd kdVar, FrameLayout frameLayout, WindowManager windowManager, m91 m91Var) {
        this.b = ah5Var;
        this.c = kdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = m91Var;
    }
}
