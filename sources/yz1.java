// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yz1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ FrameLayout c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yz1(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) frameLayout;
                if (b2 == 0) {
                    chatActivityEnterView.p3 = 0;
                }
                chatActivityEnterView.W0 = null;
                chatActivityEnterView.w2.setTranslationY(0.0f);
                chatActivityEnterView.w2.setVisibility(8);
                chatActivityEnterView.z4.e();
                e02 e02Var = chatActivityEnterView.O3;
                if (e02Var != null) {
                    e02Var.m(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                q34 q34Var = (q34) frameLayout;
                q34Var.r.setVisibility(b2 == 1 ? 0 : 8);
                q34Var.h.setVisibility(b2 == 2 ? 0 : 8);
                q34Var.n.setVisibility(b2 != 3 ? 8 : 0);
                break;
            default:
                mh5 mh5Var = (mh5) frameLayout;
                if (!mh5Var.c()) {
                    mh5Var.b(b2);
                }
                mh5Var.e0 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                q34 q34Var = (q34) this.c;
                q34Var.r.setVisibility(0);
                q34Var.h.setVisibility(0);
                q34Var.n.setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
