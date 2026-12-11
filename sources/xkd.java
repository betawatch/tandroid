// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class xkd implements isd {
    public transient tid a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        ald aldVar = (ald) this;
        e3 e3Var2 = new e3(aldVar, aldVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        tid tidVar = this.a;
        if (tidVar != null) {
            return tidVar;
        }
        ald aldVar = (ald) this;
        tid tidVar2 = new tid(aldVar, aldVar.c);
        this.a = tidVar2;
        return tidVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof isd) {
            return a().equals(((xkd) ((isd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((kr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((kr2) ((e3) a()).d).toString();
    }
}
