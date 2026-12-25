// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class x7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y7c b;

    public /* synthetic */ x7c(y7c y7cVar, byte b) {
        this.a = b;
        this.b = y7cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y7c y7cVar = this.b;
        switch (b) {
            case 0:
                if (y7cVar.H == animator) {
                    y7cVar.H = null;
                    Bitmap bitmap = y7cVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        y7cVar.n = null;
                    }
                    if (y7cVar.w >= 0) {
                        y7cVar.w = -1;
                        y7cVar.requestLayout();
                    }
                    y7cVar.invalidate();
                    break;
                }
                break;
            default:
                if (y7cVar.h == animator) {
                    y7cVar.h = null;
                    dac dacVar = y7cVar.a;
                    if (dacVar.J != null) {
                        dacVar.J = null;
                        rg0 rg0Var = dacVar.b;
                        if (rg0Var != null) {
                            rg0Var.dispose();
                            dacVar.b = null;
                        }
                        dacVar.d = null;
                        dacVar.h = false;
                        dacVar.invalidate();
                    }
                    if (y7cVar.w >= 0) {
                        y7cVar.w = -1;
                        y7cVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
