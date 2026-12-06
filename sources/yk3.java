// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yk3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ xl3 c;

    public /* synthetic */ yk3(xl3 xl3Var, float f, byte b) {
        this.a = b;
        this.c = xl3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        xl3 xl3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                xl3Var.x3 = null;
                xl3Var.P = false;
                xl3Var.R = true;
                xl3Var.S = true;
                xl3Var.fragmentView.invalidate();
                xl3Var.A3 = -(ul.M((xl3Var.L ? 81 : 0) + 48) - f);
                xl3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    wl3[] wl3VarArr = xl3Var.f0;
                    if (i >= wl3VarArr.length) {
                        xl3Var.fragmentView.requestLayout();
                        kl3 kl3Var = xl3Var.Y;
                        if (kl3Var != null && xl3Var.b.f) {
                            kl3Var.r.requestFocus();
                            ul.G3(xl3Var.Y.r);
                            break;
                        }
                    } else {
                        wl3 wl3Var = wl3VarArr[i];
                        if (wl3Var != null) {
                            wl3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                xl3Var.x3 = null;
                xl3Var.Q = 0;
                xl3Var.P = true;
                xl3Var.A3 = ul.M((xl3Var.L ? 81 : 0) + 48) - f;
                xl3Var.f0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    wl3[] wl3VarArr2 = xl3Var.f0;
                    if (i2 >= wl3VarArr2.length) {
                        xl3Var.F0.l(false, 1.0f);
                        xl3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        wl3 wl3Var2 = wl3VarArr2[i2];
                        if (wl3Var2 != null) {
                            wl3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
