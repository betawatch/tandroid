// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vb8 extends zo9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ xb8 d;

    public vb8(xb8 xb8Var, Context context) {
        this.d = xb8Var;
        this.c = context;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        wb8 wb8Var = (wb8) vp9Var.a;
        ViewGroup.LayoutParams layoutParams = wb8Var.getLayoutParams();
        xb8 xb8Var = this.d;
        layoutParams.height = ((xb8Var.getHeight() - xb8Var.getPaddingTop()) - xb8Var.getPaddingBottom()) / 2;
        vn8 vn8Var = xb8Var.l3;
        if (vn8Var != null) {
            wb8Var.a = vn8Var.b(i);
            wb8Var.invalidate();
            wb8Var.b = xb8Var.k3 == i ? 1.0f : 0.0f;
            wb8Var.invalidate();
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new eo9(new wb8(this.d, this.c));
    }
}
