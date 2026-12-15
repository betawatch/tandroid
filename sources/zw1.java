// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zw1(iw5 iw5Var, mp8 mp8Var, e21 e21Var, float f) {
        this.c = iw5Var;
        this.d = mp8Var;
        this.e = e21Var;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                g02 g02Var = (g02) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                int i = ChatActivityEnterView.U7;
                float f2 = chatActivityEnterView.M5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f2 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.M5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.N5 : chatActivityEnterView.T5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.T5 = floatValue;
                float interpolation = f73.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f3 = chatActivityEnterView.U5;
                float i2 = Utilities.i((floatValue - f3) / Math.max(60.0f, chatActivityEnterView.V5 - f3), 1.0f, 0.0f);
                g02Var.w = interpolation;
                g02Var.x = i2;
                g02Var.invalidate();
                double radians = Math.toRadians(g02Var.e());
                chatActivityEnterView.L5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.L5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f4 = chatActivityEnterView.W5;
                if (floatValue >= f4) {
                    float min = Math.min(1.0f, (floatValue - f4) / 260.0f);
                    g02Var.y = min;
                    g02Var.invalidate();
                    chatActivityEnterView.s(min);
                    if (!chatActivityEnterView.Y5) {
                        chatActivityEnterView.Y5 = true;
                        chatActivityEnterView.F2(true);
                    }
                }
                recordCircle.invalidate();
                break;
            default:
                e21 e21Var = (e21) obj;
                lj9 lj9Var = ((iw5) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w98 w98Var = new w98(new mp8[]{(mp8) obj2});
                e21Var.getClass();
                w98Var.c = e21Var instanceof a21 ? -1 : lj9Var.getCurrentColor();
                w98Var.d = floatValue2 * f;
                w98Var.e = e21Var;
                y58 painting = lj9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new o47(painting, w98Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zw1(ChatActivityEnterView chatActivityEnterView, g02 g02Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = g02Var;
        this.b = f;
        this.e = recordCircle;
    }
}
