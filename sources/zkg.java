// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class zkg implements gsg {
    public transient yig a;
    public transient f3 b;

    public final Map a() {
        f3 f3Var = this.b;
        if (f3Var != null) {
            return f3Var;
        }
        blg blgVar = (blg) this;
        f3 f3Var2 = new f3(blgVar, blgVar.c, (byte) 2);
        this.b = f3Var2;
        return f3Var2;
    }

    public final Set b() {
        yig yigVar = this.a;
        if (yigVar != null) {
            return yigVar;
        }
        blg blgVar = (blg) this;
        yig yigVar2 = new yig(blgVar, blgVar.c);
        this.a = yigVar2;
        return yigVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gsg) {
            return a().equals(((zkg) ((gsg) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((sp2) ((f3) a()).d).hashCode();
    }

    public final String toString() {
        return ((sp2) ((f3) a()).d).toString();
    }
}
