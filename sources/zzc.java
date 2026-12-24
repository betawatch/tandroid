// default package

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zzc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ xh8 c;

    public zzc(xh8 xh8Var, View view) {
        this.c = xh8Var;
        g9b g9bVar = new g9b((Object) view, (rt4) g9b.p, 0.0f);
        xh8Var.c = g9bVar;
        g9bVar.m.a(1.0f);
        ((g9b) xh8Var.c).m.b(350.0f);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Point point = cn.q;
        boolean z = point.x > point.y;
        Boolean bool = this.a;
        if (bool == null || bool.booleanValue() != z) {
            this.a = Boolean.valueOf(z);
            this.b = true;
        }
        if (i6 == 0 || i6 == i2 || this.b) {
            this.b = false;
            return;
        }
        xh8 xh8Var = this.c;
        ((g9b) xh8Var.c).d();
        if (view.getVisibility() != 0) {
            view.setTranslationY(0.0f);
            return;
        }
        ((g9b) xh8Var.c).m.i = 0.0d;
        view.setTranslationY((i6 - i2) + 0.0f);
        ((g9b) xh8Var.c).h();
    }
}
