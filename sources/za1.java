// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class za1 {
    public Serializable a;
    public bb1 b;
    public uk9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        bb1 bb1Var = this.b;
        if (bb1Var == null || !bb1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        uk9 uk9Var;
        bb1 bb1Var = this.b;
        if (bb1Var != null) {
            ab1 ab1Var = bb1Var.b;
            if (!ab1Var.isDone()) {
                ab1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (uk9Var = this.c) == null) {
            return;
        }
        uk9Var.k(null);
    }
}
