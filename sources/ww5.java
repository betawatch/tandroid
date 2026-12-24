// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ww5 extends AnimatorListenerAdapter {
    public final /* synthetic */ ir8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ b21 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ gl9 e;
    public final /* synthetic */ xw5 f;

    public ww5(xw5 xw5Var, ir8 ir8Var, float f, b21 b21Var, boolean z, gl9 gl9Var) {
        this.f = xw5Var;
        this.a = ir8Var;
        this.b = f;
        this.c = b21Var;
        this.d = z;
        this.e = gl9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ll9 ll9Var;
        xw5 xw5Var = this.f;
        xw5Var.x = null;
        rb8 rb8Var = new rb8(new ir8[]{this.a});
        ml9 ml9Var = xw5Var.a;
        int currentColor = ml9Var.getCurrentColor();
        float f = this.b * 1.0f;
        rb8Var.c = currentColor;
        rb8Var.d = f;
        b21 b21Var = this.c;
        rb8Var.e = b21Var;
        b21Var.getClass();
        int currentColor2 = b21Var instanceof x11 ? -1 : ml9Var.getCurrentColor();
        v78 painting = ml9Var.getPainting();
        boolean z = this.d;
        painting.c(rb8Var, currentColor2, z, null);
        if (z && (ll9Var = ml9Var.a) != null) {
            ll9Var.p0();
        }
        gl9 gl9Var = this.e;
        if (gl9Var != null) {
            gl9Var.run();
        }
    }
}
