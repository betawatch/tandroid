// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class vsf implements rod {
    public transient fbf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        ctf ctfVar = (ctf) this;
        e3 e3Var2 = new e3(ctfVar, ctfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        fbf fbfVar = this.a;
        if (fbfVar != null) {
            return fbfVar;
        }
        ctf ctfVar = (ctf) this;
        fbf fbfVar2 = new fbf(ctfVar, ctfVar.c);
        this.a = fbfVar2;
        return fbfVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rod) {
            return a().equals(((vsf) ((rod) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((cr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((cr2) ((e3) a()).d).toString();
    }
}
