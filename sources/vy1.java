// default package

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vy1(p26 p26Var, wx8 wx8Var, v31 v31Var, float f) {
        this.c = p26Var;
        this.d = wx8Var;
        this.e = v31Var;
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
                f22 f22Var = (f22) obj2;
                ChatActivityEnterView.RecordCircle recordCircle = (ChatActivityEnterView.RecordCircle) obj;
                float f2 = ChatActivityEnterView.s9;
                float f3 = chatActivityEnterView.P5;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f3 != 0.0f) {
                    floatValue = Math.max(floatValue, ((chatActivityEnterView.P5 != 0.0f ? AnimationUtils.currentAnimationTimeMillis() - chatActivityEnterView.Q5 : chatActivityEnterView.W5) / 1000.0f) * 1000.0f);
                }
                chatActivityEnterView.W5 = floatValue;
                float interpolation = m93.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float f4 = chatActivityEnterView.X5;
                float i = Utilities.i((floatValue - f4) / Math.max(60.0f, chatActivityEnterView.Y5 - f4), 1.0f, 0.0f);
                f22Var.w = interpolation;
                f22Var.x = i;
                f22Var.invalidate();
                double radians = Math.toRadians(f22Var.g());
                chatActivityEnterView.O5.S = ((float) Math.sin(radians)) * f;
                chatActivityEnterView.O5.T = (1.0f - ((float) Math.cos(radians))) * f;
                float f5 = chatActivityEnterView.Z5;
                if (floatValue >= f5) {
                    float min = Math.min(1.0f, (floatValue - f5) / 260.0f);
                    f22Var.y = min;
                    f22Var.invalidate();
                    chatActivityEnterView.u(min);
                    if (!chatActivityEnterView.b6) {
                        chatActivityEnterView.b6 = true;
                        chatActivityEnterView.O2(true);
                    }
                }
                recordCircle.invalidate();
                break;
            default:
                v31 v31Var = (v31) obj;
                fs9 fs9Var = ((p26) obj3).a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi8 fi8Var = new fi8(new wx8[]{(wx8) obj2});
                v31Var.getClass();
                fi8Var.c = v31Var instanceof r31 ? -1 : fs9Var.getCurrentColor();
                fi8Var.d = floatValue2 * f;
                fi8Var.e = v31Var;
                he8 painting = fs9Var.getPainting();
                if (painting.L == null) {
                    boolean z = true;
                    painting.f.f(new wb7(painting, fi8Var, z, z, null, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vy1(ChatActivityEnterView chatActivityEnterView, f22 f22Var, float f, ChatActivityEnterView.RecordCircle recordCircle) {
        this.c = chatActivityEnterView;
        this.d = f22Var;
        this.b = f;
        this.e = recordCircle;
    }
}
