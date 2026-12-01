// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zr0 {
    public final /* synthetic */ cs0 a;

    public zr0(cs0 cs0Var) {
        this.a = cs0Var;
    }

    public final void a() {
        k15 k15Var;
        cs0 cs0Var = this.a;
        wr0 wr0Var = cs0Var.n;
        k15Var = ((e) cs0Var).glassEngine;
        k15Var.g();
        rt rtVar = cs0Var.c;
        if (rtVar != null) {
            rtVar.invalidate();
        }
        if (cs0Var.s == null) {
            gl.r(wr0Var);
            gl.e3(wr0Var, 300L);
        }
    }
}
