// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public vc5(ose oseVar, s47 s47Var, nb2 nb2Var, pr1 pr1Var, ku1 ku1Var) {
        this.f = oseVar;
        this.b = s47Var;
        this.c = nb2Var;
        this.d = pr1Var;
        this.e = ku1Var;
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
                ke keVar = (ke) viewGroup;
                WindowManager windowManager = (WindowManager) obj2;
                yc5 yc5Var = (yc5) view;
                if (yc5Var.getParent() != null) {
                    yc5Var.setVisibility(8);
                    keVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(yc5Var);
                    windowManager.removeView(keVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((b91) obj);
                    break;
                }
                break;
            default:
                ku1 ku1Var = (ku1) obj2;
                ose oseVar = (ose) obj;
                oseVar.E.e();
                s47 s47Var = (s47) view;
                ((ArrayList) s47Var.b).remove(oseVar);
                s47Var.a();
                ((ViewGroup) s47Var.d).invalidate();
                nb2 nb2Var = (nb2) viewGroup;
                nb2Var.setEnterTransitionInProgress(false);
                nb2Var.getTransitionParams().E0.set(nb2Var.getBackgroundDrawableLeft(), nb2Var.getBackgroundDrawableTop(), nb2Var.getBackgroundDrawableRight(), nb2Var.getBackgroundDrawableBottom());
                pr1 pr1Var = (pr1) frameLayout;
                pr1Var.setTextTransitionIsRunning(false);
                pr1Var.getEditField().setAlpha(1.0f);
                xu1 xu1Var = pr1Var.l7;
                if (pr1Var.k7) {
                    pm.r(xu1Var);
                    xu1Var.run();
                }
                ((xc2[]) ku1Var.g0.b)[0].c.setAlpha(1.0f);
                ((xc2[]) ku1Var.g0.b)[0].d.setAlpha(1.0f);
                pn.release((View) null, oseVar.I);
                break;
        }
    }

    public vc5(yc5 yc5Var, ke keVar, FrameLayout frameLayout, WindowManager windowManager, b91 b91Var) {
        this.b = yc5Var;
        this.c = keVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = b91Var;
    }
}
