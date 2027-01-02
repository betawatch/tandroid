// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yv9 extends wb3 {
    @Override // wb3, lka
    public final boolean r(z89 z89Var, a29 a29Var, int i, int i2, int i3, int i4) {
        cw9 cw9Var;
        bw9 bw9Var;
        View view = z89Var.a;
        if ((view instanceof cw9) && (bw9Var = (cw9Var = (cw9) view).a) != null) {
            bw9Var.h = bw9Var.M;
            bw9Var.f = bw9Var.N;
            bw9Var.g = bw9Var.O;
            cw9Var.b.f(true, 0.0f);
            cw9Var.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(z89Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(z89Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new vb3(z89Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // lka
    public final boolean t(z89 z89Var) {
        return true;
    }
}
