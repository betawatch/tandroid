// default package

import android.os.Build;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xva implements f15, g15 {
    public final /* synthetic */ fwa a;

    @Override // g15
    public final int g() {
        return this.a.T0();
    }

    @Override // f15
    public final void o(int i) {
        fwa fwaVar = this.a;
        as3 as3Var = fwaVar.i2;
        if (Build.VERSION.SDK_INT < 31 || as3Var == null) {
            return;
        }
        if (bzd.a(i, 4)) {
            as3Var.h(fwaVar.V0.e());
        }
        as3Var.e(fwaVar.n2, fwaVar.b.getWidth(), fwaVar.b.getHeight());
    }
}
