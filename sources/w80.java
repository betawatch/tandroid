// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w80 extends zz2 {
    public final List a;
    public final y80 b;
    public final lz2 c;
    public final qz2 d;
    public final z80 e;
    public final List f;

    public w80(List list, y80 y80Var, lz2 lz2Var, qz2 qz2Var, z80 z80Var, List list2) {
        this.a = list;
        this.b = y80Var;
        this.c = lz2Var;
        this.d = qz2Var;
        this.e = z80Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zz2)) {
            return false;
        }
        zz2 zz2Var = (zz2) obj;
        List list = this.a;
        if (list == null) {
            if (((w80) zz2Var).a != null) {
                return false;
            }
        } else if (!list.equals(((w80) zz2Var).a)) {
            return false;
        }
        y80 y80Var = this.b;
        if (y80Var == null) {
            if (((w80) zz2Var).b != null) {
                return false;
            }
        } else if (!y80Var.equals(((w80) zz2Var).b)) {
            return false;
        }
        lz2 lz2Var = this.c;
        if (lz2Var == null) {
            if (((w80) zz2Var).c != null) {
                return false;
            }
        } else if (!lz2Var.equals(((w80) zz2Var).c)) {
            return false;
        }
        qz2 qz2Var = this.d;
        if (qz2Var == null) {
            if (((w80) zz2Var).d != null) {
                return false;
            }
        } else if (!qz2Var.equals(((w80) zz2Var).d)) {
            return false;
        }
        w80 w80Var = (w80) zz2Var;
        return this.e.equals(w80Var.e) && this.f.equals(w80Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        y80 y80Var = this.b;
        int hashCode2 = (hashCode ^ (y80Var == null ? 0 : y80Var.hashCode())) * 1000003;
        lz2 lz2Var = this.c;
        int hashCode3 = (hashCode2 ^ (lz2Var == null ? 0 : lz2Var.hashCode())) * 1000003;
        qz2 qz2Var = this.d;
        return ((((hashCode3 ^ (qz2Var != null ? qz2Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
