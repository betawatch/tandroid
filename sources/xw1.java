// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xw1 implements qk {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ xw1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a() {
        AnimatorSet animatorSet;
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!chatActivityEnterView.F5 && (animatorSet = chatActivityEnterView.E5) != null) {
            chatActivityEnterView.F5 = true;
            chatActivityEnterView.E5 = null;
            animatorSet.start();
        }
        ValueAnimator valueAnimator = chatActivityEnterView.I5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        chatActivityEnterView.K5 = 0.0f;
        chatActivityEnterView.J5 = 0.0f;
        p39 p39Var = chatActivityEnterView.k1;
        if (p39Var != null) {
            p39Var.setRotation(0.0f);
            chatActivityEnterView.k1.setPivotX(r2.getWidth() / 2.0f);
            chatActivityEnterView.k1.setPivotY(r2.getHeight() / 2.0f);
            if (chatActivityEnterView.k1.getAnimatedDrawable() == chatActivityEnterView.G5) {
                chatActivityEnterView.k1.setProgress(0.0f);
            }
        }
        nx1 nx1Var = chatActivityEnterView.D5;
        chatActivityEnterView.D5 = null;
        if (nx1Var != null) {
            nx1Var.run();
        }
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        this.a.M1(z, i, i2, 0L, true);
    }
}
