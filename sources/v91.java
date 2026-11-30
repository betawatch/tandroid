// default package

import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class v91 {
    public Serializable a;
    public x91 b;
    public cg9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        x91 x91Var = this.b;
        if (x91Var == null || !x91Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        cg9 cg9Var;
        x91 x91Var = this.b;
        if (x91Var != null) {
            w91 w91Var = x91Var.b;
            if (!w91Var.isDone()) {
                w91Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (cg9Var = this.c) == null) {
            return;
        }
        cg9Var.k(null);
    }
}
