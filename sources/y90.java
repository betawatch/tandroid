// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class y90 extends t13 {
    public final z90 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final s13 e;
    public final List f;
    public final int g;

    public y90(z90 z90Var, List list, List list2, Boolean bool, s13 s13Var, List list3, int i) {
        this.a = z90Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = s13Var;
        this.f = list3;
        this.g = i;
    }

    public final x90 a() {
        x90 x90Var = new x90();
        x90Var.a = this.a;
        x90Var.b = this.b;
        x90Var.c = this.c;
        x90Var.d = this.d;
        x90Var.e = this.e;
        x90Var.f = this.f;
        x90Var.g = this.g;
        x90Var.h = (byte) 1;
        return x90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t13)) {
            return false;
        }
        y90 y90Var = (y90) ((t13) obj);
        if (!this.a.equals(y90Var.a)) {
            return false;
        }
        List list = y90Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = y90Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = y90Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        s13 s13Var = y90Var.e;
        s13 s13Var2 = this.e;
        if (s13Var2 == null) {
            if (s13Var != null) {
                return false;
            }
        } else if (!s13Var2.equals(s13Var)) {
            return false;
        }
        List list5 = y90Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == y90Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        s13 s13Var = this.e;
        int hashCode5 = (hashCode4 ^ (s13Var == null ? 0 : s13Var.hashCode())) * 1000003;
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
        return to9.l(sb, this.g, "}");
    }
}
