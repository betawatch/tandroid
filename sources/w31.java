// default package

import android.animation.ObjectAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w31 implements z31 {
    public long a;

    public w31(ug7 ug7Var) {
        this.a = ug7.B0(ug7Var.k);
        ug7Var.f1();
    }

    @Override // z31
    public final void C0(a41 a41Var, k31 k31Var, l31 l31Var, fx fxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a41Var, a41.IN_OUT_OFFSET_Y2, a41Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(ry3.c);
        ofFloat.addListener(new v5((Runnable) k31Var, (Runnable) l31Var, (byte) 7));
        ofFloat.addUpdateListener(new gl(fxVar, a41Var, (byte) 4));
        ofFloat.start();
    }

    public final boolean a(zu6 zu6Var) {
        return zu6Var.b == this.a && gu5.c(zu6Var);
    }

    @Override // z31
    public final void j(a41 a41Var, k31 k31Var, rt0 rt0Var, r72 r72Var) {
        a41Var.setInOutOffset(a41Var.getMeasuredHeight());
        r72Var.accept(Float.valueOf(a41Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a41Var, a41.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(ry3.d);
        ofFloat.addListener(new v5((Runnable) k31Var, (Runnable) rt0Var, (byte) 6));
        ofFloat.addUpdateListener(new gl(r72Var, a41Var, (byte) 5));
        ofFloat.start();
    }
}
