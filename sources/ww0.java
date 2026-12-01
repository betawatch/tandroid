// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class ww0 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ ix0 d;

    public ww0(ix0 ix0Var, boolean z, float f, float f2) {
        this.d = ix0Var;
        this.a = z;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f;
        ix0 ix0Var = this.d;
        ax0 ax0Var = ix0Var.E;
        fx0 fx0Var = ix0Var.Y;
        zw0 zw0Var = ix0Var.x;
        ix0Var.j0 = false;
        boolean z = this.a;
        if (z) {
            zw0Var.setForceOffsetY(-gl.M(24.0f));
            zw0Var.setTopActionBarOffsetY(-gl.M(24.0f));
            zw0Var.setSwipeOffsetY(0.0f);
            f = ix0Var.i0;
        } else {
            ix0Var.I();
            ix0Var.L();
            float M = gl.M(24.0f);
            float f2 = this.b;
            zw0Var.setForceOffsetY(f2 - M);
            zw0Var.setTopActionBarOffsetY(f2 - gl.M(24.0f));
            zw0Var.setSwipeOffsetY(0.0f);
            f = 1.0f - ix0Var.i0;
        }
        ix0Var.h0 = f;
        fx0Var.setAlpha(1.0f - f);
        fx0Var.setTranslationY((-a.getCurrentActionBarHeight()) * ix0Var.h0);
        ix0Var.o0.setAlpha(ix0Var.h0);
        if (z) {
            fx0Var.setVisibility(8);
        }
        zw0Var.setSwipeOffsetAnimationDisallowed(false);
        zw0Var.setTranslationX(gl.S1(this.c, 0.0f, ix0Var.i0));
        ix0Var.n0.setTranslationX(0.0f);
        ix0Var.f.invalidate();
        ax0Var.setViewPortHeightOffset(0.0f);
        ax0Var.l(true, true);
        ix0Var.H();
    }
}
