// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class v91 {
    public Serializable a;
    public x91 b;
    public jh9 c;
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
        jh9 jh9Var;
        x91 x91Var = this.b;
        if (x91Var != null) {
            w91 w91Var = x91Var.b;
            if (!w91Var.isDone()) {
                w91Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (jh9Var = this.c) == null) {
            return;
        }
        jh9Var.k(null);
    }
}
