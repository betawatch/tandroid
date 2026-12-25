// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vn(Object obj, float f, float f2, float f3, float f4, byte b) {
        this.a = b;
        this.f = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float max;
        byte b = this.a;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                co coVar = (co) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                coVar.lastDrawnCy = cn.V1(f4, f3, floatValue);
                coVar.lastDrawnCx = cn.V1(f2, f, floatValue);
                break;
            case 1:
                yn1 yn1Var = (yn1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn1Var.k = pl4.z(f3, f4, floatValue2, f4);
                yn1Var.l = pl4.z(f, f2, floatValue2, f2);
                yn1Var.a.a(f3, f, false);
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e25 e25Var = ((is3) ((hs3) obj).b).a;
                e25Var.d = pl4.z(f3, f4, floatValue3, f4);
                e25Var.i = pl4.z(f, f2, floatValue3, f2);
                break;
            case 3:
                s sVar = (s) obj;
                r7c r7cVar = sVar.K;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sVar.O2;
                view.setAlpha(((f3 - f4) * floatValue4) + f4);
                sVar.y.setFlashK(view.getAlpha());
                ChatActivityEnterView.s9 = view.getAlpha();
                WeakReference weakReference = ChatActivityEnterView.t9;
                ChatActivityEnterView chatActivityEnterView = weakReference != null ? (ChatActivityEnterView) weakReference.get() : null;
                if (chatActivityEnterView != null) {
                    chatActivityEnterView.V2();
                }
                for (int i = 0; i < r7cVar.getChildCount(); i++) {
                    View childAt = r7cVar.getChildAt(i);
                    if (childAt.getBackground() instanceof ho0) {
                        ((ho0) childAt.getBackground()).updateColors();
                    }
                    childAt.invalidate();
                }
                ho0 ho0Var = sVar.P2;
                if (ho0Var != null) {
                    ho0Var.updateColors();
                }
                sVar.R1.invalidate();
                Activity parentActivity = sVar.f.getParentActivity();
                if (parentActivity != null) {
                    WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                    if (f2 >= 0.0f || floatValue4 < 1.0f) {
                        if (f2 < 0.0f) {
                            f2 = f;
                        }
                        max = Math.max(0.01f, ((f2 - f) * floatValue4) + f);
                    } else {
                        max = -1.0f;
                    }
                    attributes.screenBrightness = max;
                    parentActivity.getWindow().setAttributes(attributes);
                    break;
                }
                break;
            default:
                ze1 ze1Var = (ze1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k5a k5aVar = ze1Var.a;
                k5aVar.setScaleX(cn.V1(f4, f3, floatValue5));
                k5aVar.setScaleY(cn.V1(f4, f3, floatValue5));
                k5aVar.setTranslationX(f2 * floatValue5);
                k5aVar.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                k5aVar.setAlpha(f5);
                ze1Var.s = f5;
                ze1Var.invalidate();
                break;
        }
    }
}
