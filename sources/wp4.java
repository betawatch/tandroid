// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wp4 implements View.OnLayoutChangeListener {
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final /* synthetic */ jq4 c;

    public wp4(jq4 jq4Var) {
        this.c = jq4Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.a;
        rect.set(i, i2, i3, i4);
        Rect rect2 = this.b;
        rect2.set(i5, i6, i7, i8);
        jq4 jq4Var = this.c;
        hq4 hq4Var = jq4Var.b;
        if (!hq4Var.e() || rect.equals(rect2)) {
            return;
        }
        jq4Var.h = true;
        if (hq4Var.e()) {
            jq4Var.c();
        }
    }
}
