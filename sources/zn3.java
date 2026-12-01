// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io3 b;

    public /* synthetic */ zn3(io3 io3Var, byte b) {
        this.a = b;
        this.b = io3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        io3 io3Var = this.b;
        switch (b) {
            case 0:
                d dVar = io3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.x2();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                io3Var.c0 = floatValue2;
                io3Var.f.e(floatValue2);
                break;
            default:
                io3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gu1 gu1Var = io3Var.F0;
                if (gu1Var != null && !gu1Var.e0()) {
                    io3Var.F0.c0();
                    break;
                }
                break;
        }
    }
}
