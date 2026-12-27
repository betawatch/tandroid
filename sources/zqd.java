// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zqd extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ard b;

    public /* synthetic */ zqd(ard ardVar, byte b) {
        this.a = b;
        this.b = ardVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ard ardVar = this.b;
        switch (b) {
            case 0:
                if (ardVar.H == animator) {
                    ardVar.H = null;
                    Bitmap bitmap = ardVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        ardVar.n = null;
                    }
                    if (ardVar.w >= 0) {
                        ardVar.w = -1;
                        ardVar.requestLayout();
                    }
                    ardVar.invalidate();
                    break;
                }
                break;
            default:
                if (ardVar.h == animator) {
                    ardVar.h = null;
                    ftd ftdVar = ardVar.a;
                    if (ftdVar.J != null) {
                        ftdVar.J = null;
                        og0 og0Var = ftdVar.b;
                        if (og0Var != null) {
                            og0Var.dispose();
                            ftdVar.b = null;
                        }
                        ftdVar.d = null;
                        ftdVar.h = false;
                        ftdVar.invalidate();
                    }
                    if (ardVar.w >= 0) {
                        ardVar.w = -1;
                        ardVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
