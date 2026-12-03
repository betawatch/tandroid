// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vt5 extends AnimatorListenerAdapter {
    public final /* synthetic */ bm8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ u11 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ tf9 e;
    public final /* synthetic */ wt5 f;

    public vt5(wt5 wt5Var, bm8 bm8Var, float f, u11 u11Var, boolean z, tf9 tf9Var) {
        this.f = wt5Var;
        this.a = bm8Var;
        this.b = f;
        this.c = u11Var;
        this.d = z;
        this.e = tf9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yf9 yf9Var;
        wt5 wt5Var = this.f;
        wt5Var.x = null;
        j68 j68Var = new j68(new bm8[]{this.a});
        zf9 zf9Var = wt5Var.a;
        int currentColor = zf9Var.getCurrentColor();
        float f = this.b * 1.0f;
        j68Var.c = currentColor;
        j68Var.d = f;
        u11 u11Var = this.c;
        j68Var.e = u11Var;
        u11Var.getClass();
        int currentColor2 = u11Var instanceof q11 ? -1 : zf9Var.getCurrentColor();
        m28 painting = zf9Var.getPainting();
        boolean z = this.d;
        painting.c(j68Var, currentColor2, z, null);
        if (z && (yf9Var = zf9Var.a) != null) {
            yf9Var.B();
        }
        tf9 tf9Var = this.e;
        if (tf9Var != null) {
            tf9Var.run();
        }
    }
}
