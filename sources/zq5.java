// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zq5 extends AnimatorListenerAdapter {
    public final /* synthetic */ xi8 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ w01 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ rc9 e;
    public final /* synthetic */ ar5 f;

    public zq5(ar5 ar5Var, xi8 xi8Var, float f, w01 w01Var, boolean z, rc9 rc9Var) {
        this.f = ar5Var;
        this.a = xi8Var;
        this.b = f;
        this.c = w01Var;
        this.d = z;
        this.e = rc9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wc9 wc9Var;
        ar5 ar5Var = this.f;
        ar5Var.x = null;
        h38 h38Var = new h38(new xi8[]{this.a});
        xc9 xc9Var = ar5Var.a;
        int currentColor = xc9Var.getCurrentColor();
        float f = this.b * 1.0f;
        h38Var.c = currentColor;
        h38Var.d = f;
        w01 w01Var = this.c;
        h38Var.e = w01Var;
        w01Var.getClass();
        int currentColor2 = w01Var instanceof s01 ? -1 : xc9Var.getCurrentColor();
        kz7 painting = xc9Var.getPainting();
        boolean z = this.d;
        painting.c(h38Var, currentColor2, z, null);
        if (z && (wc9Var = xc9Var.a) != null) {
            wc9Var.O();
        }
        rc9 rc9Var = this.e;
        if (rc9Var != null) {
            rc9Var.run();
        }
    }
}
