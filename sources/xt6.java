// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class xt6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final hu6 d;
    public final AbstractList e;
    public final uw4 f;
    public final tm4 g;

    public xt6(uw4 uw4Var, tm4 tm4Var) {
        this.a = uw4Var.b;
        this.c = uw4Var.c;
        this.b = uw4Var.a == 2;
        xw4 xw4Var = uw4Var.d;
        this.d = xw4Var != null ? tm4Var.S(xw4Var) : null;
        this.e = new ox4(uw4Var.e, tm4Var);
        this.f = uw4Var;
        this.g = tm4Var;
    }

    public xt6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
