// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xve extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yve b;

    public /* synthetic */ xve(yve yveVar, byte b) {
        this.a = b;
        this.b = yveVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yve yveVar = this.b;
        switch (b) {
            case 0:
                if (yveVar.H == animator) {
                    yveVar.H = null;
                    Bitmap bitmap = yveVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        yveVar.n = null;
                    }
                    if (yveVar.w >= 0) {
                        yveVar.w = -1;
                        yveVar.requestLayout();
                    }
                    yveVar.invalidate();
                    break;
                }
                break;
            default:
                if (yveVar.h == animator) {
                    yveVar.h = null;
                    txe txeVar = yveVar.a;
                    if (txeVar.J != null) {
                        txeVar.J = null;
                        of0 of0Var = txeVar.b;
                        if (of0Var != null) {
                            of0Var.dispose();
                            txeVar.b = null;
                        }
                        txeVar.d = null;
                        txeVar.h = false;
                        txeVar.invalidate();
                    }
                    if (yveVar.w >= 0) {
                        yveVar.w = -1;
                        yveVar.requestLayout();
                        break;
                    }
                }
                break;
        }
    }
}
