// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
