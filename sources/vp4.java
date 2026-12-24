// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vp4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ iq4 c;

    public vp4(iq4 iq4Var) {
        this.c = iq4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        iq4 iq4Var = this.c;
        gq4 gq4Var = iq4Var.b;
        if (!gq4Var.e() || rect.equals(rect2)) {
            return;
        }
        iq4Var.h = true;
        if (gq4Var.e()) {
            iq4Var.c();
        }
    }
}
