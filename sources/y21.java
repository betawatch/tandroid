// default package

import android.animation.ObjectAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y21 implements b31 {
    public long a;

    public y21(n57 n57Var) {
        this.a = n57.E0(n57Var.k);
        n57Var.j1();
    }

    @Override // b31
    public final void E(c31 c31Var, m21 m21Var, n21 n21Var, lx lxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c31Var, c31.IN_OUT_OFFSET_Y2, c31Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(tt3.c);
        ofFloat.addListener(new w5((Runnable) m21Var, (Runnable) n21Var, (byte) 7));
        ofFloat.addUpdateListener(new tl(lxVar, c31Var, (byte) 4));
        ofFloat.start();
    }

    public final boolean a(uk6 uk6Var) {
        return uk6Var.b == this.a && nk5.c(uk6Var);
    }

    @Override // b31
    public final void g(c31 c31Var, m21 m21Var, zs0 zs0Var, r42 r42Var) {
        c31Var.setInOutOffset(c31Var.getMeasuredHeight());
        r42Var.accept(Float.valueOf(c31Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c31Var, c31.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(tt3.d);
        ofFloat.addListener(new w5((Runnable) m21Var, (Runnable) zs0Var, (byte) 6));
        ofFloat.addUpdateListener(new tl(r42Var, c31Var, (byte) 5));
        ofFloat.start();
    }
}
