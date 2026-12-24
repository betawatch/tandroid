// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                ao1 ao1Var = (ao1) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ao1Var.k = rl4.z(f3, f4, floatValue2, f4);
                ao1Var.l = rl4.z(f, f2, floatValue2, f2);
                ao1Var.a.a(f3, f, false);
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g25 g25Var = ((ks3) ((js3) obj).b).a;
                g25Var.d = rl4.z(f3, f4, floatValue3, f4);
                g25Var.i = rl4.z(f, f2, floatValue3, f2);
                break;
            case 3:
                s sVar = (s) obj;
                z8c z8cVar = sVar.K;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = sVar.I2;
                view.setAlpha(((f3 - f4) * floatValue4) + f4);
                sVar.y.setFlashK(view.getAlpha());
                ChatActivityEnterView.s9 = view.getAlpha();
                WeakReference weakReference = ChatActivityEnterView.t9;
                ChatActivityEnterView chatActivityEnterView = weakReference != null ? (ChatActivityEnterView) weakReference.get() : null;
                if (chatActivityEnterView != null) {
                    chatActivityEnterView.U2();
                }
                for (int i = 0; i < z8cVar.getChildCount(); i++) {
                    View childAt = z8cVar.getChildAt(i);
                    if (childAt.getBackground() instanceof io0) {
                        ((io0) childAt.getBackground()).updateColors();
                    }
                    childAt.invalidate();
                }
                io0 io0Var = sVar.J2;
                if (io0Var != null) {
                    io0Var.updateColors();
                }
                sVar.O1.invalidate();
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
                bf1 bf1Var = (bf1) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l6a l6aVar = bf1Var.a;
                l6aVar.setScaleX(cn.V1(f4, f3, floatValue5));
                l6aVar.setScaleY(cn.V1(f4, f3, floatValue5));
                l6aVar.setTranslationX(f2 * floatValue5);
                l6aVar.setTranslationY(f * floatValue5);
                float f5 = 1.0f - floatValue5;
                l6aVar.setAlpha(f5);
                bf1Var.s = f5;
                bf1Var.invalidate();
                break;
        }
    }
}
