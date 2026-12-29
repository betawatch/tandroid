// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vj2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zj2 zj2Var = (zj2) obj2;
                xj2 xj2Var = (xj2) obj;
                zj2.b(floatValue, xj2Var);
                zj2Var.a(floatValue, xj2Var, false);
                zj2Var.invalidateSelf();
                break;
            case 1:
                pdb pdbVar = (pdb) obj2;
                pdbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pdbVar.invalidate();
                ((w4a) obj).invalidate();
                break;
            default:
                ((qjf) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
