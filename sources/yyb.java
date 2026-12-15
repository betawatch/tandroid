// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yyb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zyb b;

    public /* synthetic */ yyb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zyb zybVar = this.b;
        switch (b) {
            case 0:
                if (zybVar.E == animator) {
                    zybVar.E = null;
                    Bitmap bitmap = zybVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        zybVar.n = null;
                    }
                    if (zybVar.w >= 0) {
                        zybVar.w = -1;
                        zybVar.requestLayout();
                    }
                    zybVar.invalidate();
                    break;
                }
                break;
            default:
                if (zybVar.h == animator) {
                    zybVar.h = null;
                    d1c d1cVar = zybVar.a;
                    if (d1cVar.G != null) {
                        d1cVar.G = null;
                        gf0 gf0Var = d1cVar.b;
                        if (gf0Var != null) {
                            gf0Var.dispose();
                            d1cVar.b = null;
                        }
                        d1cVar.d = null;
                        d1cVar.h = false;
                        d1cVar.invalidate();
                    }
                    if (zybVar.w >= 0) {
                        zybVar.w = -1;
                        zybVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
