// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ya0 extends m13 {
    public final List a;
    public final ab0 b;
    public final y03 c;
    public final d13 d;
    public final bb0 e;
    public final List f;

    public ya0(List list, ab0 ab0Var, y03 y03Var, d13 d13Var, bb0 bb0Var, List list2) {
        this.a = list;
        this.b = ab0Var;
        this.c = y03Var;
        this.d = d13Var;
        this.e = bb0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m13)) {
            return false;
        }
        m13 m13Var = (m13) obj;
        List list = this.a;
        if (list == null) {
            if (((ya0) m13Var).a != null) {
                return false;
            }
        } else if (!list.equals(((ya0) m13Var).a)) {
            return false;
        }
        ab0 ab0Var = this.b;
        if (ab0Var == null) {
            if (((ya0) m13Var).b != null) {
                return false;
            }
        } else if (!ab0Var.equals(((ya0) m13Var).b)) {
            return false;
        }
        y03 y03Var = this.c;
        if (y03Var == null) {
            if (((ya0) m13Var).c != null) {
                return false;
            }
        } else if (!y03Var.equals(((ya0) m13Var).c)) {
            return false;
        }
        d13 d13Var = this.d;
        if (d13Var == null) {
            if (((ya0) m13Var).d != null) {
                return false;
            }
        } else if (!d13Var.equals(((ya0) m13Var).d)) {
            return false;
        }
        ya0 ya0Var = (ya0) m13Var;
        return this.e.equals(ya0Var.e) && this.f.equals(ya0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        ab0 ab0Var = this.b;
        int hashCode2 = (hashCode ^ (ab0Var == null ? 0 : ab0Var.hashCode())) * 1000003;
        y03 y03Var = this.c;
        int hashCode3 = (hashCode2 ^ (y03Var == null ? 0 : y03Var.hashCode())) * 1000003;
        d13 d13Var = this.d;
        return ((((hashCode3 ^ (d13Var != null ? d13Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
