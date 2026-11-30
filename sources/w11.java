// default package

import android.animation.ObjectAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w11 implements z11 {
    public long a;

    public w11(a77 a77Var) {
        this.a = a77.B0(a77Var.k);
        a77Var.e1();
    }

    public final boolean a(fl6 fl6Var) {
        return fl6Var.b == this.a && fl5.c(fl6Var);
    }

    @Override // z11
    public final void c(a21 a21Var, k11 k11Var, fv0 fv0Var, d52 d52Var) {
        a21Var.setInOutOffset(a21Var.getMeasuredHeight());
        d52Var.accept(Float.valueOf(a21Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a21Var, a21.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(rt3.d);
        byte b = 5;
        ofFloat.addListener(new v5(k11Var, fv0Var, false, b));
        ofFloat.addUpdateListener(new lk(d52Var, a21Var, b));
        ofFloat.start();
    }

    @Override // z11
    public final void p(a21 a21Var, k11 k11Var, l11 l11Var, gw gwVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a21Var, a21.IN_OUT_OFFSET_Y2, a21Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(rt3.c);
        ofFloat.addListener(new v5(k11Var, l11Var, false, (byte) 6));
        ofFloat.addUpdateListener(new lk(gwVar, a21Var, (byte) 4));
        ofFloat.start();
    }
}
