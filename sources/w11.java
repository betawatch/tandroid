// default package

import android.animation.ObjectAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w11 implements z11 {
    public long a;

    public w11(y57 y57Var) {
        this.a = y57.B0(y57Var.k);
        y57Var.e1();
    }

    public final boolean a(bk6 bk6Var) {
        return bk6Var.b == this.a && bk5.c(bk6Var);
    }

    @Override // z11
    public final void c(a21 a21Var, k11 k11Var, fv0 fv0Var, d52 d52Var) {
        a21Var.setInOutOffset(a21Var.getMeasuredHeight());
        d52Var.accept(Float.valueOf(a21Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a21Var, a21.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(nt3.d);
        byte b = 5;
        ofFloat.addListener(new v5(k11Var, fv0Var, false, b));
        ofFloat.addUpdateListener(new kk(d52Var, a21Var, b));
        ofFloat.start();
    }

    @Override // z11
    public final void q(a21 a21Var, k11 k11Var, l11 l11Var, gw gwVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a21Var, a21.IN_OUT_OFFSET_Y2, a21Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(nt3.c);
        ofFloat.addListener(new v5(k11Var, l11Var, false, (byte) 6));
        ofFloat.addUpdateListener(new kk(gwVar, a21Var, (byte) 4));
        ofFloat.start();
    }
}
