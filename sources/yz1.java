// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                    e02Var.j(0.0f);
                }
                chatActivityEnterView.requestLayout();
                break;
            case 1:
                g44 g44Var = (g44) frameLayout;
                g44Var.r.setVisibility(b2 == 1 ? 0 : 8);
                g44Var.h.setVisibility(b2 == 2 ? 0 : 8);
                g44Var.n.setVisibility(b2 != 3 ? 8 : 0);
                break;
            default:
                ji5 ji5Var = (ji5) frameLayout;
                if (!ji5Var.c()) {
                    ji5Var.b(b2);
                }
                ji5Var.e0 = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                g44 g44Var = (g44) this.c;
                g44Var.r.setVisibility(0);
                g44Var.h.setVisibility(0);
                g44Var.n.setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
