// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wy1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ iy1 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public wy1(ChatActivityEnterView chatActivityEnterView, iy1 iy1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = iy1Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ada adaVar;
        iy1 iy1Var = this.a;
        iy1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        ix1 ix1Var = chatActivityEnterView.R0;
        if (chatActivityEnterView.F0 == iy1Var && (adaVar = chatActivityEnterView.q0) != null && adaVar.getVisibility() != 0) {
            float left = (this.b - iy1Var.getLeft()) - chatActivityEnterView.I;
            float left2 = this.c - ix1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(q53.f);
            duration.addUpdateListener(new vy1(this, left, left2, (byte) 0));
            duration.addListener(new v5(this, duration, (byte) 11));
            chatActivityEnterView.q0.setTag(duration);
            chatActivityEnterView.H = left;
            chatActivityEnterView.C2();
            ix1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
