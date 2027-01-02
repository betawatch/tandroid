// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vx1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ hx1 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ChatActivityEnterView d;

    public vx1(ChatActivityEnterView chatActivityEnterView, hx1 hx1Var, float f, float f2) {
        this.d = chatActivityEnterView;
        this.a = hx1Var;
        this.b = f;
        this.c = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        f7a f7aVar;
        hx1 hx1Var = this.a;
        hx1Var.getViewTreeObserver().removeOnPreDrawListener(this);
        ChatActivityEnterView chatActivityEnterView = this.d;
        hw1 hw1Var = chatActivityEnterView.U0;
        if (chatActivityEnterView.I0 == hx1Var && (f7aVar = chatActivityEnterView.t0) != null && f7aVar.getVisibility() != 0) {
            float left = (this.b - hx1Var.getLeft()) - chatActivityEnterView.L;
            float left2 = this.c - hw1Var.getLeft();
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.setInterpolator(q33.f);
            duration.addUpdateListener(new ux1(this, left, left2, (byte) 0));
            duration.addListener(new w5(this, duration, (byte) 14));
            chatActivityEnterView.t0.setTag(duration);
            chatActivityEnterView.K = left;
            chatActivityEnterView.J2();
            hw1Var.setTranslationX(left2);
            duration.start();
        }
        return true;
    }
}
