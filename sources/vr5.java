// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vr5 extends AnimatorListenerAdapter {
    public final /* synthetic */ hj8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ v11 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bd9 e;
    public final /* synthetic */ wr5 f;

    public vr5(wr5 wr5Var, hj8 hj8Var, float f, v11 v11Var, boolean z, bd9 bd9Var) {
        this.f = wr5Var;
        this.a = hj8Var;
        this.b = f;
        this.c = v11Var;
        this.d = z;
        this.e = bd9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        gd9 gd9Var;
        wr5 wr5Var = this.f;
        wr5Var.x = null;
        r38 r38Var = new r38(new hj8[]{this.a});
        hd9 hd9Var = wr5Var.a;
        int currentColor = hd9Var.getCurrentColor();
        float f = this.b * 1.0f;
        r38Var.c = currentColor;
        r38Var.d = f;
        v11 v11Var = this.c;
        r38Var.e = v11Var;
        v11Var.getClass();
        int currentColor2 = v11Var instanceof r11 ? -1 : hd9Var.getCurrentColor();
        wz7 painting = hd9Var.getPainting();
        boolean z = this.d;
        painting.c(r38Var, currentColor2, z, null);
        if (z && (gd9Var = hd9Var.a) != null) {
            gd9Var.x();
        }
        bd9 bd9Var = this.e;
        if (bd9Var != null) {
            bd9Var.run();
        }
    }
}
