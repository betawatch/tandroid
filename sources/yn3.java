// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho3 b;

    public /* synthetic */ yn3(ho3 ho3Var, byte b) {
        this.a = b;
        this.b = ho3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ho3 ho3Var = this.b;
        switch (b) {
            case 0:
                d dVar = ho3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.y2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ho3Var.c0 = floatValue2;
                ho3Var.f.e(floatValue2);
                break;
            default:
                ho3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gu1 gu1Var = ho3Var.F0;
                if (gu1Var != null && !gu1Var.e0()) {
                    ho3Var.F0.c0();
                    break;
                }
                break;
        }
    }
}
