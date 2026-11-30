// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class v80 extends c03 {
    public final w80 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final b03 e;
    public final List f;
    public final int g;

    public v80(w80 w80Var, List list, List list2, Boolean bool, b03 b03Var, List list3, int i) {
        this.a = w80Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = b03Var;
        this.f = list3;
        this.g = i;
    }

    public final u80 a() {
        u80 u80Var = new u80();
        u80Var.a = this.a;
        u80Var.b = this.b;
        u80Var.c = this.c;
        u80Var.d = this.d;
        u80Var.e = this.e;
        u80Var.f = this.f;
        u80Var.g = this.g;
        u80Var.h = (byte) 1;
        return u80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c03)) {
            return false;
        }
        v80 v80Var = (v80) ((c03) obj);
        if (!this.a.equals(v80Var.a)) {
            return false;
        }
        List list = v80Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = v80Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = v80Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        b03 b03Var = v80Var.e;
        b03 b03Var2 = this.e;
        if (b03Var2 == null) {
            if (b03Var != null) {
                return false;
            }
        } else if (!b03Var2.equals(b03Var)) {
            return false;
        }
        List list5 = v80Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == v80Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        b03 b03Var = this.e;
        int hashCode5 = (hashCode4 ^ (b03Var == null ? 0 : b03Var.hashCode())) * 1000003;
        List list3 = this.f;
        return ((hashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{execution=");
        sb.append(this.a);
        sb.append(", customAttributes=");
        sb.append(this.b);
        sb.append(", internalKeys=");
        sb.append(this.c);
        sb.append(", background=");
        sb.append(this.d);
        sb.append(", currentProcessDetails=");
        sb.append(this.e);
        sb.append(", appProcessDetails=");
        sb.append(this.f);
        sb.append(", uiOrientation=");
        return jl9.k(sb, this.g, "}");
    }
}
