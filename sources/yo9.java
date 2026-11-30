// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yo9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo9 b;

    public /* synthetic */ yo9(zo9 zo9Var, byte b) {
        this.a = b;
        this.b = zo9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zo9 zo9Var = this.b;
        switch (b) {
            case 0:
                if (zo9Var.h != null) {
                    zo9Var.h = null;
                    zo9Var.e = 0.0f;
                    zo9Var.g();
                    zo9Var.n.e();
                    bj3 bj3Var = zo9Var.a;
                    if (bj3Var != null) {
                        bj3Var.onPause();
                        zo9Var.a.onFragmentDestroy();
                        zo9Var.removeAllViews();
                        zo9Var.a = null;
                        ep7.e().k(ep7.u4, new Object[0]);
                    }
                    zo9Var.d(false);
                    break;
                }
                break;
            default:
                if (zo9Var.h != null) {
                    zo9Var.h = null;
                    zo9Var.d(true);
                    break;
                }
                break;
        }
    }
}
