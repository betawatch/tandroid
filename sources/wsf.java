// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class wsf implements sod {
    public transient gbf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        dtf dtfVar = (dtf) this;
        e3 e3Var2 = new e3(dtfVar, dtfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        gbf gbfVar = this.a;
        if (gbfVar != null) {
            return gbfVar;
        }
        dtf dtfVar = (dtf) this;
        gbf gbfVar2 = new gbf(dtfVar, dtfVar.c);
        this.a = gbfVar2;
        return gbfVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sod) {
            return a().equals(((wsf) ((sod) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((br2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((br2) ((e3) a()).d).toString();
    }
}
