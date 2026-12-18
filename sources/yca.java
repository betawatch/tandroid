// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yca extends pg3 {
    @Override // pg3, r3b
    public final boolean r(co9 co9Var, mg9 mg9Var, int i, int i2, int i3, int i4) {
        eda edaVar;
        dda ddaVar;
        View view = co9Var.a;
        if ((view instanceof eda) && (ddaVar = (edaVar = (eda) view).a) != null) {
            ddaVar.h = ddaVar.M;
            ddaVar.f = ddaVar.N;
            ddaVar.g = ddaVar.O;
            edaVar.b.e(true, 0.0f);
            edaVar.invalidate();
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(co9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r11);
        } else if (i5 == 0) {
            v(co9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new og3(co9Var, translationX, translationY, i3, i4));
        return true;
    }

    @Override // r3b
    public final boolean t(co9 co9Var) {
        return true;
    }
}
