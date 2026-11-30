// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zz9 extends lc3 {
    @Override // lc3, vpa
    public final boolean r(ub9 ub9Var, a49 a49Var, int i, int i2, int i3, int i4) {
        f0a f0aVar;
        e0a e0aVar;
        View view = ub9Var.a;
        if ((view instanceof f0a) && (e0aVar = (f0aVar = (f0a) view).a) != null) {
            e0aVar.h = e0aVar.M;
            e0aVar.f = e0aVar.N;
            e0aVar.g = e0aVar.O;
            f0aVar.b.e(true, 0.0f);
            f0aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(ub9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(ub9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new kc3(ub9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // vpa
    public final boolean t(ub9 ub9Var) {
        return true;
    }
}
