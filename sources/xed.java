// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class xed implements fmd {
    public transient tcd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        zed zedVar = (zed) this;
        e3 e3Var2 = new e3(zedVar, zedVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        tcd tcdVar = this.a;
        if (tcdVar != null) {
            return tcdVar;
        }
        zed zedVar = (zed) this;
        tcd tcdVar2 = new tcd(zedVar, zedVar.c);
        this.a = tcdVar2;
        return tcdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fmd) {
            return a().equals(((xed) ((fmd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((up2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((up2) ((e3) a()).d).toString();
    }
}
