// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class wrf implements snd {
    public transient gaf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        dsf dsfVar = (dsf) this;
        e3 e3Var2 = new e3(dsfVar, dsfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        gaf gafVar = this.a;
        if (gafVar != null) {
            return gafVar;
        }
        dsf dsfVar = (dsf) this;
        gaf gafVar2 = new gaf(dsfVar, dsfVar.c);
        this.a = gafVar2;
        return gafVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof snd) {
            return a().equals(((wrf) ((snd) obj)).a());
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
