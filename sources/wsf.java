// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
