// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v90 extends x03 {
    public final w90 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final w03 e;
    public final List f;
    public final int g;

    public v90(w90 w90Var, List list, List list2, Boolean bool, w03 w03Var, List list3, int i) {
        this.a = w90Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = w03Var;
        this.f = list3;
        this.g = i;
    }

    public final u90 a() {
        u90 u90Var = new u90();
        u90Var.a = this.a;
        u90Var.b = this.b;
        u90Var.c = this.c;
        u90Var.d = this.d;
        u90Var.e = this.e;
        u90Var.f = this.f;
        u90Var.g = this.g;
        u90Var.h = (byte) 1;
        return u90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x03)) {
            return false;
        }
        v90 v90Var = (v90) ((x03) obj);
        if (!this.a.equals(v90Var.a)) {
            return false;
        }
        List list = v90Var.b;
        List list2 = this.b;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        List list3 = v90Var.c;
        List list4 = this.c;
        if (list4 == null) {
            if (list3 != null) {
                return false;
            }
        } else if (!list4.equals(list3)) {
            return false;
        }
        Boolean bool = v90Var.d;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            if (bool != null) {
                return false;
            }
        } else if (!bool2.equals(bool)) {
            return false;
        }
        w03 w03Var = v90Var.e;
        w03 w03Var2 = this.e;
        if (w03Var2 == null) {
            if (w03Var != null) {
                return false;
            }
        } else if (!w03Var2.equals(w03Var)) {
            return false;
        }
        List list5 = v90Var.f;
        List list6 = this.f;
        if (list6 == null) {
            if (list5 != null) {
                return false;
            }
        } else if (!list6.equals(list5)) {
            return false;
        }
        return this.g == v90Var.g;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        w03 w03Var = this.e;
        int hashCode5 = (hashCode4 ^ (w03Var == null ? 0 : w03Var.hashCode())) * 1000003;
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
        return mk9.l(sb, this.g, "}");
    }
}
