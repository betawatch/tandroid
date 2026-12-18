// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yb1 {
    public Serializable a;
    public ac1 b;
    public nt9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        ac1 ac1Var = this.b;
        if (ac1Var == null || !ac1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        nt9 nt9Var;
        ac1 ac1Var = this.b;
        if (ac1Var != null) {
            zb1 zb1Var = ac1Var.b;
            if (!zb1Var.isDone()) {
                zb1Var.l(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (nt9Var = this.c) == null) {
            return;
        }
        nt9Var.k(null);
    }
}
