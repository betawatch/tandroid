// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ zw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                int i = ChatActivityEnterView.U7;
                chatActivityEnterView.G5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.p();
                break;
            case 1:
                int i2 = ChatActivityEnterView.U7;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.O1 = floatValue;
                ac2 F0 = chatActivityEnterView.F0();
                if (F0 != null) {
                    F0.setInputBubbleExtraAlpha(1.0f - floatValue);
                }
                zx1 zx1Var = chatActivityEnterView.f1;
                if (zx1Var != null) {
                    zx1Var.invalidate();
                    break;
                }
                break;
            case 2:
                int i3 = ChatActivityEnterView.U7;
                ky1 ky1Var = chatActivityEnterView.y2;
                if (ky1Var != null) {
                    ky1Var.setTranslationX(ky1Var.a);
                    break;
                }
                break;
            case 3:
                int i4 = ChatActivityEnterView.U7;
                chatActivityEnterView.b2.invalidate();
                break;
            case 4:
                int i5 = ChatActivityEnterView.U7;
                chatActivityEnterView.b2.invalidate();
                break;
            case 5:
                int i6 = ChatActivityEnterView.U7;
                chatActivityEnterView.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null) {
                    tz1Var.Z();
                    break;
                }
                break;
            case 6:
                int i7 = ChatActivityEnterView.U7;
                chatActivityEnterView.y2.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                int i8 = ChatActivityEnterView.U7;
                ky1 ky1Var2 = chatActivityEnterView.y2;
                if (ky1Var2 != null) {
                    ky1Var2.setTranslationX(ky1Var2.a);
                    break;
                }
                break;
            case 8:
                int i9 = ChatActivityEnterView.U7;
                chatActivityEnterView.R6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l lVar = chatActivityEnterView.D2;
                if (lVar != null) {
                    lVar.invalidate();
                }
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 9:
                int i10 = ChatActivityEnterView.U7;
                chatActivityEnterView.C2.setTransformToSeekbar(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (!chatActivityEnterView.d1) {
                    chatActivityEnterView.i1.setAlpha(chatActivityEnterView.J1 ? 1.0f : chatActivityEnterView.C2.getTransformToSeekbarProgressStep3());
                    chatActivityEnterView.i1.invalidate();
                }
                chatActivityEnterView.X0();
                break;
            case 10:
                int i11 = ChatActivityEnterView.U7;
                chatActivityEnterView.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.l2.setScaleX(bm.U1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setScaleY(bm.U1(0.6f, 1.0f, floatValue2));
                chatActivityEnterView.l2.setAlpha(floatValue2);
                break;
            case 11:
                int i12 = ChatActivityEnterView.U7;
                chatActivityEnterView.v(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                int i13 = ChatActivityEnterView.U7;
                chatActivityEnterView.z7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                chatActivityEnterView.q2();
                break;
        }
    }
}
