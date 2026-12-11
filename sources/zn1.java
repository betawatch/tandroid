// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zn1(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.Z8 = floatValue;
                hw1Var.d9 = floatValue / f;
                View view = hw1Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.W7;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az1 az1Var = chatActivityEnterView.F0;
                if (az1Var != null) {
                    az1Var.setAlpha(1.0f - floatValue2);
                }
                yx1 yx1Var = chatActivityEnterView.N4;
                float U1 = am.U1(1.0f, 0.6f, floatValue2);
                yx1Var.getClass();
                ChatActivityEnterView chatActivityEnterView2 = yx1Var.b;
                chatActivityEnterView2.h = U1;
                chatActivityEnterView2.v2();
                yx1 yx1Var2 = chatActivityEnterView.P4;
                yx1Var2.getClass();
                ChatActivityEnterView chatActivityEnterView3 = yx1Var2.b;
                chatActivityEnterView3.n = (1.0f - floatValue2) * f;
                chatActivityEnterView3.v2();
                break;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) ((v7) obj).c;
                yx1 yx1Var3 = chatActivityEnterView4.N4;
                float U12 = am.U1(0.6f, 1.0f, floatValue3);
                yx1Var3.getClass();
                ChatActivityEnterView chatActivityEnterView5 = yx1Var3.b;
                chatActivityEnterView5.h = U12;
                chatActivityEnterView5.v2();
                yx1 yx1Var4 = chatActivityEnterView4.P4;
                yx1Var4.getClass();
                ChatActivityEnterView chatActivityEnterView6 = yx1Var4.b;
                chatActivityEnterView6.n = f * floatValue3;
                chatActivityEnterView6.v2();
                break;
            case 3:
                ((v82) obj).Q.setTranslationY(am.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 4:
                ArrayList arrayList = (ArrayList) obj;
                float floatValue4 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    View view2 = (View) arrayList.get(i2);
                    if (view2 != null) {
                        view2.setTranslationY(f * floatValue4);
                    }
                }
                break;
            case 5:
                ep4 ep4Var = (ep4) obj;
                WindowManager.LayoutParams layoutParams = ep4Var.f;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ep4Var.E = floatValue5;
                layoutParams.x = (int) floatValue5;
                ep4Var.j.setAlpha((1.0f - valueAnimator.getAnimatedFraction()) * f);
                ep4Var.v();
                break;
            case 6:
                ((np8) obj).S.setTranslationY(am.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                break;
            case 7:
                i59 i59Var = (i59) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float U13 = am.U1(0.0f, f, floatValue6);
                i59Var.a.setTranslationX(U13);
                i59Var.b.setTranslationX(U13);
                ImageView imageView = i59Var.c;
                imageView.setTranslationX(U13);
                mi2 mi2Var = i59Var.f;
                mi2Var.setTranslationX((jh6.a0 ? am.M(32.0f) : -am.M(32.0f)) + U13);
                float f2 = (floatValue6 * 0.5f) + 0.5f;
                mi2Var.setScaleX(f2);
                mi2Var.setScaleY(f2);
                mi2Var.setAlpha(floatValue6);
                float f3 = 1.0f - floatValue6;
                float f4 = (f3 * 0.5f) + 0.5f;
                imageView.setScaleX(f4);
                imageView.setScaleY(f4);
                imageView.setAlpha(f3);
                break;
            case 8:
                kxc kxcVar = (kxc) obj;
                kxcVar.getClass();
                kxcVar.R = ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 240.0f) + f) % 360.0f;
                kxcVar.a.invalidate();
                break;
            default:
                v1d v1dVar = (v1d) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v1dVar.c = v1dVar.c();
                v1dVar.d = f * floatValue7;
                v1dVar.s = floatValue7 > 0.0f;
                break;
        }
    }
}
