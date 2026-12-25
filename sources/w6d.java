// default package

import android.animation.ValueAnimator;
import android.view.WindowManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w6d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z6d b;

    public /* synthetic */ w6d(z6d z6dVar, byte b) {
        this.a = b;
        this.b = z6dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z6d z6dVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = z6dVar.d;
                layoutParams.x = (int) floatValue;
                cn.R3(z6dVar.c, z6dVar.a, layoutParams);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = z6dVar.d;
                layoutParams2.y = (int) floatValue2;
                cn.R3(z6dVar.c, z6dVar.a, layoutParams2);
                break;
        }
    }
}
