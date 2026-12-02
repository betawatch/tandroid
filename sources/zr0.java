// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zr0 {
    public final /* synthetic */ cs0 a;

    public zr0(cs0 cs0Var) {
        this.a = cs0Var;
    }

    public final void a() {
        j15 j15Var;
        cs0 cs0Var = this.a;
        wr0 wr0Var = cs0Var.n;
        j15Var = ((e) cs0Var).glassEngine;
        j15Var.g();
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
