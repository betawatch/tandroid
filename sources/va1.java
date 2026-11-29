// default package

import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class va1 {
    public Serializable a;
    public xa1 b;
    public mg9 c;
    public boolean d;

    public final void a() {
        this.d = true;
        xa1 xa1Var = this.b;
        if (xa1Var == null || !xa1Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        mg9 mg9Var;
        xa1 xa1Var = this.b;
        if (xa1Var != null) {
            wa1 wa1Var = xa1Var.b;
            if (!wa1Var.isDone()) {
                wa1Var.l(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (mg9Var = this.c) == null) {
            return;
        }
        mg9Var.k(null);
    }
}
