// default package

import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wva implements g15, h15 {
    public final /* synthetic */ ewa a;

    @Override // h15
    public final int g() {
        return this.a.T0();
    }

    @Override // g15
    public final void o(int i) {
        ewa ewaVar = this.a;
        bs3 bs3Var = ewaVar.i2;
        if (Build.VERSION.SDK_INT < 31 || bs3Var == null) {
            return;
        }
        if (azd.a(i, 4)) {
            bs3Var.h(ewaVar.V0.e());
        }
        bs3Var.e(ewaVar.n2, ewaVar.b.getWidth(), ewaVar.b.getHeight());
    }
}
