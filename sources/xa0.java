// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xa0 extends o13 {
    public final ya0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final n13 e;
    public final List f;
    public final int g;

    public xa0(ya0 ya0Var, List list, List list2, Boolean bool, n13 n13Var, List list3, int i) {
        this.a = ya0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = n13Var;
        this.f = list3;
        this.g = i;
    }

    public final wa0 a() {
        wa0 wa0Var = new wa0();
        wa0Var.a = this.a;
        wa0Var.b = this.b;
        wa0Var.c = this.c;
        wa0Var.d = this.d;
        wa0Var.e = this.e;
        wa0Var.f = this.f;
        wa0Var.g = this.g;
        wa0Var.h = (byte) 1;
        return wa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o13)) {
            return false;
        }
        xa0 xa0Var = (xa0) ((o13) obj);
        if (!this.a.equals(xa0Var.a)) {
            return false;
        }
        List list = xa0Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = xa0Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = xa0Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        n13 n13Var = xa0Var.e;
        n13 n13Var2 = this.e;
        if (n13Var2 == null) {
            if (n13Var != null) {
                return false;
            }
        } else if (!n13Var2.equals(n13Var)) {
            return false;
        }
        List list5 = xa0Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == xa0Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        n13 n13Var = this.e;
        int hashCode5 = (hashCode4 ^ (n13Var == null ? 0 : n13Var.hashCode())) * 1000003;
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
        return mob.k(sb, this.g, "}");
    }
}
