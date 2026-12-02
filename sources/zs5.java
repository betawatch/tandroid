// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zs5 extends AnimatorListenerAdapter {
    public final /* synthetic */ ll8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ h11 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ df9 e;
    public final /* synthetic */ at5 f;

    public zs5(at5 at5Var, ll8 ll8Var, float f, h11 h11Var, boolean z, df9 df9Var) {
        this.f = at5Var;
        this.a = ll8Var;
        this.b = f;
        this.c = h11Var;
        this.d = z;
        this.e = df9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if9 if9Var;
        at5 at5Var = this.f;
        at5Var.x = null;
        t58 t58Var = new t58(new ll8[]{this.a});
        jf9 jf9Var = at5Var.a;
        int currentColor = jf9Var.getCurrentColor();
        float f = this.b * 1.0f;
        t58Var.c = currentColor;
        t58Var.d = f;
        h11 h11Var = this.c;
        t58Var.e = h11Var;
        h11Var.getClass();
        int currentColor2 = h11Var instanceof d11 ? -1 : jf9Var.getCurrentColor();
        w18 painting = jf9Var.getPainting();
        boolean z = this.d;
        painting.c(t58Var, currentColor2, z, null);
        if (z && (if9Var = jf9Var.a) != null) {
            if9Var.v();
        }
        df9 df9Var = this.e;
        if (df9Var != null) {
            df9Var.run();
        }
    }
}
