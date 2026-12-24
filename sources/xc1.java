// default package

import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xc1 {
    public Serializable a;
    public zc1 b;
    public ev9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        zc1 zc1Var = this.b;
        if (zc1Var == null || !zc1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        ev9 ev9Var;
        zc1 zc1Var = this.b;
        if (zc1Var != null) {
            yc1 yc1Var = zc1Var.b;
            if (!yc1Var.isDone()) {
                yc1Var.l(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (ev9Var = this.c) == null) {
            return;
        }
        ev9Var.k(null);
    }
}
