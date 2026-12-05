// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z2a extends yd3 {
    @Override // yd3, eta
    public final boolean r(ue9 ue9Var, e79 e79Var, int i, int i2, int i3, int i4) {
        f3a f3aVar;
        e3a e3aVar;
        View view = ue9Var.a;
        if ((view instanceof f3a) && (e3aVar = (f3aVar = (f3a) view).a) != null) {
            e3aVar.h = e3aVar.M;
            e3aVar.f = e3aVar.N;
            e3aVar.g = e3aVar.O;
            f3aVar.b.e(true, 0.0f);
            f3aVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(ue9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(ue9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new xd3(ue9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // eta
    public final boolean t(ue9 ue9Var) {
        return true;
    }
}
