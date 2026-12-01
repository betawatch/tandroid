// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class vrf implements rnd {
    public transient faf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        csf csfVar = (csf) this;
        e3 e3Var2 = new e3(csfVar, csfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        faf fafVar = this.a;
        if (fafVar != null) {
            return fafVar;
        }
        csf csfVar = (csf) this;
        faf fafVar2 = new faf(csfVar, csfVar.c);
        this.a = fafVar2;
        return fafVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rnd) {
            return a().equals(((vrf) ((rnd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((oq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((oq2) ((e3) a()).d).toString();
    }
}
