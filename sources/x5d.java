// default package

import android.animation.ValueAnimator;
import android.view.WindowManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x5d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a6d b;

    public /* synthetic */ x5d(a6d a6dVar, byte b) {
        this.a = b;
        this.b = a6dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a6d a6dVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = a6dVar.d;
                layoutParams.x = (int) floatValue;
                cm.Q3(a6dVar.c, a6dVar.a, layoutParams);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = a6dVar.d;
                layoutParams2.y = (int) floatValue2;
                cm.Q3(a6dVar.c, a6dVar.a, layoutParams2);
                break;
        }
    }
}
